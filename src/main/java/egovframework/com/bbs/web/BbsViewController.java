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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.HandlerMapping;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.bbs.BbsLstCntlr;
import nexchal.com.mvc.cntlr.bbs.BbsViewCntlr;
import nexchal.com.var.UrlConstant;


/**
 * 게시판 서비스 컨트롤러
 * @author tonig
 *
 */
@Controller
public class BbsViewController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(BbsViewController.class);
	
	
	/**
	 * bbs/{bbsId}/{nttId}
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@GetMapping(UrlConstant.BBS_VIEW)
	public Object view(@PathVariable("bbsId") String bbsId, @PathVariable("nttId") String nttId
			, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		System.out.println("getRequestURI : " + request.getRequestURI());	
		CntlrCom cntlr = new BbsViewCntlr(request, response, dao, UrlConstant.BBS_VIEW);
		Object jspView = cntlr.action(model);		
		return jspView;
	}	
}
