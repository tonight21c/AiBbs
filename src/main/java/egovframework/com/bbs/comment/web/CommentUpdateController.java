package egovframework.com.bbs.comment.web;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.api.SimpleTextMessgeWriter;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.cud.UpdateSingleData;
import nexchal.com.var.MessageCollection;
import nexchal.com.var.UrlConstant;


/**
 * 게시판 서비스 컨트롤러
 * @author tonig
 *
 */
@Controller
public class CommentUpdateController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(CommentUpdateController.class);
		
	/**
	 * 
	 * @param bbsId
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@PostMapping(value = UrlConstant.BBS_COMMENT_UPDATE)
	public void update(@PathVariable("bbsId") String bbsId, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		logger.info("getRequestURI : " + request.getRequestURI());		
		logger.info("bbsId : " + bbsId);
		
		
		CntlrCom cntlr = new UpdateSingleData(request, response, dao, UrlConstant.BBS_COMMENT_UPDATE);		
		cntlr.action(model);
		SimpleTextMessgeWriter writer = new SimpleTextMessgeWriter();
		
		// message-common.properties
		String successMsg = egovMessageSource.getMessage(MessageCollection.API_SIMPLE_SUCCES);
		
		writer.write(successMsg, response);
		
	}
}
