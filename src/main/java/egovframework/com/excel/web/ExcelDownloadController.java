package egovframework.com.excel.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.View;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.ajax.SimpleJsonDataSender;
import nexchal.com.mvc.cntlr.excel.down.ExcelDownloadCntlr;
import nexchal.com.mvc.cntlr.toast.ajax.ToastGridPagingList;

/**
 * 
 * @author tonig
 *
 */
@Controller
@RequestMapping("/excel/down/")
public class ExcelDownloadController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(ExcelDownloadController.class);
	
	
	/**
	 * 실질적으로 변경한다. 로직 변경 시 꼭 필요하다
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	private View excelDownload(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		ExcelDownloadCntlr nc = new ExcelDownloadCntlr(request, response, dao);
		return nc.action(model);
	}
	

	
	@RequestMapping(value = "{depth1}" , method = RequestMethod.POST)
	public View depth1(@PathVariable("depth1") String depth1, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());

		return excelDownload(request, response, model);
	}
	
	
	@RequestMapping(value = "{depth1}/{depth2}" , method = RequestMethod.POST)
	public View depth2(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return excelDownload(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}" , method = RequestMethod.POST)
	public View depth3(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return excelDownload(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}" , method = RequestMethod.POST)
	public View depth4(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return excelDownload(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}" , method = RequestMethod.POST)
	public View depth5(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return excelDownload(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}" , method = RequestMethod.POST)
	public View depth6(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @PathVariable("depth6") String depth6
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return excelDownload(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}/{depth7}" , method = RequestMethod.POST)
	public View depth7(@PathVariable("depth1") String depth1
			, @PathVariable("depth2") String depth2
			, @PathVariable("depth3") String depth3
			, @PathVariable("depth4") String depth4
			, @PathVariable("depth5") String depth5
			, @PathVariable("depth6") String depth6
			, @PathVariable("depth7") String depth7
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("getRequestURI : " + request.getRequestURI());
		return excelDownload(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}/{depth7}/{depth8}" , method = RequestMethod.POST)
	public View depth8(@PathVariable("depth1") String depth1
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
		return excelDownload(request, response, model);
	}
	
	@RequestMapping(value = "{depth1}/{depth2}/{depth3}/{depth4}/{depth5}/{depth6}/{depth7}/{depth8}/{depth9}" , method = RequestMethod.POST)
	public View depth8(@PathVariable("depth1") String depth1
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
		return excelDownload(request, response, model);
	}
}
