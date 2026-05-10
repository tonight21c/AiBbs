package egovframework.com.adm.dmp.cert.web;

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
import org.springframework.web.servlet.View;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.cud.InsertSingleData;
import nexchal.com.mvc.cntlr.cud.UpdateSingleData;
import nexchal.com.mvc.cntlr.excel.down.ExcelDownloadCntlr;
import nexchal.com.mvc.cntlr.excel.upload.ExcelUploadCntlr;
import nexchal.com.mvc.cntlr.excel.upload.ExcelUploadColumnInfoCntlr;
import nexchal.com.mvc.cntlr.excel.upload.ExcelUploadMasterInfoCntlr;
import nexchal.com.mvc.cntlr.frm.InsertFrmInput;
import nexchal.com.mvc.cntlr.frm.SearchFrm;
import nexchal.com.mvc.cntlr.frm.UpdateFrm;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.mvc.cntlr.toast.GridColumnInfoToModel;
import nexchal.com.mvc.cntlr.toast.ToastGridModifyCntlrCom;
import nexchal.com.mvc.cntlr.toast.ajax.SendDummyJson;
import nexchal.com.mvc.cntlr.toast.ajax.ToastGridPagingList;
import nexchal.com.mvc.cntlr.toast.cud.ToastDeleteData;
import nexchal.com.var.ToastUIVars;

//@Controller
public class AdminCertManageController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(AdminCertManageController.class);
	
	/**
	 * 프로그램목록 리스트조회한다.
	 * 
	 * @param searchVO ComDefaultVO
	 * @return 출력페이지정보 "sym/prm/EgovProgramListManage"
	 * @exception Exception
	 */
	@RequestMapping(value = "/adm/dmp/cert/manage.do")
	public String manage(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		CntlrCom nc1 = new SearchFrm(request, response, dao);
		CntlrCom nc2 = new InsertFrmInput(request, response, dao);
		nc2.action(model);

		CntlrCom nc3 = new GridColumnInfoToModel(request, response, dao);
		nc3.action(model);		

		return nc1.action(model).toString();
	}
	
	/**
	 * 프로그램목록 리스트조회한다.
	 * 
	 * @param searchVO ComDefaultVO
	 * @return 출력페이지정보 "sym/prm/EgovProgramListManage"
	 * @exception Exception
	 */
	@RequestMapping(value = "/adm/dmp/cert/excelUploadFrm.do")
	public String excelUploadFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
//		CntlrCom nc4 = new ExcelUploadColumnInfoCntlr(request, response, dao);
//		nc4.action(model);
		
		CntlrCom nc5 = new ExcelUploadMasterInfoCntlr(request, response, dao);
		
		nc5.action(model);
//		nc4.action(model);
		
		SimpleCntlr process = new SimpleCntlr(request, response, dao);
		return process.action(model);
	}

	/**
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping(value = "/adm/dmp/cert/ajaxLst.do")
	public void ajaxProgramLst(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("paramMap : " + paramMap);
		CntlrCom nc = new ToastGridPagingList(request, response, dao);
		nc.action(model);
	}

	/**
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping(value = "/adm/dmp/cert/ajaxUpdateFrm.do")
	public Object ajaxUpdateFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("paramMap : " + paramMap);
		CntlrCom nc = new UpdateFrm(request, response, dao);
		return nc.action(model);
	}

	/**
	 * 프로그램목록을 삭제 한다.
	 * 
	 * @param progrmManageVO ProgrmManageVO
	 * @return 출력페이지정보 "forward:/adm/dmp/cert/EgovProgramListManageSelect.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/adm/dmp/cert/ajaxExcelInsert.do")
	public void ajaxExcelInsert(@RequestParam Map<String, Object> paramMap, HttpServletRequest request,
			HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("paramMap:" + paramMap);

		CntlrCom nc = new ToastGridModifyCntlrCom(request, response, dao);
		nc.action(model);

		CntlrCom dummy = new SendDummyJson(request, response, dao, ToastUIVars.CRUD_U);

		dummy.action(model);

	}
	
	/**
	 * 프로그램목록을 삭제 한다.
	 * 
	 * @param progrmManageVO ProgrmManageVO
	 * @return 출력페이지정보 "forward:/adm/dmp/cert/EgovProgramListManageSelect.do"
	 * @exception Exception
	 */
	@RequestMapping(value = "/adm/dmp/cert/ajaxInsert.do")
	public void ajaxInsertPrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		CntlrCom cntlr = new InsertSingleData(request, response, dao);
		cntlr.action(model);
	}

	@RequestMapping(value = "/adm/dmp/cert/ajaxUpdate.do")
	public void ajaxUpdatePrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("paramMap : " + paramMap);
		CntlrCom nc = new UpdateSingleData(request, response, dao);
		nc.action(model);
	}

	/**
	 * Toast Grid 로 부터 넘어온 데이터를 삭제한다.
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping(value = "/adm/dmp/cert/ajaxDelete.do")
	public void ajaxDeletePrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("paramMap : " + paramMap);

		CntlrCom nc = new ToastDeleteData(request, response, dao);
		nc.action(model);
	}

	@RequestMapping(value = "/adm/dmp/cert/excelDownload.do")
	public View excelDownload(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		ExcelDownloadCntlr nc = new ExcelDownloadCntlr(request, response, dao);
		return nc.action(model);
	}
	
	@RequestMapping(value = "/adm/dmp/cert/excelUpload.do")
	public void excelUpload(@RequestParam Map<String, Object> paramMap, MultipartHttpServletRequest request,
			HttpServletResponse response, ModelMap model) throws Exception
	{
		ExcelUploadCntlr nc = new ExcelUploadCntlr(request,response, dao);
		nc.action(model);
	}
	
}
