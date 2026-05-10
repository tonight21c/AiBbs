package nexchal.com.url;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * session 에 이전 url 저장 기능 수행
 * @author tonig
 *
 */
public class RefererSaver
{
	private HttpServletRequest request; 
	private String refererName;
	private static final Logger logger = LoggerFactory.getLogger(RefererSaver.class);
	
	/**
	 * 
	 * @param request
	 * @param refererName
	 */
	public RefererSaver( HttpServletRequest request, String refererName)
	{
		this.request = request;
		this.refererName = refererName;
	}	
	
	public void saveTempReferer()
	{
		HttpSession session = request.getSession();
		
		String referer = request.getHeader("Referer");
		logger.info("referer : " +referer);
		session.setAttribute(refererName, referer);
	}
	
	public String loadTempReferer()
	{
		HttpSession session = request.getSession();
		
		
		return (String)session.getAttribute(refererName);
	}
}
