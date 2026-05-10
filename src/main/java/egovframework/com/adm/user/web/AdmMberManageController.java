package egovframework.com.adm.user.web;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.com.cmm.BizinfoContext;
import egovframework.com.cmm.LoginVO;
import nexchal.com.api.DtlJsonServletWriter;
import nexchal.com.api.SimpleTextMessgeWriter;
import nexchal.com.auth.login.PWInitializer;
import nexchal.com.var.MessageCollection;
import nexchal.com.var.MetaDataConf;
import nexchal.com.var.UrlConstant;

@Controller
public class AdmMberManageController extends BizinfoContext
{
	
	private static final Logger logger = LoggerFactory.getLogger(AdmMberManageController.class);

	
	/**
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.INIT_PASSWORD)
	public void initPassword(@ModelAttribute("loginVO") LoginVO loginVO, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{ 		
		System.out.println("loginVO : "+loginVO);
		
		PWInitializer initializer = new PWInitializer(dao, MetaDataConf.UPDATE_USER_PASSWORD);
		initializer.initPassword(loginVO);
		
		DtlJsonServletWriter writer = new DtlJsonServletWriter();
		
		writer.write(MessageCollection.API_SIMPLE_SUCCES, response);
		
		// message-common.properties
//		String successMsg = egovMessageSource.getMessage(MessageCollection.API_SIMPLE_SUCCES);
//		SimpleTextMessgeWriter writer = new SimpleTextMessgeWriter();
//		writer.write(successMsg, response);		
	}
}
