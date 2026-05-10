package egovframework.com.form.web;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.frm.DataModifyFrmFacade;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;
import nexchal.com.var.UrlConstant;

/**
 * 
 * @author tonig
 *
 */
@Controller
public class PlaceFormSimplyController extends BizinfoContext
{
	
	private static final Logger logger = LoggerFactory.getLogger(PlaceFormSimplyController.class);
	
	
	/**
	 * /form/place/simply 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.FORM_PLACE_SIMPLY)
	public String buildFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		logger.info(UrlConstant.FORM_PLACE_SIMPLY + " start");		
		return placeFrm(paramMap, request, response, model, UrlConstant.FORM_PLACE_SIMPLY);
	}
	
	/**
	 * /form/place url 메서드
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.FORM_PLACE)
	public String place(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		logger.info(UrlConstant.FORM_PLACE + " start");		
		return placeFrm(paramMap, request, response, model, UrlConstant.FORM_PLACE);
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
	public String placeFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model, String url) throws Exception
	{
//		String extractor = UrlExtractor.getInstance().getFowardedUrl(request, false);
		try
		{
			DataModifyFrmFacade facade = new DataModifyFrmFacade(request, response, dao);		
			facade.action(model, paramMap);
			
			SimpleCntlrNotMenuRelated simple = new SimpleCntlrNotMenuRelated(request, response, dao, url);
			
			return simple.action(model);
		} catch (Exception e)
		{
			e.printStackTrace();
			throw e;
		}
	}

	
	
}
