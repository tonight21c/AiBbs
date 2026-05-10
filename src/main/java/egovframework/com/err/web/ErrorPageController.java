package egovframework.com.err.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;

@Controller
@RequestMapping("/error/")
public class ErrorPageController extends BizinfoContext
{
	
	private static final Logger logger = LoggerFactory.getLogger(ErrorPageController.class);
	/**
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */	
	@RequestMapping(value = "{code}" )
	public String errorPage(@PathVariable("code") Integer code, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.debug("errorPage called code : " + code);		
		response.setStatus(code);		
		model.addAttribute("statusCode", code);
		
		SimpleCntlrNotMenuRelated facade = new SimpleCntlrNotMenuRelated(request, response, dao);
		return facade.action(model);
		
		
	}
}
