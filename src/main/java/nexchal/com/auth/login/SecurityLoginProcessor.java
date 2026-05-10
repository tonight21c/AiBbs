package nexchal.com.auth.login;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.context.ApplicationContext;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.context.support.WebApplicationContextUtils;

import egovframework.com.cmm.LoginVO;
import nexchal.com.security.RequestWrapperForSecurity;

/**
 * 로그인 후 spring security 모듈간 연동 기능 수행
 * @author tonig
 *
 */
public class SecurityLoginProcessor
{
	
	private boolean loginPolicyYn = true;
	
	private String sessionLoginVOKey;
	
	public SecurityLoginProcessor(String sessionLoginVOKey)
	{
		this.sessionLoginVOKey = sessionLoginVOKey;
	}
	
	public SecurityLoginProcessor(boolean loginPolicyYn, String sessionLoginVOKey)
	{
		this.loginPolicyYn = loginPolicyYn;
		this.sessionLoginVOKey = sessionLoginVOKey;
	}
	
	/**
	 * 
	 * @param resultVO
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public boolean setSecure(LoginVO resultVO, HttpServletRequest request, HttpServletResponse response) throws Exception
	{

		// 1. 일반 로그인 처리
		if (resultVO != null && resultVO.getId() != null && !resultVO.getId().equals("") && loginPolicyYn)
		{

			// 2. spring security 연동
			request.getSession().setAttribute(sessionLoginVOKey, resultVO);

			// 스프링 보안 객체를 초기화 하여
			UsernamePasswordAuthenticationFilter springSecurity = null;

			// context 객체를 소환한다.
			ApplicationContext act = WebApplicationContextUtils.getRequiredWebApplicationContext(request.getSession().getServletContext());

			// 스프링 security bean 목록을 가져온다.
			Map<String, UsernamePasswordAuthenticationFilter> beans = act.getBeansOfType(UsernamePasswordAuthenticationFilter.class);

			if (beans.size() > 0)
			{

				springSecurity = (UsernamePasswordAuthenticationFilter) beans.values().toArray()[0];
				springSecurity.setUsernameParameter("egov_security_username");
				springSecurity.setPasswordParameter("egov_security_password");
				springSecurity.setRequiresAuthenticationRequestMatcher(
						new AntPathRequestMatcher(
								request.getServletContext().getContextPath() + "/egov_security_login", "POST"
						)
				);

			}
			else
			{
				throw new IllegalStateException("No AuthenticationProcessingFilter");
			}

			springSecurity.setContinueChainBeforeSuccessfulAuthentication(false); // false 이면 chain 처리 되지 않음.. (filter가
																					// 아닌 경우 false로...)

			springSecurity.doFilter(
					new RequestWrapperForSecurity(request, resultVO.getUserSe()+ resultVO.getId(), resultVO.getPassword())
					, response
					, null);

			return true;

		} 
		return false;

	}
}
