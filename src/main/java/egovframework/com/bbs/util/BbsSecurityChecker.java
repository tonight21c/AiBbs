package egovframework.com.bbs.util;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;

import egovframework.com.cmm.BizinfoContext;
import egovframework.com.cmm.LoginVO;
import nexchal.com.bbs.BbsInfo;
import nexchal.com.bbs.BbsInfoBuilder;
import nexchal.com.bbs.vo.BbsMasterVO;
import nexchal.com.bbs.vo.BbsVO;
import nexchal.com.context.BeanFinder;
import nexchal.com.context.BeanNames;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.DummyCntlr;
import nexchal.com.mvc.data.model.MapperDataModelBuilder;

import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.util.cache.CacheStorage;
import nexchal.com.var.CacheNames;
import nexchal.com.var.MetaDataConf;

/**
 * 게시판 보안 체크 클래스
 * @author tonig
 *
 */
public class BbsSecurityChecker
{
	public static int ADMIN_AUTHORIZED = 1;
	public static int MNG_AUTHORIZED = 2;
	public static int USER_AUTHORIZED = 3;
	public static int NOT_LOGIN = 9;
	
	private static final Logger logger = LoggerFactory.getLogger(BbsSecurityChecker.class);
	
	/**
	 * 
	 * @param request : 컨텍스트 객체 반드시 필요함
	 * @return
	 */
	public boolean isAuthorized(HttpServletRequest request, HttpServletResponse response) throws Exception
	{
		
		String uri = request.getRequestURI();
		
		// url 이 없다면 죄다 권한 없다고 리턴한다.		
		if(uri == null ) return true;
		
		// 
		List<String> authorities = EgovUserDetailsHelper.getAuthorities();
		
		Object user = EgovUserDetailsHelper.getAuthenticatedUser();
		
		// 관리자 권한 코드를 가져온다.
		String adminAuthor = MetaDataConf.AUTHOR_CODE_ADMIN;		
		BizinfoContext context = (BizinfoContext) BeanFinder.getBean(request, "bbsViewController");
		
		NcAbstractDAO dao = context.getDao();
		
		// 게시판 마스터 정보 가져온다.
		DummyCntlr cntlr = new DummyCntlr(request,response,dao);
		BbsInfoBuilder builder = new BbsInfoBuilder(cntlr);		
		BbsInfo bbsInfo = builder.build();
		
		BbsMasterVO masterVO = bbsInfo.getBbsMasterVO();
		String tyCode = masterVO.getBbsTyCode();
		
		
		// 메뉴값을 가져오기 위한 서비스 객체
//		MenuService menuService = new MenuService(request, dao);
		
		
		/* BBST01	일반게시판
		BBST02	익명게시판
		BBST03	공지게시판
		*/
		// 익명게시판일 경우 관계 없이 리턴한다.
		if("BBST02".equals(tyCode)) return true;		
		
		// 권한들을 순환반복하여 권한을 모두 체크한다.
		for(String author : authorities)
		{
			if(adminAuthor.contains(author)) return true;
		}
		
		// 로그인 되어 있으면 관리자 권한 여부 파악한다.
		if(EgovUserDetailsHelper.isAuthenticated())
		{
			logger.info("user : " + user);
			CacheStorage cacheStorage = (CacheStorage)BeanFinder.getBean(request, BeanNames.CACHE_STORAGE) ;
			
			//게시판 관리자 권한 갯수를 카운팅한다.
			Integer authCnt = dao.selectCachedOne(cacheStorage, CacheNames.BBS_MANAGER_CHECK_CACHE_NAME, MetaDataConf.CHECK_BBS_MNG_AUTH, user);		
			if(authCnt > 0 ) return true;
		}		
		// 목록과 상세보기일 경우

		
		// 일반 사용자이며, 등록페이지 진입할 경우
		if(authorities.contains(MetaDataConf.ROLE_USER_MEMBER) && uri.contains("/regist"))
		{
			return true;
		}
		
		
		
		// 일반 사용자이며, 수정페이지 진입할 경우
		if(authorities.contains(MetaDataConf.ROLE_USER_MEMBER) && uri.contains("/modify"))
		{
			Map<String, Object> paramMap = new RequestParamMapbuilder(request).build();

			MapperDataModelBuilder facade1 = new MapperDataModelBuilder(cntlr);
			ModelMap newModelMap = facade1.build(paramMap);
			
			BbsVO vo = (BbsVO)newModelMap.get("result");
			
			String frstRegisterId =  vo.getFrstRegisterId();
			String lastUpdusrId =  vo.getLastUpdusrId();
			
			LoginVO loginVO = (LoginVO)user;
			
			
			if ( !loginVO.getEsntlId().equals(frstRegisterId) // 고유ID를 활용하여 최초 등록자 ID 비교
					&& !loginVO.getEsntlId().equals(lastUpdusrId) // 고유ID를 활용하여 최종 수정자 ID 비교 
					)			
			{
				return false;
			}
		}
		
		
		
		
		
		return true;
	}
}