package egovframework.com.bbs.comment.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.bbs.BbsLstCntlr;
import nexchal.com.mvc.cntlr.model.SqlMapPagingDataLst;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;
import nexchal.com.var.UrlConstant;


/**
 * 게시판 서비스 컨트롤러
 * @author tonig
 *
 */
@Controller
public class CommentListController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(CommentListController.class);
	
	
	/**
	 * 게시판 목록 화면
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@PostMapping(value = UrlConstant.BBS_COMMENT_LIST )
	public String list(@PathVariable("bbsId") String bbsId,HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		System.out.println("getRequestURI : " + request.getRequestURI());
		logger.info("bbsId : " + bbsId);
		CntlrCom cntlr = new SqlMapPagingDataLst(request, response, dao, UrlConstant.BBS_COMMENT_LIST);
		cntlr.action(model);
		
		SimpleCntlrNotMenuRelated simple = new SimpleCntlrNotMenuRelated(request, response, dao, UrlConstant.BBS_COMMENT_LIST);		
		return simple.action(model);
	}	
}
