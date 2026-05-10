package egovframework.com.cmm.interceptor;

import egovframework.com.bbs.util.BbsSecurityChecker;
import nexchal.com.auth.AuthChecker;
import nexchal.com.context.BeanFinder;
import nexchal.com.dao.NcAbstractDAO;

import org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.ModelAndViewDefiningException;
import org.springframework.web.servlet.mvc.WebContentInterceptor;

/**
 * 인증여부 체크 인터셉터
 * @author 공통서비스 개발팀 서준식
 * @since 2011.07.01
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자          수정내용
 *  -------    --------    ---------------------------
 *  2011.07.01  서준식          최초 생성
 *  2011.09.07  서준식          인증이 필요없는 URL을 패스하는 로직 추가
 *  2014.06.11  이기하          인증이 필요없는 URL을 패스하는 로직 삭제(xml로 대체)
 *  </pre>
 */

public class BBSAuthInterceptor extends WebContentInterceptor 
{
	
	public static String PARAM_MENU_NO = "menuNo";
	
	private static final Logger logger = LoggerFactory.getLogger(BBSAuthInterceptor.class);
	
	private BbsSecurityChecker checker = new BbsSecurityChecker();

	/**
	 * 세션에 계정정보(LoginVO)가 있는지 여부로 인증 여부를 체크한다.
	 * 계정정보(LoginVO)가 없다면, 로그인 페이지로 이동한다.
	 */
	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws ServletException {

		// 로그인 하지 않을 시 체크해서 다시 돌려 보내고		
//		if(!isAuthenticated) { //  로그인 여부를 체크해서 로그인 화면으로 돌려보낸다.
//			ModelAndView modelAndView = new ModelAndView("redirect:/uat/uia/egovLoginUsr.do");
//			throw new ModelAndViewDefiningException(modelAndView);
//		}
		
		
		
		//hasGranted(request, membersAuth, menuAuth);
		try
		{
			return checker.isAuthorized(request, response);
		}
		catch(Exception e)
		{
			
		}
		
		
		return false;
	}

}
