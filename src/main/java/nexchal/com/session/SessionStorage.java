package nexchal.com.session;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class SessionStorage implements Storable
{

	private HttpServletRequest request;
	private String attributeKey;
	
	public SessionStorage(HttpServletRequest request, String attributeKey)
	{
		this.request = request;
		this.attributeKey = attributeKey;
	}	

	/**
	 * 세션에 객체를 저장한다.
	 */
	@Override
	public void store(Object obj)
	{
		// TODO Auto-generated method stub
		HttpSession session = request.getSession();
		session.setAttribute(attributeKey, obj);
	}

}
