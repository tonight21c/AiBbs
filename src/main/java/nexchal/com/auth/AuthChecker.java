package nexchal.com.auth;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper;
import org.json.JSONArray;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import egovframework.com.cmm.LoginVO;
import nexchal.com.context.BeanFinder;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.menu.MenuService;
import nexchal.com.tree.TreeBuilder;
import nexchal.com.tree.TreeNode;
import nexchal.com.var.MetaDataConf;

/**
 * 권한 구조를 활용하여, 접근 가능 여부를 체크하는 클래스
 * @author tonig
 *
 */
public class AuthChecker
{

	private static final Logger logger = LoggerFactory.getLogger(AuthChecker.class);

	public static String SELECT_AUTH_TREE_SQL_ID = "authDao.selectAuthTree";
	public static String SELECT_MENU_AUTH_LIST_SQL_ID = "authDao.selectMenuAuthList";	
	

	private NcAbstractDAO dao;
	private String rootAuthCode;	

	public AuthChecker(String rootAuthCode, NcAbstractDAO dao)
	{
		this.rootAuthCode = rootAuthCode;
		this.dao = dao;
	}	
	
	/**
	 * 메뉴에 해당되는 권한을 확인한다.
	 * 
	 * @param dao
	 * @return 해당 메뉴의 권한 목록을 가져온다.
	 * @throws Exception
	 */
	public List<String> getMenuAuthLst(NcAbstractDAO dao, HttpServletRequest request, String menuNo) throws Exception
	{
		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();

		whereMap.put("MENU_NO", menuNo);

		return dao.selectList(SELECT_MENU_AUTH_LIST_SQL_ID, whereMap);

	}

	/**
	 * 
	 * @param dao
	 * @param menuNo
	 * @return 메뉴 권한의 목록을 컴마를 붙인 문자열로 반환한다.
	 * @throws Exception
	 */
	public String getMenuAuthStrWithComma(NcAbstractDAO dao, HttpServletRequest request, String menuNo) throws Exception
	{
		List<String> lst = getMenuAuthLst(dao, request, menuNo);
		return getMenuAuthStrWithComma(lst);
	}

	/**
	 * 
	 * @param lst
	 * @return
	 * @throws Exception
	 */
	public String getMenuAuthStrWithComma(List<String> lst) throws Exception
	{
		String authStr = "";

		if (lst != null && lst.size() > 0)
		{
			String[] lstAr = (String[]) lst.toArray();
			authStr = String.join(",", lstAr);
		}

		logger.info("Auth Str : " + authStr);

		return authStr;

	}
	
	/**
	 * 권한 획득 여부 체크
	 * 
	 * @param dao
	 * @param authCode     // 메뉴의 권한 코드
	 * @param userAuthCode // 사용자가 소유하고 있는 권한코드
	 * @return 권한을 갖고 있으면 true 로 반환한다.
	 */
	public boolean hasObtainedAuth(NcAbstractDAO dao, HttpServletRequest request, String menuNo) throws Exception
	{
		// 같으면 트리 구조로 비교할 필요는 없다.
		

		List<TreeNode> authLst = authList(dao); // 권한 목록을 가져온다.
		List<Object> ancestorLst = new ArrayList<Object>(); // 점검할 조상 노드의 권한을 담을 객체
		
		MenuService menuService = new MenuService(request, dao);
		// uri 와 menuNo 가 엄격하게 한 쌍이 이뤄져야 함.
		menuNo = menuService.getMenuNo(menuNo, request);
		
		List<String> menuAuthLst = getMenuAuthLst(dao, request, menuNo);
		
		for(String menuAuth : menuAuthLst)
		{
			addAncestorAuthCodeLst(authLst, menuAuth, ancestorLst);
		}
		
		LoginVO user = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();
		
		boolean isAuth = false;

//		return ancestorLst.contains(userAuthCode);
		return false;
	}

	/**
	 * 권한 획득 여부 체크
	 * 부서별 권한??? 
	 * @param dao
	 * @param authCode     // 메뉴의 권한 코드
	 * @param userAuthCode // 사용자가 소유하고 있는 권한코드
	 * @return 권한을 갖고 있으면 true 로 반환한다.
	 */
	public boolean hasObtainedAuth(NcAbstractDAO dao, String authCode, String userAuthCode) throws Exception
	{
		// 같으면 트리 구조로 비교할 필요는 없다.
		if (authCode != null && authCode.equals(userAuthCode))
			return true;
		if (userAuthCode != null && userAuthCode.equals(authCode))
			return true;

		List<TreeNode> authLst = authList(dao); // 권한 목록을 가져온다.
		List<Object> ancestorLst = new ArrayList<Object>(); // 점검할 조상 노드의 권한을 담을 객체

		addAncestorAuthCodeLst(authLst, authCode, ancestorLst);

		return ancestorLst.contains(userAuthCode);
	}

	/**
	 * 재귀 호출을 활용하여 레벨을 거슬러 올라가서 조상 권한 코드를 등록한다.
	 * 
	 * @param authLst
	 * @param authCode
	 * @return
	 */
	public void addAncestorAuthCodeLst(List<TreeNode> authLst, String authCode, List<Object> ancestorLst)
	{
		if (ancestorLst == null)
			return;
		for (TreeNode tmp : authLst) // 
		{
			if (tmp.equals(authCode))
			{
				// 부모 노드의 id를 입력한다.
				ancestorLst.add(tmp.getParentId());
				// 재귀 호출 구문
				addAncestorAuthCodeLst(authLst, tmp.getParentId().toString(), ancestorLst);
			}
		}

	}

	/**
	 * 
	 * @param dao
	 * @return
	 * @throws Exception
	 */
	public List<TreeNode> authList(NcAbstractDAO dao) throws Exception
	{
		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();

		List<TreeNode> lst = dao.selectList(SELECT_AUTH_TREE_SQL_ID, whereMap);
//		lst = buildAuthTree(lst);
		JSONArray ja = new JSONArray(lst);

		logger.info(ja.toString());

		return lst;

	}

	/**
	 * 권한 계층 리스트를 만든다.
	 * 
	 * @param tblLst
	 * @return
	 */
	public List<TreeNode> buildAuthTree(List<TreeNode> authLst)
	{
		TreeBuilder<TreeNode> builder = new TreeBuilder<>(authLst, rootAuthCode);
		return builder.build();
	}
}
