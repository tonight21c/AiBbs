package nexchal.com.security;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;

public class RequestWrapperForSecurity extends HttpServletRequestWrapper
{
	private String username = null;
	private String password = null;

	public RequestWrapperForSecurity(HttpServletRequest request, String username, String password)
	{
		super(request);

		this.username = username;
		this.password = password;
	}

	@Override
	public String getServletPath()
	{
		return ((HttpServletRequest) super.getRequest()).getContextPath() + "/egov_security_login";
	}

	@Override
	public String getRequestURI()
	{
		return ((HttpServletRequest) super.getRequest()).getContextPath() + "/egov_security_login";
	}

	@Override
	public String getParameter(String name)
	{
		if (name.equals("egov_security_username"))
		{
			return username;
		}

		if (name.equals("egov_security_password"))
		{
			return password;
		}

		return super.getParameter(name);
	}
}