package egovframework.com.form.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.frm.InsertFrmInput;
import nexchal.com.mvc.cntlr.frm.UpdateFrm;

/**
 * 
 * @author tonig
 *
 */
@Controller
@RequestMapping("/page/modify/form/")
public class ModifyFrmController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(ModifyFrmController.class);
	
	
	/**
	 * 실질적으로 변경한다. 로직 변경 시 꼭 필요하다
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	private Object form(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		CntlrCom nc2 = new UpdateFrm(request, response, dao);		

		return nc2.action(model).toString();
	}
	

	
	@RequestMapping(value = "{depth1}")
	public Object depth1(@PathVariable("depth1") String depth1, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return form(request, response, model);
	}
	
	
	@RequestMapping(value = "{depth1}/{depth2}")
	public Object depth2(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return form(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}")
	public Object depth3(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return form(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}")
	public Object depth4(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return form(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}")
	public Object depth5(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return form(request, response, model);
	}
}
