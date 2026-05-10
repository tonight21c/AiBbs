package egovframework.com.toast.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.ajax.SimpleJsonDataSender;
import nexchal.com.mvc.cntlr.excel.upload.ExcelUploadCntlr;
import nexchal.com.mvc.cntlr.toast.ajax.ToastGridPagingList;

/**
 * 
 * @author tonig
 *
 */
@Controller
@RequestMapping("/grid/data/")
public class GridDataController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(GridDataController.class);
	
	
	/**
	 * 실질적으로 변경한다. 로직 변경 시 꼭 필요하다
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	private void selectData(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		CntlrCom nc = new ToastGridPagingList(request, response, dao);
		logger.debug("params : " + request.getParameterMap() );
		nc.action(model);
	}
	

	
	@RequestMapping(value = "{depth1}" , method = RequestMethod.POST)
	public void depth1(@PathVariable("depth1") String depth1, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());

		selectData(request, response, model);
	}
	
	
	@RequestMapping(value = "{depth1}/{depth2}" , method = RequestMethod.POST)
	public void depth2(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		selectData(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}" , method = RequestMethod.POST)
	public void depth3(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		selectData(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}" , method = RequestMethod.POST)
	public void depth4(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		selectData(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}" , method = RequestMethod.POST)
	public void depth5(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		selectData(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}" , method = RequestMethod.POST)
	public void depth6(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @PathVariable("depth6") String depth6
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		selectData(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}/{depth7}" , method = RequestMethod.POST)
	public void depth7(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @PathVariable("depth6") String depth6
			, @PathVariable("depth7") String depth7
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		selectData(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}/{depth7}/{depth8}" , method = RequestMethod.POST)
	public void depth8(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @PathVariable("depth6") String depth6
			, @PathVariable("depth7") String depth7
			, @PathVariable("depth8") String depth8
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		selectData(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}/{depth7}/{depth8}/{depth9}" , method = RequestMethod.POST)
	public void depth8(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @PathVariable("depth6") String depth6
			, @PathVariable("depth7") String depth7
			, @PathVariable("depth8") String depth8
			, @PathVariable("depth9") String depth9
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		selectData(request, response, model);
	}
}
