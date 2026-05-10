package egovframework.com.bbs.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.bbs.BbsLstCntlr;

import nexchal.com.var.UrlConstant;


/**
 * 게시판 서비스 컨트롤러
 * @author tonig
 *
 */
@Controller
public class BbsListController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(BbsListController.class);
	
	
	/**
	 * 게시판 목록 화면
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@GetMapping(value = UrlConstant.BBS_LIST )
	public String list(@PathVariable("bbsId") String bbsId,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		System.out.println("getRequestURI : " + request.getRequestURI());
		logger.info("bbsId : " + bbsId);
		
		BbsLstCntlr cntlr = new BbsLstCntlr(request, response, dao, UrlConstant.BBS_LIST);
		
		return cntlr.action(model);
	}	
}
