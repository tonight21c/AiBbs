package nexchal.com.dao.command.util;

import javax.servlet.http.HttpServletRequest;

import org.apache.ibatis.jdbc.SQL;

import egovframework.com.cmm.LoginVO;
import nexchal.com.client.ClientIpExtractor;

public class LoginDataSQLSetter
{
	private final SQL sql;
	private final LoginVO loginVO;
	private final HttpServletRequest request;
	
	public LoginDataSQLSetter(final SQL sql, final LoginVO loginVO, final HttpServletRequest request)
	{
		this.sql = sql;
		this.loginVO = loginVO;
		this.request = request;
	}
	
	/**
	 * 
	 *  세션에서 뽑혀져온 login 데이터
	 * @param sessionLinkType 세션 연동 유형 
	 */
	public void putLoginData(String paramKey, String sessionLinkType, boolean updYn)
	{
		String value = null;
		
		switch(sessionLinkType)
		{
		case "UNIQUEID" :
				value = loginVO.getUniqId();
			break;
		case "USERNAME" :
			value = loginVO.getName();
			break;
		case "USERID" :
			value = loginVO.getId();
			break;
		case "NICKNAME" :
			value = loginVO.getNickname();
			break;
		case "CLIENTIP" :
			
			ClientIpExtractor extractor = new ClientIpExtractor(null);			
			value = extractor.extract(request);
			break;
		}
		
		if(value == null) return;
		
		if(updYn) sql.SET(paramKey + " = '" + value + "'");
		else sql.VALUES(paramKey, "'" + value + "'");
	}
}
