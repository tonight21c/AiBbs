package nexchal.com.security;

import org.egovframe.rte.fdl.security.intercept.EgovReloadableFilterInvocationSecurityMetadataSource;
import org.egovframe.rte.fdl.security.intercept.MethodResourcesMapFactoryBean;
import org.egovframe.rte.fdl.security.intercept.UrlResourcesMapFactoryBean;
import org.egovframe.rte.fdl.security.userdetails.hierarchicalroles.HierarchyStringsFactoryBean;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * role 과 author 의 일부를 수정 시 반드시 spring security에 반영하는 클래스이다.
 * bean 으로 객체를 불러오고 동작시켜야 한다.
 * @author tonig
 *
 */
@Service("securedObjectConfigUpdater")
public class SecuredObjectConfigUpdater
{
	@Autowired
	private EgovReloadableFilterInvocationSecurityMetadataSource egovReloadableFilterInvocationSecurityMetadataSource;

	@Autowired
	private UrlResourcesMapFactoryBean urlResourcesMapFactoryBean;

	@Autowired
	private MethodResourcesMapFactoryBean methodResourcesMapFactoryBean;
	
	@Autowired
	private HierarchyStringsFactoryBean hierarchyStringsFactoryBean;
	
	private static final Logger logger = LoggerFactory.getLogger(SecuredObjectConfigUpdater.class);

	/**
	 * bean 객체로 초기화 되지 않다면 null pointer exception 이 발생하므로 주의해야 한다.
	 * @return
	 */
	public boolean update()
	{
		try
		{
			hierarchyStringsFactoryBean.init(); // 권한 계층 반영			
			//urlResourcesMapFactoryBean.init(); //  url 정규식 적용 - 차후 적용하는 소스 블럭 찾아야 할 것
			//methodResourcesMapFactoryBean.init(); // method 와 pointcut 적용 - 차후 적용하는 소스 블럭 찾아야 할 것
			
			egovReloadableFilterInvocationSecurityMetadataSource.reload(); // url 패턴 적용
		}
		catch (RuntimeException e)
		{
			logger.error(e.getMessage());
			return false;
		} 
		catch (Exception e)
		{
			// TODO Auto-generated catch block
			logger.error(e.getMessage());
			return false;
		}

		return true;
	}
}
