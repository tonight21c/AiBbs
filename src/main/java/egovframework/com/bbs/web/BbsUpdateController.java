package egovframework.com.bbs.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.bbs.BbsWriteFrmCntlr;
import nexchal.com.mvc.cntlr.cud.UpdateSingleDataAndFileUpload;
import nexchal.com.var.UrlConstant;


/**
 * 게시판 서비스 컨트롤러
 * @author tonig
 *
 */
@Controller
public class BbsUpdateController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(BbsUpdateController.class);
	
	@GetMapping(value = UrlConstant.BBS_UPDATE_FRM)
	public Object updateFrm(@PathVariable("bbsId") String bbsId, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		System.out.println("getRequestURI : " + request.getRequestURI());			
		logger.info("bbsId : " + bbsId);		
		BbsWriteFrmCntlr cntlr = new BbsWriteFrmCntlr(request, response, dao, UrlConstant.BBS_UPDATE_FRM);
		
		return cntlr.action(model);
	}
	
	
	/**
	 * 
	 * @param bbsId
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@PostMapping(value = UrlConstant.BBS_UPDATE)
	public void update(@PathVariable("bbsId") String bbsId, MultipartHttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		System.out.println("getRequestURI : " + request.getRequestURI());		
		logger.info("bbsId : " + bbsId);
		CntlrCom cntlr = new UpdateSingleDataAndFileUpload(request, response, dao, UrlConstant.BBS_UPDATE); // 단일 데이터 입력		
		cntlr.action(model);
		
	}
}
