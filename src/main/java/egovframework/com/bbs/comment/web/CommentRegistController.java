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
import nexchal.com.mvc.cntlr.cud.InsertSingleData;
import nexchal.com.var.MessageCollection;
import nexchal.com.var.UrlConstant;


/**
 * 게시판 서비스 컨트롤러
 * @author tonig
 *
 */
@Controller
public class CommentRegistController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(CommentRegistController.class);
	
	/**
	 * 
	 * @param bbsId
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@PostMapping(value = UrlConstant.BBS_COMMENT_REGIST)
	public void regist(@PathVariable("bbsId") String bbsId, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		System.out.println("getRequestURI : " + request.getRequestURI());		
		InsertSingleData cntlr = new InsertSingleData(request, response,dao, UrlConstant.BBS_COMMENT_REGIST); // 단일 데이터 입력		
		int generatedKey = cntlr.action(model);		
		
		
		logger.debug("generatedKey:" + generatedKey);
		
		SimpleTextMessgeWriter writer = new SimpleTextMessgeWriter();
		
		// message-common.properties
		String successMsg = egovMessageSource.getMessage(MessageCollection.API_SIMPLE_SUCCES);
		
		writer.write(successMsg, response);
	}
}
