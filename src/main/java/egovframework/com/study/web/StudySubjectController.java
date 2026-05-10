package egovframework.com.study.web;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.bbs.BbsLstCntlr;
import nexchal.com.mvc.cntlr.model.SqlMapData;
import nexchal.com.mvc.cntlr.model.SqlMapPagingDataLst;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;
import nexchal.com.var.UrlConstant;

@Controller
public class StudySubjectController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(StudySubjectController.class);
	
	
	/**
	 * 주제 목록
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.STUDY_LIST , method = RequestMethod.GET)
	public Object list(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		logger.info("URL : " + request.getRequestURI());
		CntlrCom cntlr = new SqlMapPagingDataLst(request, response, dao, UrlConstant.STUDY_LIST);		
		cntlr.action(model);
		
		SimpleCntlr simple = new SimpleCntlr(request, response, dao, UrlConstant.STUDY_LIST);		
		return simple.action(model);
		

	}
	
	/**
	 * 주제에 해당되는 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.STUDY_DETAIL , method = RequestMethod.GET)
	public String detail(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{	
		logger.info("URL : " + request.getRequestURI());
		CntlrCom cntlr = new SqlMapData(request, response, dao, UrlConstant.STUDY_DETAIL);		
		cntlr.action(model);
		SimpleCntlr facade = new SimpleCntlr(request, response, dao, UrlConstant.STUDY_DETAIL);
		
		return facade.action(model);
	}
	
	
	
}
