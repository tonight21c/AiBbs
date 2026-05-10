package egovframework.com.props;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.factory.DAOFactory;
import nexchal.com.var.NcPropertyService;


/**
 * properties 설정값을 가져오거나, 그 설정값을 활요하여 객체 참조를 가져온다.
 * @author tonig
 *
 */
public class BizinfoPropertyService
{
	private static final Logger LOGGER = LoggerFactory.getLogger(BizinfoPropertyService.class);

	private BizinfoProperty properties;
	
	protected BizinfoPropertyService()
	{		
		AnnotationConfigApplicationContext appContext = new AnnotationConfigApplicationContext(BizinfoProperty.class);
		properties = appContext.getBean(BizinfoProperty.class);		
		appContext.close();
	}
	
	private static BizinfoPropertyService obj;
	
	public static BizinfoPropertyService getInstance()
	{
		if(obj == null) obj = new BizinfoPropertyService();
		return obj;
	}
	
	
	
	//////////// 시스템 설정 및 DBMS 연결 정보를 확인 및 수정 해야 한다.  //////////////////
	
	/**
	 * MoeBizDao 객체를 가져온다.
	 * @param request : bean 객체를 불러오기 위한 임시 request
	 * @return
	 */
	public NcAbstractDAO getDao(HttpServletRequest request)
	{
		DAOFactory factory = DAOFactory.getInstance(); // DAOfactory Instance를 가져온다.(singleTon)
		
		String daoBeanName = properties.getDaoBeanName();
		
//		LOGGER.debug("daoBeanName  : " + daoBeanName);
		return factory.getDAO(request, daoBeanName);// dao 객체를 리턴한다.
	}	
}
