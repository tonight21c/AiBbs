package egovframework.com.btn.web;

import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.btn.service.PlaceBtnSimplyService;
import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.model.SqlMapData;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;
import nexchal.com.var.UrlConstant;

/**
 * 
 * @author tonig
 *
 */
@Controller
public class PlaceBtnSimplyController extends BizinfoContext
{

	@Resource(name = "placeBtnSimplyService")
	private PlaceBtnSimplyService placeBtnSimplyService;
	private static final Logger logger = LoggerFactory.getLogger(PlaceBtnSimplyController.class);
	
	
	/**
	 * /btn/place/simply 주소 메서드
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.BTN_PLACE_SIMPLY)
	public String placeSimply(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.debug("place Simply called");
		return placeBtn(paramMap, request, response, model, UrlConstant.BTN_PLACE_SIMPLY);
	}
	
	
	/**
	 * /btn/place/div 주소 메서드
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.BTN_PLACE_DIV)
	public String placeBtnInDiv(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.debug("place in Div called");
		return placeBtn(paramMap, request, response, model, UrlConstant.BTN_PLACE_DIV);
	}
	
	
	/**
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @param url
	 * @return
	 * @throws Exception
	 */
	public String placeBtn(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model, String url) throws Exception
	{
//		String extractor = UrlExtractor.getInstance().getFowardedUrl(request, false);
		try
		{
			ModelMap newModelMap = placeBtnSimplyService.selectBtnLst(paramMap, request, response);
			model.mergeAttributes(newModelMap);

			SimpleCntlrNotMenuRelated simple = new SimpleCntlrNotMenuRelated(request, response, dao, url);

			return simple.action(model);
		} catch (Exception e)
		{
			e.printStackTrace();
			throw e;
		}
	}

}
