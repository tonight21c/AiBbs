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
import org.springframework.web.multipart.MultipartHttpServletRequest;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.bbs.BbsInfo;
import nexchal.com.bbs.BbsInfoBuilder;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.bbs.BbsInsertFrm;
import nexchal.com.mvc.cntlr.cud.InsertSingleDataAndFileUpload;
import nexchal.com.mvc.cntlr.frm.InsertFrmInput;
import nexchal.com.var.MetaDataConf;
import nexchal.com.var.UrlConstant;


/**
 * 게시판 서비스 컨트롤러
 * @author tonig
 *
 */
@Controller
public class BbsRegistController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(BbsRegistController.class);
	
	
	/**
	 * 
	 * @param bbsId
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@GetMapping(value = UrlConstant.BBS_REGIST_FRM)
	public String registFrm(@PathVariable("bbsId") String bbsId, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		CntlrCom nc1 = new BbsInsertFrm(request, response, dao, UrlConstant.BBS_REGIST_FRM);
		
		return nc1.action(model).toString();
	}
	
	
	@PostMapping(value = UrlConstant.BBS_REGIST)
	public void regist(@PathVariable("bbsId") String bbsId, MultipartHttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		System.out.println("getRequestURI : " + request.getRequestURI());		
		InsertSingleDataAndFileUpload cntlr = new InsertSingleDataAndFileUpload(request, response,dao, UrlConstant.BBS_REGIST); // 단일 데이터 입력		
		cntlr.action(model);
	}
}
