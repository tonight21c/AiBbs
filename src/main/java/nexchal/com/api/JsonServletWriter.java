package nexchal.com.api;


import javax.servlet.http.HttpServletResponse;

public interface JsonServletWriter
{
	public Object write(Object retData, HttpServletResponse response) throws Exception;
}
