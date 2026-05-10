package egovframework.com.bbs.web;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.ajax.vo.AjaxResult;
import nexchal.com.api.DtlJsonServletWriter;
import nexchal.com.api.SimpleTextMessgeWriter;
import nexchal.com.bbs.BbsInfo;
import nexchal.com.bbs.BbsInfoBuilder;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.bbs.BbsLstCntlr;
import nexchal.com.mvc.cntlr.bbs.BbsViewCntlr;
import nexchal.com.mvc.cntlr.cud.ApplyTableDataWithMapper;
import nexchal.com.mvc.cntlr.cud.DeleteData;
import nexchal.com.mvc.cntlr.cud.InsertSingleData;
import nexchal.com.mvc.cntlr.cud.InsertSingleDataAndFileUpload;
import nexchal.com.mvc.cntlr.cud.ModifyDataWithMapper;
import nexchal.com.mvc.cntlr.cud.UpdateSingleData;
import nexchal.com.mvc.cntlr.cud.UpdateSingleDataAndFileUpload;
import nexchal.com.mvc.cntlr.frm.InsertFrmInput;
import nexchal.com.mvc.cntlr.frm.UpdateFrm;
import nexchal.com.mvc.cntlr.model.SqlMapData;
import nexchal.com.mvc.cntlr.model.SqlMapPagingDataLst;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;
import nexchal.com.util.JavaScript;
import nexchal.com.var.MessageCollection;
import nexchal.com.var.MetaDataConf;

/**
 * 게시판 서비스 컨트롤러
 * @author tonig
 *
 */
//@Controller
//@RequestMapping(value="/bbs/")
public class MoeBizBbsController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(MoeBizBbsController.class);
	
	
	/**
	 * 게시판 목록 화면
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("list.do")
	public String list(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		BbsLstCntlr cntlr = new BbsLstCntlr(request, response, dao);
		
		
		/**
		 * 게시판의 master 모든 정보를 담아야 한다.
		 */
		BbsInfoBuilder builder = new BbsInfoBuilder(cntlr);		
		BbsInfo bbsInfo = builder.build();		
		model.addAttribute(MetaDataConf.BBS_INFO_KEY_NAME, bbsInfo);
		
		return cntlr.action(model);
	}
	
	/**
	 * 게시판 상세 화면
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("view.do")
	public Object view(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		// BbsView Cntlr 을 활용하여 게시판 ID를 보고 게시판의 정보를 밀어 넣는다.
		CntlrCom cntlr = new BbsViewCntlr(request, response, dao);
		Object jspView = cntlr.action(model);		
		return jspView;
	}
	
	/**
	 * 게시판 등록 폼
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "registFrm.do")
	public String registFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		CntlrCom nc1 = new InsertFrmInput(request, response, dao);
		
		/**
		 * 게시판의 master 모든 정보를 담아야 한다.
		 */
		BbsInfoBuilder builder = new BbsInfoBuilder(nc1);		
		BbsInfo bbsInfo = builder.build();		
		model.addAttribute(MetaDataConf.BBS_INFO_KEY_NAME, bbsInfo);
		
		return nc1.action(model).toString();
	}
	
	/**
	 * 게시판 삭제 처리 URL
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping(value = "delete.do")
	public void delete(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		DeleteData nc = new DeleteData(request, response, dao);
		int delCnt = nc.action(model);
		
		logger.debug("delCnt : " + delCnt);
		
		String bbsId = request.getParameter("bbsId"); // 게시판ID를 활용하여 
		
		// 삭제를 수행하는 결과에 따른 메세지 세팅
		String msg = egovMessageSource.getMessage(MessageCollection.SUCCESS_COMMON_DELETE);
		String failureMsg = egovMessageSource.getMessage(MessageCollection.FAIL_USER_PASSWORDUPDATE1);
		
		JavaScript script = null;
		
		// delCnt 가 자연수이면 삭제 처리가 된 것이다.
		if(delCnt > 0 ) script = JavaScript.messageAndUrl(msg, "/bbs/list.do?bbsId="+ bbsId);
		else script = JavaScript.alert(failureMsg);
		
		script.execute(request,response);
	}
	
	/**
	 * 게시판 수정 폼
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "updateFrm.do")
	public String updateFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		CntlrCom nc1 = new UpdateFrm(request, response, dao);
		
		/**
		 * 게시판의 master 모든 정보를 담아야 한다.
		 */
		BbsInfoBuilder builder = new BbsInfoBuilder(nc1);		
		BbsInfo bbsInfo = builder.build();		
		model.addAttribute(MetaDataConf.BBS_INFO_KEY_NAME, bbsInfo);
		
		return nc1.action(model).toString();
	}
	
	/**
	 * 게시물 등록 처리
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "regist.do")
	public void regist(@RequestParam Map<String, Object> paramMap, MultipartHttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{ 		
		CntlrCom cntlr = new InsertSingleDataAndFileUpload(request, response,dao); // 단일 데이터 입력		
		cntlr.action(model);
		
	}
	
	/**
	 * 게시물 수정 처리
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "update.do")
	public void update(@RequestParam Map<String, Object> paramMap, MultipartHttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		CntlrCom cntlr = new UpdateSingleDataAndFileUpload(request, response,dao); // 단일 데이터 입력		
		cntlr.action(model);
	}
	
	/**
	 * 게시물 댓글 등록
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "registReply.do")
	public void registReply(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{ 		
		InsertSingleData cntlr = new InsertSingleData(request, response,dao); // 단일 데이터 입력		
		int generatedKey = cntlr.action(model);		
		
		
		logger.debug("generatedKey:" + generatedKey);
		
		SimpleTextMessgeWriter writer = new SimpleTextMessgeWriter();
		
		// message-common.properties
		String successMsg = egovMessageSource.getMessage(MessageCollection.API_SIMPLE_SUCCES);
		
		writer.write(successMsg, response);
	}
	
	/**
	 * 게시물 댓글 수정
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = "updateReply.do")
	public void updateReply(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{ 		
		CntlrCom cntlr = new UpdateSingleData(request, response, dao);		
		cntlr.action(model);
		SimpleTextMessgeWriter writer = new SimpleTextMessgeWriter();
		
		// message-common.properties
		String successMsg = egovMessageSource.getMessage(MessageCollection.API_SIMPLE_SUCCES);
		
		writer.write(successMsg, response);
		
		
	}
	
	
	/**
	 * 게시판 삭제 처리 URL
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping(value = "deleteReply.do")
	public void deleteReply(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		CntlrCom nc = new DeleteData(request, response, dao);
		Integer result = (Integer)nc.action(model);
		
		logger.debug("result : " + result);
		
		SimpleTextMessgeWriter writer = new SimpleTextMessgeWriter();
		String resultMsg = null;
		if(result > 0) resultMsg = egovMessageSource.getMessage(MessageCollection.API_SIMPLE_SUCCES);
		else resultMsg = egovMessageSource.getMessage(MessageCollection.API_SIMPLE_FAILURE);
		
		writer.write(resultMsg, response);
	}
	
	/**
	 * 게시판 목록 화면
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping("commentList.do")
	public String commentlist(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
//		BbsLstCntlr cntlr = new BbsLstCntlr(request, response, dao);
//		return cntlr.action(model);
		
		CntlrCom cntlr = new SqlMapPagingDataLst(request, response, dao);
		cntlr.action(model);
		
		SimpleCntlrNotMenuRelated simple = new SimpleCntlrNotMenuRelated(request, response, dao);		
		return simple.action(model);
	}
	
	
	/**
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping(value = "sendReplyReaction.do")
	public void sendReplyReaction(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("paramMap:" + paramMap);

		//데이터 반영
		ModifyDataWithMapper nc1 = new ModifyDataWithMapper(request, response, dao);
		nc1.action(model);
		
		DtlJsonServletWriter writer = new DtlJsonServletWriter();
		
		Map<String,Object> reactionResult =  dao.selectOne("selectReplyReactionCnt", paramMap);
		logger.info("reactionResult:" + reactionResult);
		AjaxResult result = new AjaxResult(true, reactionResult);
		
		writer.write( result, response);
		
	}
	
	/**
	 * 게시판 좋아요/싫어요 처리
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping(value = "sendReaction.do")
	public void sendReaction(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("paramMap:" + paramMap);

		//데이터 반영
		ModifyDataWithMapper nc1 = new ModifyDataWithMapper(request, response, dao);
		nc1.action(model);
		
		DtlJsonServletWriter writer = new DtlJsonServletWriter();
		
		Map<String,Object> reactionResult =  dao.selectOne("selectReactionCnt", paramMap);
		logger.info("reactionResult:" + reactionResult);
		AjaxResult result = new AjaxResult(true, reactionResult);
		
		writer.write( result, response);
		
	}
}
