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
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;

import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.toast.ToastGridModifyCntlrCom;
import nexchal.com.mvc.cntlr.toast.ajax.SendDummyJson;
import nexchal.com.security.SecurityManageContext;
import nexchal.com.var.ToastUIVars;


@Controller
public class ToastGridAjaxModifyManagerController extends SecurityManageContext
{
	private static final Logger logger = LoggerFactory.getLogger(ToastGridAjaxModifyManagerController.class);
		
	/**
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	private void update(Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("paramMap : " + paramMap);
		CntlrCom nc = new ToastGridModifyCntlrCom(request, response, dao);
		nc.action(model);

		CntlrCom dummy = new SendDummyJson(request, response, dao, ToastUIVars.CRUD_U);

		dummy.action(model);
		
		String uri = request.getRequestURI();
		
		// 보안설정하면 저장되어 있는 설정정보를 업데이트 한다.
		if(uri.contains(SECURITY_SETTING_URI_CODE)) 	updateSecuredObjectConfigUpdate();
		cacheEvictor.evictAllCaches();
	}
	

	
	@RequestMapping(value = "/adm/{type}/grid/modify/{depth1}" , method = RequestMethod.POST)
	public void depth1(@PathVariable("depth1") String depth1
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());

		update(paramMap, request, response, model);
	}
	
	
	@RequestMapping(value = "/adm/{type}/grid/modify/{depth1}/{depth2}" , method = RequestMethod.POST)
	public void depth2(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			,@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		update(paramMap, request, response, model);
	}
	
	@RequestMapping(value = "/adm/{type}/grid/modify/{depth1}/{depth2}/{depth3}" , method = RequestMethod.POST)
	public void depth3(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		update(paramMap, request, response, model);
	}
	
	@RequestMapping(value = "/adm/{type}/grid/modify/{depth1}/{depth2}/{depth3}/{depth4}" , method = RequestMethod.POST)
	public void depth4(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		update(paramMap, request, response, model);
	}
	
	@RequestMapping(value = "/adm/{type}/grid/modify/{depth1}/{depth2}/{depth3}/{depth4}/{depth5}" , method = RequestMethod.POST)
	public void depth5(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		update(paramMap, request, response, model);
	}
	
	@RequestMapping(value = "/adm/{type}/grid/modify/{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}" , method = RequestMethod.POST)
	public void depth6(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @PathVariable("depth6") String depth6
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		update(paramMap, request, response, model);
	}
	
	@RequestMapping(value = "/adm/{type}/grid/modify/{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}/{depth7}" , method = RequestMethod.POST)
	public void depth7(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @PathVariable("depth6") String depth6
			, @PathVariable("depth7") String depth7
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		update(paramMap, request, response, model);
	}
	
	@RequestMapping(value = "/adm/{type}/grid/modify/{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}/{depth7}/{depth8}" , method = RequestMethod.POST)
	public void depth8(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @PathVariable("depth6") String depth6
			, @PathVariable("depth7") String depth7
			, @PathVariable("depth8") String depth8
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		update(paramMap, request, response, model);
	}
	
	@RequestMapping(value = "/adm/{type}/grid/modify/{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}/{depth7}/{depth8}/{depth9}" , method = RequestMethod.POST)
	public void depth8(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @PathVariable("depth6") String depth6
			, @PathVariable("depth7") String depth7
			, @PathVariable("depth8") String depth8
			, @PathVariable("depth9") String depth9
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		update(paramMap, request, response, model);
	}
}
