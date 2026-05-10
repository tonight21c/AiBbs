package nexchal.com.mvc.cntlr.meta;

import java.util.List;
import javax.servlet.http.HttpServletRequest;

import nexchal.com.context.BeanFinder;
import nexchal.com.context.BeanNames;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.meta.vo.SqlMapVO;
import nexchal.com.mvc.meta.vo.UrlVO;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.util.cache.CacheStorage;
import nexchal.com.var.CacheNames;
import nexchal.com.var.MetaDataConf;
import nexchal.com.var.UrlConstant;

/**
 * URL 과 매칭 된 sqlmap 들을 가져오는 기능을 수행한다.
 * @author tonig
 *
 */
public class MapperSelector
{
	
	private String url;
	
	public MapperSelector() {}
	public MapperSelector(String url) { this.url = url;}
	
	
	/**
	 * URL 과 매칭 된 sqlmap 들을 가져오는 기능을 수행한다.
	 * @param controller
	 * @param model
	 * @return
	 * @throws Exception
	 */
	public List<SqlMapVO> select(CntlrCom controller, String crud) throws Exception
	{
		HttpServletRequest request = controller.getRequest();		
		
		NcAbstractDAO dao = controller.getDao();
		
		
		String url = controller.getUrl();
		
		
		if(UrlConstant.BBS_COMMENT_LIST.equals(url))
		{
			System.out.println(UrlConstant.BBS_COMMENT_LIST + "called");
		}
		
		
		if(url == null || "".equals(url)) url = request.getRequestURI(); 
		
		UrlVO urlVO = new UrlVO();
		urlVO.setUrl(url);
		urlVO.setCrud(crud);
		
			
		
		//uriSqlMapper.select - uriSqlMapper 검색하면 될 것
		
		// cacheStorage
		CacheStorage cacheStorage = (CacheStorage)BeanFinder.getBean(request, BeanNames.CACHE_STORAGE) ;
		
		List<SqlMapVO> mapperLst = dao.selectCachedList(cacheStorage, CacheNames.SQL_MAP_MASTER, MetaDataConf.SELECT_URL_SQLMAP_ID, urlVO);	
		

		// table 목록 가져오기

		return mapperLst;
	}
	
	
	
	
}
