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
public class BbsDeleteController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(BbsDeleteController.class);
		
	/**
	 * 
	 * @param bbsId
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@GetMapping(value = UrlConstant.BBS_DELETE)
	public void update(@PathVariable("bbsId") String bbsId, @PathVariable("nttId") String nttId, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		DeleteData nc = new DeleteData(request, response, dao, UrlConstant.BBS_DELETE);
		int delCnt = nc.action(model);
		
		logger.debug("delCnt : " + delCnt);		 
		
		// 삭제를 수행하는 결과에 따른 메세지 세팅
		String msg = egovMessageSource.getMessage(MessageCollection.SUCCESS_COMMON_DELETE);
		String failureMsg = egovMessageSource.getMessage(MessageCollection.FAIL_USER_PASSWORDUPDATE1);
		
		JavaScript script = null;
		
		// delCnt 가 자연수이면 삭제 처리가 된 것이다.
		if(delCnt > 0 ) script = JavaScript.messageAndUrl(msg, "/bbs/"+ bbsId);
		else script = JavaScript.alert(failureMsg);
		
		script.execute(request,response);
		
	}
}
