package nexchal.com.dao.factory;

import javax.servlet.http.HttpServletRequest;

import nexchal.com.context.BeanFinder;
import nexchal.com.dao.NcAbstractDAO;

/**
 * @see Singleton 패턴 활용
 * @author tonig
 * @
 */
public class DAOFactory
{
	private static DAOFactory obj;
	private DAOFactory()
	{
		
	}
	
	/**
	 * @see Singleton 을 활용하여 DAOFactory 객체를 리턴한다.
	 * @return
	 */
	public static DAOFactory getInstance()
	{
		if(obj == null) obj = new DAOFactory();
		return obj;
	}
	
	/**
	 * moebiz dao bean 객체를 가져와서 넘겨준다.
	 * @param request
	 * @param beanName
	 * @return
	 */
	public NcAbstractDAO getDAO(HttpServletRequest request, String beanName)
	{
		// moebiz dao bean 객체를 가져온다.
		Object dao =  BeanFinder.getBean(request, beanName);
		
		if (dao instanceof NcAbstractDAO)
		{
			return (NcAbstractDAO) dao;			
		}
		
		return null;
	}
}
