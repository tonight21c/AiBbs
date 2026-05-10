package nexchal.com.menu;


import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

import egovframework.com.cmm.BizinfoContext;

/**
 * 
 * @author tonig
 *
 */
@Repository("menuDAO")
public class MenuDAO extends BizinfoContext
{	
	
	
	private static final Logger logger = LoggerFactory.getLogger(MenuDAO.class);
	
	
	/**
	 * 
	 * @param whereMap
	 * @return
	 * @throws Exception
	 */
	@Cacheable(value = "MenuLst", key = "{#whereMap}")
	public Collection<Map<String, Object>> menuList(Map<String, Object> whereMap) throws Exception
	{
		logger.info(whereMap+"");
		Collection<Map<String, Object>> codeLst = dao.selectList("menuSelectDAO.selectLeftMenu", whereMap);		

		return codeLst;
	}
	
	/**
	 * 	
	 * @param whereMap
	 * @return
	 * @throws Exception
	 */
	@Cacheable(value = "HeaderMenuLst", key = "{#whereMap}")
	public List<MenuMap> selectHeaderMenu(Map<String, Object> whereMap) throws Exception
	{		
//		System.out.println("HeaderMenuLst Map : " + whereMap);
		logger.info("HeaderMenuLst Map : " + whereMap);
		List<MenuMap> lst = dao.selectList("menuSelectDAO.selectHeaderMenu", whereMap);		

		return lst;
	}
	
	/**
	 * 	
	 * @param whereMap
	 * @return
	 * @throws Exception
	 */
	@Cacheable(value = "LeftMenuLst", key = "{#whereMap}")
	public List<MenuMap> selectLeftMenuList(Map<String, Object> whereMap) throws Exception
	{
		logger.info("LeftMenuLst Map : " + whereMap);
		List<MenuMap> lst = dao.selectList("menuSelectDAO.selectLeftMenuList", whereMap);		

		return lst;
	}
	
	/**
	 * 	
	 * @param whereMap
	 * @return
	 * @throws Exception
	 */
	@Cacheable(value = "MenuNo", key = "{#sqlId, #whereMap}")
	public String selectMenuNo(String sqlId, Map<String, Object> whereMap) throws Exception
	{
		logger.info("String Map : " + whereMap);
		String menuNo = dao.selectOne(sqlId, whereMap);		

		return menuNo;
	}
	
	@Cacheable(value = "MenuLocation", key = "{#whereMap}")
	public List<MenuMap> selectMenuLocation(Map<String, Object> whereMap) throws Exception
	{
		logger.info("String Map : " + whereMap);
		return dao.selectList("menuSelectDAO.selectMenuLocation", whereMap);		
	}
	
	
}
