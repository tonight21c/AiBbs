package egovframework.com.ajax.web;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.model.SqlMapData;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;

/**
 * 
 * @author tonig
 *
 */
@Controller
@RequestMapping("/ajax/form/modify/")
public class AjaxModifyFrmController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(AjaxModifyFrmController.class);
	
	
	/**
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	private String html(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		SqlMapData dataFacade = new SqlMapData(request, response, dao);
		dataFacade.action(model,paramMap);		
		
		SimpleCntlrNotMenuRelated facade = new SimpleCntlrNotMenuRelated(request, response, dao);
		return facade.action(model);
	}
	

	
	@RequestMapping(value = "{depth1}")
	public String depth1(@PathVariable("depth1") String depth1, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());

		return html(paramMap,request, response, model);
	}
	
	
	@RequestMapping(value = "{depth1}/{depth2}")
	public String depth2(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return html(paramMap,request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}")
	public String depth3(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return html(paramMap,request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}")
	public String depth4(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return html(paramMap,request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}")
	public String depth5(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return html(paramMap, request, response, model);
	}
}
