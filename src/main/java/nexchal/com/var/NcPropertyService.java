package nexchal.com.var;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * properties 설정값을 가져오거나, 그 설정값을 활요하여 객체 참조를 가져온다.
 * @author tonig
 *
 */
public class NcPropertyService
{
	private static final Logger LOGGER = LoggerFactory.getLogger(NcPropertyService.class);

	private NcProperty properties;
	
	protected NcPropertyService()
	{
		AnnotationConfigApplicationContext appContext = new AnnotationConfigApplicationContext(NcProperty.class);
		properties = appContext.getBean(NcProperty.class);		
		appContext.close();
	}
	
	private static NcPropertyService obj;
	
	public static NcPropertyService getInstance()
	{
		if(obj == null) obj = new NcPropertyService();
		return obj;
	}

	/**
	 * 게시판 및 목록의 디폴트 페이지 갯수를 가져온다.
	 * 각 페이지별 설정을 통해 페이지 갯수를 지정할 수 있다.
	 * @return
	 */
	public int getPageSize()
	{
		// TODO Auto-generated method stub
		return properties.getPageSize();
	}

	public int getPageUnit()
	{
		// TODO Auto-generated method stub
		return properties.getPageUnit();
	}	
}
