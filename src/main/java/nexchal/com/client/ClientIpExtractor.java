package nexchal.com.client;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

/**
 * 
 * @author tonig
 *
 */
public class ClientIpExtractor
{
	// 신뢰하는 프록시/로드밸런서 CIDR 목록 (예: 내부 프라이빗망, 회사 LB, Cloud LB 등)
	private final List<Cidr> trustedProxies;

	// 우선순위: 표준 → 관용
	private static final List<String> CANDIDATE_HEADERS = new ArrayList<String>();
	
	private static final List<String> TRUSTED_CIDRS = new ArrayList<String>();

	static {
		CANDIDATE_HEADERS.add("Forwarded");
		CANDIDATE_HEADERS.add("X-Forwarded-For");
		CANDIDATE_HEADERS.add("X-Real-IP");
		CANDIDATE_HEADERS.add("CF-Connecting-IP");
		CANDIDATE_HEADERS.add("True-Client-IP");
		
		
		TRUSTED_CIDRS.add("10.0.0.0/8"); TRUSTED_CIDRS.add("172.16.0.0/12");TRUSTED_CIDRS.add("192.168.0.0/16");// 사설망
		TRUSTED_CIDRS.add("127.0.0.0/8"); TRUSTED_CIDRS.add("::1/128");                        // 루프백
		TRUSTED_CIDRS.add("100.64.0.0/10");                                  // CGNAT
	}

	public ClientIpExtractor(List<String> trustedCidrs)
	{
		this.trustedProxies = new ArrayList<>();
		if(trustedCidrs == null || trustedCidrs.size() == 0) trustedCidrs= TRUSTED_CIDRS;
		for (String cidr : trustedCidrs)
			this.trustedProxies.add(Cidr.parse(cidr));
	}

	/** 신뢰된 프록시 체인을 고려해 클라이언트(원본) IP를 추출 */
	public String extract(HttpServletRequest request)
	{
		String immediatePeer = request.getRemoteAddr();

		// 1) 바로 앞 홉이 신뢰된 프록시가 아니면, 헤더는 신뢰하지 않고 그대로 반환
		if (!isTrusted(immediatePeer))
		{
			return sanitizeIp(immediatePeer);
		}

		// 2) 신뢰된 프록시라면, 표준/관용 헤더에서 후보 리스트를 모으고 체인 규칙으로 추출
		List<String> chain = new ArrayList<>();
		for (String h : CANDIDATE_HEADERS)
		{
			String v = request.getHeader(h);
			if (v == null || v.trim().equals(""))
				continue;
			if (h.equalsIgnoreCase("Forwarded"))
			{
				chain.addAll(parseForwarded(v)); // RFC 7239 파싱
			} else
			{
				chain.addAll(parseXffLike(v)); // 콤마 구분
			}
		}
		if (chain.isEmpty())
			return sanitizeIp(immediatePeer);

		// 체인(왼쪽=가장 원본, 오른쪽=가까운 프록시)에서
		// 오른쪽부터 신뢰된 프록시를 걷어내고 남는 가장 오른쪽 원소가 클라이언트
		List<String> normalized = new ArrayList<>();
		for (String s : chain)
		{
			String ip = sanitizeIp(s);
			if (ip != null)
				normalized.add(ip);
		}
		if (normalized.isEmpty())
			return sanitizeIp(immediatePeer);

		// 오른쪽부터 스캔
		for (int i = normalized.size() - 1; i >= 0; i--)
		{
			String ip = normalized.get(i);
			if (!isTrusted(ip))
			{
				return ip;
			}
		}
		// 전부 신뢰된 프록시로만 구성된 특수 케이스 → 가장 왼쪽(원본)에 가깝다고 보고 반환
		return normalized.get(0);
	}

	// ----- Helpers -----

	private boolean isTrusted(String ip)
	{
		try
		{
			InetAddress addr = InetAddress.getByName(stripBrackets(ip));
			for (Cidr c : trustedProxies)
				if (c.contains(addr))
					return true;
		} catch (Exception ignore)
		{
		}
		return false;
	}

	private static String stripBrackets(String ip)
	{
		// IPv6가 헤더에서 "[2001:db8::1]" 형태일 수 있음
		if (ip == null)
			return null;
		ip = ip.trim();
		if (ip.startsWith("[") && ip.endsWith("]"))
		{
			return ip.substring(1, ip.length() - 1);
		}
		// "ip:port" 형태 보호: IPv6는 콜론이 많으니 대괄호 없는 IPv6엔 손대지 않음
		int lastColon = ip.lastIndexOf(':');
		if (lastColon > 0 && ip.indexOf('.') > -1)
		{ // IPv4:port만 제거
			return ip.substring(0, lastColon);
		}
		return ip;
	}

	private static String sanitizeIp(String raw)
	{
		if (raw == null)
			return null;
		String s = stripBrackets(raw);
		// 매우 간단한 밸리데이션 (필요시 더 엄격히)
		if (s.isEmpty() || s.contains(" ") || s.contains(","))
			return null;
		return s;
	}

	private static List<String> parseXffLike(String header)
	{
		List<String> out = new ArrayList<>();
		for (String part : header.split(","))
		{
			out.add(part.trim());
		}
		return out;
	}

	private static final Pattern FORWARDED_FOR = Pattern.compile("(?i)for=([^; ,]+)");

	private static List<String> parseForwarded(String header)
	{
		List<String> out = new ArrayList<>();
		Matcher m = FORWARDED_FOR.matcher(header);
		while (m.find())
		{
			String v = m.group(1);
			// 값이 쿼트로 감싸질 수 있음: for=\"[2001:db8::1]\"
			if (v.startsWith("\"") && v.endsWith("\"") && v.length() >= 2)
			{
				v = v.substring(1, v.length() - 1);
			}
			out.add(v);
		}
		return out;
	}

	// 간단한 CIDR 표현
	static class Cidr
	{
		final byte[] network;
		final byte[] mask;

		static Cidr parse(String cidr)
		{
			try
			{
				String[] parts = cidr.split("/");
				InetAddress base = InetAddress.getByName(parts[0]);
				int prefix = Integer.parseInt(parts[1]);
				byte[] addr = base.getAddress();
				byte[] mask = new byte[addr.length];
				for (int i = 0; i < prefix; i++)
				{
					int idx = i / 8;
					int bit = 7 - (i % 8);
					mask[idx] |= (1 << bit);
				}
				byte[] network = new byte[addr.length];
				for (int i = 0; i < addr.length; i++)
				{
					network[i] = (byte) (addr[i] & mask[i]);
				}
				Cidr c = new Cidr(network, mask);
				return c;
			} catch (Exception e)
			{
				throw new IllegalArgumentException("Bad CIDR: " + cidr, e);
			}
		}

		Cidr(byte[] network, byte[] mask)
		{
			this.network = network;
			this.mask = mask;
		}

		boolean contains(InetAddress a)
		{
			byte[] addr = a.getAddress();
			if (addr.length != network.length)
				return false;
			for (int i = 0; i < addr.length; i++)
			{
				if ((addr[i] & mask[i]) != network[i])
					return false;
			}
			return true;
		}
	}
}
