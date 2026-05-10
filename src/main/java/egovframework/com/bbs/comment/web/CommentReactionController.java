package egovframework.com.bbs.comment.web;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.ajax.vo.AjaxResult;
import nexchal.com.api.DtlJsonServletWriter;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.bbs.BbsViewCntlr;
import nexchal.com.mvc.cntlr.cud.ModifyDataWithMapper;
import nexchal.com.util.PathVarValueExtractor;
import nexchal.com.var.UrlConstant;


/**
 * 게시판 서비스 컨트롤러
 * @author tonig
 *
 */
@Controller
public class CommentReactionController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(CommentReactionController.class);
	
	
	/**
	 * bbs/{bbsId}/{nttId}
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@PostMapping(UrlConstant.BBS_COMMENT_REACTION)
	public void doAction(@PathVariable("bbsId") String bbsId, @PathVariable("nttId") String nttId
			, @RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		//데이터 반영

		ModifyDataWithMapper nc1 = new ModifyDataWithMapper(request, response, dao, UrlConstant.BBS_COMMENT_REACTION);
		nc1.action(model);
		
		DtlJsonServletWriter writer = new DtlJsonServletWriter();
		
		paramMap.put("bbsId", bbsId);
		paramMap.put("nttId", nttId);
		
		Map<String,Object> reactionResult =  dao.selectOne("selectReplyReactionCnt", paramMap);
		logger.info("reactionResult:" + reactionResult);
		AjaxResult result = new AjaxResult(true, reactionResult);
		
		writer.write( result, response);
	}	
}
