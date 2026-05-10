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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.api.SimpleTextMessgeWriter;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.bbs.BbsWriteFrmCntlr;
import nexchal.com.mvc.cntlr.cud.DeleteData;
import nexchal.com.mvc.cntlr.cud.UpdateSingleDataAndFileUpload;
import nexchal.com.util.JavaScript;
import nexchal.com.util.PathVarValueExtractor;
import nexchal.com.var.MessageCollection;
import nexchal.com.var.UrlConstant;


/**
 * 게시판 서비스 컨트롤러
 * @author tonig
 *
 */
@Controller
public class CommentDeleteController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(CommentDeleteController.class);
		
	/**
	 * 
	 * @param bbsId
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@PostMapping(value = UrlConstant.BBS_COMMENT_DELETE)
	public void update(@PathVariable("bbsId") String bbsId, @PathVariable("nttId") String nttId, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		CntlrCom nc = new DeleteData(request, response, dao, UrlConstant.BBS_COMMENT_DELETE);
		Integer result = (Integer)nc.action(model);
		
		logger.debug("result : " + result);
		
		SimpleTextMessgeWriter writer = new SimpleTextMessgeWriter();
		String resultMsg = null;
		if(result > 0) resultMsg = egovMessageSource.getMessage(MessageCollection.API_SIMPLE_SUCCES);
		else resultMsg = egovMessageSource.getMessage(MessageCollection.API_SIMPLE_FAILURE);
		
		writer.write(resultMsg, response);
		
	}
}
