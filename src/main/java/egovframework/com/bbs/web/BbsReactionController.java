package egovframework.com.bbs.web;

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
public class BbsReactionController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(BbsReactionController.class);
	
	
	/**
	 * bbs/{bbsId}/{nttId}
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@PostMapping(UrlConstant.BBS_REACTION)
	public void doAction(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		//데이터 반영
		ModifyDataWithMapper nc1 = new ModifyDataWithMapper(request, response, dao, UrlConstant.BBS_REACTION);
		nc1.action(model);
		
		DtlJsonServletWriter writer = new DtlJsonServletWriter();
		
		Map<String, String> paramMap = PathVarValueExtractor.getPathVarMap(request);
		
		Map<String,Object> reactionResult =  dao.selectOne("selectReactionCnt", paramMap);
		logger.info("reactionResult:" + reactionResult);
		AjaxResult result = new AjaxResult(true, reactionResult);
		
		writer.write( result, response);
	}	
}
