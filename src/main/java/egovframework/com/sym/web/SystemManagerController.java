package egovframework.com.sym.web;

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
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.btn.BtnCntlr;
import nexchal.com.mvc.cntlr.frm.SearchFrm;
import nexchal.com.mvc.cntlr.toast.GridInfoToModel;

@Controller
public class SystemManagerController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(SystemManagerController.class);
	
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

		CntlrCom nc1 = new SearchFrm(request, response, dao, true);		
		CntlrCom nc2 = new BtnCntlr(request, response, dao);
		nc2.action(model);

		CntlrCom nc3 = new GridInfoToModel(request, response, dao);
		nc3.action(model);

		return nc1.action(model).toString();
	}
	
	@RequestMapping(value = "/adm/{type}/manage/{depth1}")
	public String depth1(@PathVariable("depth1") String depth1, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());

		return html(paramMap,request, response, model);
	}
	
	
	@RequestMapping(value = "/adm/{type}/manage/{depth1}/{depth2}")
	public String depth2(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return html(paramMap,request, response, model);
	}
	
	@RequestMapping(value = "/adm/{type}/manage/{depth1}/{depth2}/{depth3}")
	public String depth3(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return html(paramMap,request, response, model);
	}
	
	@RequestMapping(value = "/adm/{type}/manage/{depth1}/{depth2}/{depth3}/{depth4}")
	public String depth4(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return html(paramMap,request, response, model);
	}
	
	@RequestMapping(value = "/adm/{type}/manage/{depth1}/{depth2}/{depth3}/{depth4}/{depth5}")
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
