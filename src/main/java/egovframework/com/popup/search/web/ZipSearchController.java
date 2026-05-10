package egovframework.com.popup.search.web;

import java.util.Map;

import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.cud.InsertSingleData;
import nexchal.com.mvc.cntlr.cud.UpdateSingleData;
import nexchal.com.mvc.cntlr.excel.down.ExcelDownloadCntlr;
import nexchal.com.mvc.cntlr.frm.InsertFrmInput;
import nexchal.com.mvc.cntlr.frm.SearchFrm;
import nexchal.com.mvc.cntlr.frm.UpdateFrm;
import nexchal.com.mvc.cntlr.toast.GridColumnInfoToModel;
import nexchal.com.mvc.cntlr.toast.ajax.ToastGridPagingList;
import nexchal.com.mvc.cntlr.toast.cud.ToastDeleteData;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Controller;

import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.View;

import egovframework.com.cmm.BizinfoContext;

/**
 *
 * 우편번호에 관한 요청을 받아 서비스 클래스로 요청을 전달하고 서비스클래스에서 처리한 결과를 웹 화면으로 전달을 위한 Controller를
 * 정의한다
 * 
 * @author 공통서비스 개발팀 이중호
 * @since 2009.04.01
 * @version 1.0
 * @see
 *
 *      <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    --------    ---------------------------
 *   2009.04.01  이중호          최초 생성
 *   2011.08.31  JJY            경량환경 템플릿 커스터마이징버전 생성
 *
 *      </pre>
 */
@Controller
@RequestMapping("/popup/zip/")
public class ZipSearchController extends BizinfoContext 
{

	private static final Logger logger = LoggerFactory.getLogger(ZipSearchController.class);

	
	
	@RequestMapping(value = "popup.do")
	public String popup(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		CntlrCom nc1 = new SearchFrm(request, response, dao);
		CntlrCom nc3 = new GridColumnInfoToModel(request, response, dao);
		nc3.action(model);
		
		model.addAttribute("readDataUrl", "/popup/zip/ajaxZipPoupLst.do" );		

		return nc1.action(model).toString();
	}
	
	@RequestMapping(value = "ajaxZipPoupLst.do")
	public void ajaxZipPoupLst(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("paramMap : " + paramMap);
		CntlrCom nc = new ToastGridPagingList(request, response, dao);
		nc.action(model);
	}
}