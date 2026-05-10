package nexchal.com.servlet;

import javax.servlet.http.HttpServletRequest;

public class UrlExtractor
{
	private static UrlExtractor obj;
	
	private UrlExtractor() {}
	
	public static UrlExtractor getInstance()
	{
		if(obj == null) obj = new UrlExtractor();
		return obj;
	}
	
	public String getFowardedUrl(HttpServletRequest request, boolean bQueryStr)
	{
		String uri = (String)request.getAttribute("javax.servlet.forward.request_uri");
		if(uri == null || "".equals(uri)) uri = request.getRequestURI();		
		
		String queryString = request.getQueryString();
		
		if(bQueryStr && queryString != null && !"".equals(queryString)) uri = uri + "?" + queryString;
		return uri;
	}
	
	public String getUrl(HttpServletRequest request, boolean bQueryStr)
	{
		String uri = request.getRequestURI();
		if(uri == null || "".equals(uri)) uri = request.getRequestURI();		
		
		String queryString = request.getQueryString();
		
		if(bQueryStr && queryString != null && !"".equals(queryString)) uri = uri + "?" + queryString;
		return uri;
	}
}
