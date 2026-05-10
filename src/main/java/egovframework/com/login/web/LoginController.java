package egovframework.com.login.web;

import java.util.Map;


import javax.servlet.http.HttpServletRequest;

import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import egovframework.com.cmm.LoginVO;
import nexchal.com.auth.EgovLoginService;
import nexchal.com.auth.login.IDPWLogin;
import nexchal.com.auth.login.SecurityLoginProcessor;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.security.RequestWrapperForSecurity;
import nexchal.com.util.JavaScript;
import nexchal.com.var.MessageCollection;
import nexchal.com.var.MetaDataConf;
import nexchal.com.var.UrlConstant;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import org.springframework.web.context.support.WebApplicationContextUtils;

@Controller
public class LoginController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(LoginController.class);

	/**
	 * 로그인 폼
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.MEMBER_LOGIN_FORM)
	public String loginPage(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		SimpleCntlr facade = new SimpleCntlr(request, response, dao, UrlConstant.MEMBER_LOGIN_FORM);
		return facade.action(model);		
	}

	/**
	 * 로그인 처리한다.
	 * 
	 * 
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.MEMBER_LOGIN)
	public void actionLogin(@ModelAttribute("loginVO") LoginVO loginVO, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		// nexchal.properties 참조한다.

		// ID PW 로그인 방식을 사용한다.

		IDPWLogin auth = new IDPWLogin(dao, "loginDAO.actionLogin");
		LoginVO vo = auth.getMemberByLogin(loginVO);
		
		logger.info("vo : " + vo);	

		if (vo == null)
		{
			String failuremsg = egovMessageSource.getMessage(MessageCollection.FAIL_COMMON_LOGIN);
			JavaScript script = JavaScript.historybackAndMessage(failuremsg);
			script.execute(request, response);
			return;
		}

		if (!"P".equals(vo.getUserSttusCode()))
		{
			String failuremsg = egovMessageSource.getMessage(MessageCollection.INFO_APPROVE_ING_MSG);
			JavaScript script = JavaScript.historybackAndMessage(failuremsg);
			script.execute(request, response);
			return;
		}

		SecurityLoginProcessor secProc = new SecurityLoginProcessor(MetaDataConf.SESSION_LOGINVO_KEY);
		secProc.setSecure(vo, request, response);

		// null 상태 자바스크립트를 초기화 하여
	}

	/**
	 * 일반(스프링 시큐리티) 로그인을 처리한다
	 * 
	 * @param vo      - 아이디, 비밀번호가 담긴 LoginVO
	 * @param request - 세션처리를 위한 HttpServletRequest
	 * @return result - 로그인결과(세션정보)
	 * @exception Exception
	 */
	public String actionSecurityLogin(@ModelAttribute("loginVO") LoginVO loginVO, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{

		EgovLoginService loginService = new EgovLoginService(request);

		// 1. 일반 로그인 처리
		LoginVO resultVO = loginService.actionLogin(loginVO);

		boolean loginPolicyYn = true;

		if (resultVO != null && resultVO.getId() != null && !resultVO.getId().equals("") && loginPolicyYn)
		{

			// 2. spring security 연동
			request.getSession().setAttribute("LoginVO", resultVO);

			UsernamePasswordAuthenticationFilter springSecurity = null;

			ApplicationContext act = WebApplicationContextUtils.getRequiredWebApplicationContext(request.getSession().getServletContext());

			Map<String, UsernamePasswordAuthenticationFilter> beans = act.getBeansOfType(UsernamePasswordAuthenticationFilter.class);

			if (beans.size() > 0)
			{

				springSecurity = (UsernamePasswordAuthenticationFilter) beans.values().toArray()[0];
				springSecurity.setUsernameParameter("egov_security_username");
				springSecurity.setPasswordParameter("egov_security_password");
				springSecurity.setRequiresAuthenticationRequestMatcher(new AntPathRequestMatcher(request.getServletContext().getContextPath() + "/egov_security_login", "POST"));

			} else
			{
				throw new IllegalStateException("No AuthenticationProcessingFilter");
			}

			springSecurity.setContinueChainBeforeSuccessfulAuthentication(false); // false 이면 chain 처리 되지 않음.. (filter가
																					// 아닌 경우 false로...)

			springSecurity.doFilter(new RequestWrapperForSecurity(request, resultVO.getUserSe() + resultVO.getId(), resultVO.getPassword()), response, null);

			return "forward:" + UrlConstant.MAIN_PAGE; // 성공 시 페이지.. (redirect 불가)

		} else
		{

//			model.addAttribute("message", egovMessageSource.getMessage("fail.common.login"));
			return "forward:/"; // 성공 시 페이지.. (redirect 불가)
		}

	}
}
