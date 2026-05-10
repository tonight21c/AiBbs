package nexchal.com.security;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.egovframe.rte.fdl.cryptography.impl.ARIACipher;

public class StrBase64Util
{
	public String encodeToBase64(String plainText)
	{
		byte[] bytes = plainText.getBytes(StandardCharsets.UTF_8);
		return Base64.getEncoder().encodeToString(bytes);
	}

	public String decodeFromBase64(String base64Text)
	{
		byte[] bytes = Base64.getDecoder().decode(base64Text);
		return new String(bytes, StandardCharsets.UTF_8);
	}
}
