package egovframework.com.toast.grid;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;
import nexchal.com.mvc.cntlr.toast.GridInfoToModel;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.var.UrlConstant;


/**
 * 
 * @author tonig
 *
 */
@Controller
@CacheConfig(cacheNames = "ToastGridInfo")
public class ToastGridInfoController extends BizinfoContext
{

	private static final Logger logger = LoggerFactory.getLogger(ToastGridInfoController.class);	

	/**
	 * 토스트 그리드의 정보 순번을 활용하여 토스트 그리드 컬럼을 가져온다.
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@Cacheable(key = "{#paramMap.tbMetaUrlToastGridInfoMSq}")
	@RequestMapping(value = UrlConstant.TOAST_GRID_INFO_LST)
	public String columnLst(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.error(UrlConstant.TOAST_GRID_INFO_LST);
		String mainUrl = UrlExtractor.getInstance().getFowardedUrl(request, false);
		
		logger.info("requestUrl : " + mainUrl);// 요청URL
		logger.info("paramMap : " + paramMap);// 요청URL
		
		
		CntlrCom nc3 = new GridInfoToModel(request, response, dao, mainUrl);
		nc3.action(model);

		SimpleCntlrNotMenuRelated simple = new SimpleCntlrNotMenuRelated(request, response, dao, UrlConstant.TOAST_GRID_INFO_LST);

		return simple.action(model);
	}
}
