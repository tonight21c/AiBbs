package egovframework.com.login.web;

import java.util.Map;

import javax.annotation.Resource;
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
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.security.RequestWrapperForSecurity;

import nexchal.com.var.MetaDataConf;
import nexchal.com.var.UrlConstant;

import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

import org.springframework.web.context.support.WebApplicationContextUtils;

@Controller
public class LogoutController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(LogoutController.class);	

	/**
	 * 로그아웃 처리
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.MEMBER_LOGOUT)
	public String actionLogout(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, 
			HttpServletResponse response, ModelMap model) throws Exception
	{
		return "redirect:/egov_security_logout";
	}

}
