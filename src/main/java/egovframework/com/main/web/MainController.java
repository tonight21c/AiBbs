package egovframework.com.main.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.egovframe.rte.fdl.security.intercept.EgovReloadableFilterInvocationSecurityMetadataSource;
import org.egovframe.rte.fdl.security.intercept.UrlResourcesMapFactoryBean;
import org.egovframe.rte.fdl.security.userdetails.jdbc.EgovJdbcUserDetailsManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;
import nexchal.com.var.UrlConstant;

@Controller
public class MainController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(MainController.class);

	/**
	 * 메인페이지 URL 처리
	 * 
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.MAIN_PAGE)
	public String main(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{

		logger.debug(UrlConstant.MAIN_PAGE + " has been opened");
		System.out.println("status code : " + response.getStatus());

		SimpleCntlrNotMenuRelated facade = new SimpleCntlrNotMenuRelated(request, response, dao);
		return facade.action(model);
	}

	/**
	 * 메인페이지 URL 처리
	 * 
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("/cmm/main/treeCommandTest.do")
	public void treeCommandTest(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.debug("/cmm/main/mainPage.do opened");
		System.out.println("status code : " + response.getStatus());

		SimpleCntlr facade = new SimpleCntlr(request, response, dao);

	}
}