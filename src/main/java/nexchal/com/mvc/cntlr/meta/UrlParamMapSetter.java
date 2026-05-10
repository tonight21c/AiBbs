package nexchal.com.mvc.cntlr.meta;

import java.util.Map;
import javax.servlet.http.HttpServletRequest;

import nexchal.com.servlet.UrlExtractor;

/**
 * 
 * @author tonig
 *
 */
public class UrlParamMapSetter
{
	private final HttpServletRequest request;
	private final boolean bQueryString;
	private final String url;
	
	public UrlParamMapSetter(final HttpServletRequest request, final boolean bQueryString)
	{
		this.request = request;
		this.bQueryString = bQueryString;
		this.url = null;
	}
	
	public UrlParamMapSetter(final HttpServletRequest request, final boolean bQueryString, final String url)
	{
		this.request = request;
		this.bQueryString = bQueryString;
		this.url = url;
	}
	
	/**
	 * servletrequest 를 통하여 url 가져오기 querystring 포함한다.
	 * @return
	 * @throws Exception
	 */
	public String getUrl() throws Exception
	{
		if(url != null && !"".equals(url)) return url;
		
		String uri = request.getRequestURI();
		if(bQueryString)  uri = UrlExtractor.getInstance().getUrl(request, false);
		
		String [] splited = uri.split(";");
		
		if(splited != null && splited.length > 0 ) return splited[0];
		
		return "";
	}
	
	/**
	 * 
	 * @param paramMap
	 * @param urlField
	 * @return
	 * @throws Exception
	 */
	public boolean putUrlValue(Map<String,Object> paramMap, String urlField) throws Exception
	{
		
		String url = getUrl();
		
		paramMap.put(urlField, url);
		return true;
	}
}
