package nexchal.com.menu;

import java.util.ArrayList;
import java.util.Collection;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import egovframework.com.cmm.LoginVO;
import nexchal.com.context.BeanFinder;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.nocase.QueryStringOutcomBuilder;
import nexchal.com.service.AbstractService;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.tree.TreeBuilder;
import nexchal.com.tree.TreeNode;
import nexchal.com.var.MetaDataConf;

public class MenuService extends AbstractService
{

	private static MenuDAO menuDAO;

	public MenuService(HttpServletRequest request, NcAbstractDAO dao)
	{
		super(request, dao);
		// menuDAO 를 초기화 하지 않을 경우
		if (menuDAO == null)
			menuDAO = (MenuDAO) BeanFinder.getBean(request, "menuDAO");
	}

	private static final Logger logger = LoggerFactory.getLogger(MenuService.class);

	/**
	 * 
	 * @param rootMenuNo
	 * @param admYn
	 * @return
	 * @throws Exception
	 */
	public Collection<Map<String, Object>> menuList(String rootMenuNo, String admYn) throws Exception
	{
		List<String> authorities = EgovUserDetailsHelper.getAuthorities();
		// 접속한 유저가 권한이 없을시 바로 해당 블록에서 벗어난다.
		if (authorities == null || authorities.size() == 0)
		{

			authorities = new ArrayList<String>();
			authorities.add(MetaDataConf.ANONUMOUS_AUTHOR_CODE);

		}

		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();

		whereMap.put("authorCode", authorities);
		whereMap.put("rootMenuNo", rootMenuNo);
		whereMap.put("admYn", admYn);

		Collection<Map<String, Object>> codeLst = menuDAO.menuList(whereMap);

		return codeLst;
	}

	/**
	 * 상단 메뉴를 모두 가져와 트리구조로 변환한다.
	 * 
	 * @return
	 * @throws Exception
	 */
	public List<MenuMap> getGnrheaderMenuTree() throws Exception
	{

//		Collection<Map<String, Object>> codeLst = dao.selectList("menuSelectDAO.selectLeftMenu", whereMap);

		List<String> authorities = EgovUserDetailsHelper.getAuthorities();
		// 접속한 유저가 권한이 없을시 바로 해당 블록에서 벗어난다.
		if (authorities == null || authorities.size() == 0)
		{

			authorities = new ArrayList<String>();
			authorities.add(MetaDataConf.ANONUMOUS_AUTHOR_CODE);

		}

		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();

		whereMap.put("authorCode", authorities);
		whereMap.put("admYn", "N");
		whereMap.put("mainMenuYn", "Y");

		Object userObj = EgovUserDetailsHelper.getAuthenticatedUser();
		if (userObj instanceof LoginVO && authorities.contains(MetaDataConf.LOGIN_USER_AUTHOR_CODE)) // 로그인 시 세션의 authroties 를 체크 할 것
		{
			whereMap.put("esntlId", ((LoginVO) userObj).getUniqId());
		}

		List<MenuMap> menuLst = menuDAO.selectHeaderMenu(whereMap);
		List<MenuMap> newMenuLst = new ArrayList<MenuMap>();

		deepCopyMenuList(menuLst, newMenuLst);

		System.out.println("---------menu---------");
		System.out.println(newMenuLst);
		System.out.println("---------menu---------");

		TreeBuilder<MenuMap> builder = new TreeBuilder<>(newMenuLst, "0");
		List<MenuMap> menuTreeLst = builder.build();

		// json Array
		JSONArray ja = new JSONArray(menuTreeLst);

		System.out.println(ja);

		return menuTreeLst;
	}

	/**
	 * code 계층 구조를 담는 json string 을 리턴한다.
	 * 
	 * @param Url
	 * @return
	 * @throws Exception
	 */
	public List<MenuMap> getLeftMenuLst(String topMenu) throws Exception
	{

//		Collection<Map<String, Object>> codeLst = dao.selectList("menuSelectDAO.selectLeftMenu", whereMap);

		List<String> authorities = EgovUserDetailsHelper.getAuthorities();

		// 접속한 유저가 권한이 없을시 바로 해당 블록에서 벗어난다.
		if (authorities == null || authorities.size() == 0)
		{

			authorities = new ArrayList<String>();
			authorities.add(MetaDataConf.ANONUMOUS_AUTHOR_CODE);

		}

		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();

		whereMap.put("authorCode", authorities);
		whereMap.put("admYn", "N");
		whereMap.put("menuNo", topMenu);

		Object userObj = EgovUserDetailsHelper.getAuthenticatedUser();
		if (userObj instanceof LoginVO && authorities.contains(MetaDataConf.LOGIN_USER_AUTHOR_CODE)) // 로그인 시 세션의 authroties 를 체크 할 것
		{
			whereMap.put("esntlId", ((LoginVO) userObj).getUniqId());
		}

		//
		List<MenuMap> menuLst = menuDAO.selectHeaderMenu(whereMap);
		List<MenuMap> newMenuLst = new ArrayList<MenuMap>();

		deepCopyMenuList(menuLst, newMenuLst);

		System.out.println("---------menu---------");
		System.out.println(newMenuLst);
		System.out.println("---------menu---------");

		TreeBuilder<MenuMap> builder = new TreeBuilder<>(newMenuLst, "0");
		List<MenuMap> menuTreeLst = builder.build();

		// json Array
		JSONArray ja = new JSONArray(menuTreeLst);

		System.out.println(ja);

		return menuTreeLst;
	}

	/**
	 * code 계층 구조를 담는 json string 을 리턴한다.
	 * 
	 * @param Url
	 * @return
	 * @throws Exception
	 */
	public List<MenuMap> getLocationMenuLst() throws Exception
	{

//		Collection<Map<String, Object>> codeLst = dao.selectList("menuSelectDAO.selectLeftMenu", whereMap);

		List<String> authorities = EgovUserDetailsHelper.getAuthorities();

		// 접속한 유저가 권한이 없을시 바로 해당 블록에서 벗어난다.
		if (authorities == null || authorities.size() == 0)
		{

			authorities = new ArrayList<String>();
			authorities.add(MetaDataConf.ANONUMOUS_AUTHOR_CODE);

		}

		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();

		String menuNo = getMenuNo(request);

		whereMap.put("authorCode", authorities);
		whereMap.put("admYn", "N");
		whereMap.put("menuNo", menuNo);

		List<MenuMap> menuLst = menuDAO.selectMenuLocation(whereMap);
//				dao.selectList("menuSelectDAO.selectMenuLocation", whereMap);		

		return menuLst;
	}

	/**
	 * code 계층 구조를 담는 json string 을 리턴한다.
	 * 
	 * @param Url
	 * @return
	 * @throws Exception
	 */
	public List<MenuMap> getLocationMenuLst(String menuNo) throws Exception
	{

//		Collection<Map<String, Object>> codeLst = dao.selectList("menuSelectDAO.selectLeftMenu", whereMap);

		List<String> authorities = EgovUserDetailsHelper.getAuthorities();

		// 접속한 유저가 권한이 없을시 바로 해당 블록에서 벗어난다.
		if (authorities == null || authorities.size() == 0)
		{

			authorities = new ArrayList<String>();
			authorities.add(MetaDataConf.ANONUMOUS_AUTHOR_CODE);

		}

		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();

		whereMap.put("authorCode", authorities);
		whereMap.put("admYn", "N");
		whereMap.put("menuNo", menuNo);

		List<MenuMap> menuLst = menuDAO.selectMenuLocation(whereMap);
//				dao.selectList("menuSelectDAO.selectMenuLocation", whereMap);		

		return menuLst;
	}

	/**
	 * uri 또는 쿼리스트링을 활용하여 menuno 를 가져온다. 되도록 기능수행 시, 해당되는 url 은 경로 변수를 활용하여 menuNo를
	 * 가져온다.
	 * 
	 * @param menuNo
	 * @return
	 */
	public String getMenuNo(HttpServletRequest request) throws Exception
	{
		String uri = request.getRequestURI();// querystring 제외

		QueryStringOutcomBuilder builder = new QueryStringOutcomBuilder(request);

		if ("/WEB-INF/jsp/nexchal/skin/basic/layout.head.gnb.main.jsp".equals(uri))
		{
			logger.debug("some problems occured");
		}

		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();
		whereMap.put(MetaDataConf.URL_KEY, uri);
		logger.info("LinkedHashMap toString");

		logger.info(whereMap + "");

		String menuNo = menuDAO.selectMenuNo(MetaDataConf.SELECT_MENU_NO_SQL_ID, whereMap);
//		dao.selectOne(SELECT_MENU_NO_SQL_ID, whereMap);

		if (menuNo == null || "".equals(menuNo))
		{ // 상단에 쿼리 스트링을 제외한 URL 을 통하여 메뉴아이디가 나오지 않을 시 쿼리스트링을 집어 넣는다.
			menuNo = menuDAO.selectMenuNo(MetaDataConf.SELECT_PATH_MENU_NO_SQL_ID, whereMap);
		}

		if (menuNo == null || "".equals(menuNo))
		{ // 상단에 쿼리 스트링을 제외한 URL 을 통하여 메뉴아이디가 나오지 않을 시 쿼리스트링을 집어 넣는다.
			uri = UrlExtractor.getInstance().getFowardedUrl(request, true);
			whereMap.put(MetaDataConf.URL_KEY, uri);
			menuNo = menuDAO.selectMenuNo(MetaDataConf.SELECT_MENU_NO_SQL_ID, whereMap);
//			dao.selectOne(SELECT_MENU_NO_SQL_ID, whereMap);
		}

		if (menuNo == null || "".equals(menuNo))
		{ //
			uri = UrlExtractor.getInstance().getFowardedUrl(request, true);
			whereMap.put(MetaDataConf.URL_KEY, uri);
			menuNo = menuDAO.selectMenuNo(MetaDataConf.SELECT_PATH_MENU_NO_SQL_ID, whereMap);
//			dao.selectOne(SELECT_PATH_MENU_NO_SQL_ID, whereMap);
		}

		if (menuNo == null || "".equals(menuNo))
		{ // 요청한 요청 파라미터를 활용하여 관련 URL과 연관여부를 판단하여 모든 쿼리스트링을 활용하여 URL 탐색한다.
			uri = UrlExtractor.getInstance().getFowardedUrl(request, false);
			if (uri != null && !uri.contains(".jsp")) // jsp 를 담고 있으면 뭔가 문제 발생하고 있음
			{
				whereMap.put(MetaDataConf.URL_KEY, uri);

				List<String> qryStringLst = builder.build();

				whereMap.put(MetaDataConf.QRY_STR_LST, qryStringLst);

				menuNo = menuDAO.selectMenuNo(MetaDataConf.SELECT_PATH_MENU_NO_SQL_ID, whereMap);
			}

//			dao.selectOne(SELECT_PATH_MENU_NO_SQL_ID, whereMap);
		}

		return menuNo;
	}

	/**
	 * uri 와 menuNo 가 엄격하게 한 쌍이 이뤄져야 하며, 없으면 비어있는 문자열로 리턴한다.
	 * 
	 * @param menuNo
	 * @return
	 */
	public String getMenuNo(String menuNo, HttpServletRequest request) throws Exception
	{
		String uri = UrlExtractor.getInstance().getUrl(request, true);

		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();
		whereMap.put(MetaDataConf.URL_KEY, uri);
		if (menuNo != null && !menuNo.isEmpty())
			whereMap.put("menu_no", menuNo);

		String ret = menuDAO.selectMenuNo(MetaDataConf.SELECT_MENU_NO_SQL_ID, whereMap);

		return ret;
	}

	/**
	 * code 계층 구조를 담는 json string 을 리턴한다.
	 * 
	 * @param Url
	 * @return
	 * @throws Exception
	 */
	public List<MenuMap> selectAllMenuList(Map<String, Object> paramMap) throws Exception
	{

		List<MenuMap> codeLst = dao.selectList("menuSelectDAO.selectAllMenuTree", paramMap);
		// logger.info(codeLst);

		return codeLst;
	}

	/**
	 * 메뉴 목록을 가져와 tree 구조로 변환후 json 스크링을 리턴한다.
	 * 
	 * @return
	 * @throws Exception
	 */
	public String menuTree(Map<String, Object> paramMap) throws Exception
	{
		List<MenuMap> menuLst = selectAllMenuList(paramMap);
		TreeBuilder<MenuMap> builder = new TreeBuilder<>(menuLst, "0");
		List<? extends TreeNode> menuTreeLst = builder.build();

		// logger.info(menuTreeLst);

		JSONObject jo = new JSONObject();
		jo.put("result", true);

		Map<String, Object> data = new LinkedHashMap<String, Object>();
		data.put("contents", menuTreeLst);
		jo.put("data", data);

		// logger.info("jo: " + jo);

		return jo.toString();

	}

	/**
	 * 메뉴 목록을 가져와 tree 구조로 변환후 json 스크링을 리턴한다.
	 * 
	 * @return
	 * @throws Exception
	 */
	public String selectAllMenuJson() throws Exception
	{
		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();

		List<Map<String, Object>> menuLst = dao.selectList("menuSelectDAO.selectAllMenuTree", whereMap);

		JSONObject jo = new JSONObject();
		jo.put("result", true);

		Map<String, Object> data = new LinkedHashMap<String, Object>();
		data.put("contents", menuLst);
		jo.put("data", data);

		logger.info("jo: " + jo);

		return jo.toString();
	}

	/**
	 * 메모리 공간에 있는 menu snap shot 과 사용자 권한 목록을 가져와서 비교해서 계속 넣는다.
	 * 
	 * @param authLst
	 * @return
	 * @throws Exception
	 */
	public List<MenuMap> getAuthMenuTree(List<String> authLst) throws Exception
	{

		// 임시 기억된 메뉴 전체 목록을 가져오고
		MenuSnapShot<MenuMap> snapshot = MenuSnapShot.getInstance();
		MenuMap map = snapshot.load();

		// 사용자의 인자를 가져온 권한 목록을 가져와서 순환 배치해서 비교한다.
		// 1. 개발자는 모든 권한을 얻는다.
		// 2. 관리자는 개발자 권한을 제외한 모든 권한을 얻는다.
		// 3. 하나 하나씩 방문해서 비교 분석해야 한다.

		// 이름을 잘 짓고 잘 설계해야 한다. 이름을 어찌 할까

		return null;
	}

	public static void deepCopyMenuList(List<MenuMap> src, List<MenuMap> dst)
	{
		if (src == null)
			return;
		for (MenuMap tmp : src)
		{
			dst.add(tmp.clone());
		}
	}
}
