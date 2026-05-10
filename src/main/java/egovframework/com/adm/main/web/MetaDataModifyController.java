package egovframework.com.adm.main.web;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.dao.command.abs.NextvalGenerator;

@Controller
@RequestMapping(value="/adm/meta/crt/")
public class MetaDataModifyController extends BizinfoContext
{
	//modifyGridSection.do
	@RequestMapping(value = "modify/grid/section")
	public void modifyGridSection(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		System.out.println("paramMap: " + paramMap);

		
		
		try
		{
			// 토스트 그리드 컬럼 순번 생성
			String tb_meta_url_toast_grid_info_m_sq = dao.selectOne("toastGridInfo.selectSequence", paramMap);
			
			if(tb_meta_url_toast_grid_info_m_sq == null || "".equals(tb_meta_url_toast_grid_info_m_sq) || "NULL".equals(tb_meta_url_toast_grid_info_m_sq))
			{
				NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_toast_grid_info_m");
				tb_meta_url_toast_grid_info_m_sq = generator.execute();				
			}			
			paramMap.put("tb_meta_url_toast_grid_info_m_sq", tb_meta_url_toast_grid_info_m_sq);
			
			
			
			
			String tb_meta_url_search_frm_m_sq = dao.selectOne("searchFrm.selectSequence", paramMap);
			
			if(tb_meta_url_search_frm_m_sq == null || "".equals(tb_meta_url_search_frm_m_sq) || "NULL".equals(tb_meta_url_search_frm_m_sq))
			{
				NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_search_frm_m");
				tb_meta_url_search_frm_m_sq = generator.execute();				
			}
			paramMap.put("tb_meta_url_search_frm_m_sq", tb_meta_url_search_frm_m_sq);
			
			
			
			
			System.out.println("paramMap: " + paramMap);

			
			
			dao.update("admGirdSectionDao.modifyAjaxLstProgrm", paramMap);
			dao.update("admGirdSectionDao.modifyAjaxUpdateProgrm", paramMap);
			dao.update("admGirdSectionDao.modifyAjaxDeleteProgrm", paramMap);
			
			dao.update("admGirdSectionDao.modifyTblCreateInfo", paramMap);
			dao.update("admGirdSectionDao.modifyTblUpdateInfo", paramMap);
			dao.update("admGirdSectionDao.modifyTblDeleteInfo", paramMap);
			
			dao.update("admGirdSectionDao.modifyUriSearchFrmInfo", paramMap);
			dao.update("admGirdSectionDao.modifyUriSearchInputInfo", paramMap);
			
			dao.update("admGirdSectionDao.modifyToastGridInfo", paramMap);
			dao.update("admGirdSectionDao.modifyToastGridColumnInfo", paramMap);
			
			dao.update("admGirdSectionDao.modifyAjaxSimpleLstMapper", paramMap);
			
			dao.update("admGirdSectionDao.addRowNumberColumn", paramMap);
			
			dao.update("admGirdSectionDao.modifyToastGridColumnInfoKeyField", paramMap);
			dao.update("admGirdSectionDao.modifyTblCUDKeyField", paramMap);
			
			cacheEvictor.evictAllCaches();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	
	//modifyManagePage.do
	@RequestMapping(value = "modify/manage/page")	
	public void modifySimpleManageMetaInfo(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		System.out.println("paramMap: " + paramMap);

		/*
		 * dao.update("metaSimpleDao.modifyManageProgrm", paramMap);
		 * dao.update("metaSimpleDao.modifyAjaxLstProgrm", paramMap);
		 * dao.update("metaSimpleDao.modifyAjaxUpdateProgrm", paramMap);
		 * dao.update("metaSimpleDao.modifyAjaxDeleteProgrm", paramMap);
		 * dao.update("metaSimpleDao.modifyAjaxInsertProgrm", paramMap);
		 * dao.update("metaSimpleDao.modifyExcelDownloadProgrm", paramMap);
		 * dao.update("metaSimpleDao.modifyTblCreateInfo", paramMap);
		 * dao.update("metaSimpleDao.modifyTblUpdateInfo", paramMap);
		 * dao.update("metaSimpleDao.modifyTblDeleteInfo", paramMap);
		 * dao.update("metaSimpleDao.modifyUriSearchFrmInfo", paramMap);
		 * dao.update("metaSimpleDao.modifyToastGridColumnInfo", paramMap);
		 * dao.update("metaSimpleDao.modifyDataModifyInput", paramMap);
		 * dao.update("metaSimpleDao.modifyUriExcelDownload", paramMap);
		 * dao.update("metaSimpleDao.modifyUriExcelDownloadColumn", paramMap);
		 * dao.update("metaSimpleDao.modifyAjaxPagingLstMapper", paramMap);
		 * dao.update("metaSimpleDao.modifyExcelDownloadMapper", paramMap);
		 * dao.update("metaSimpleDao.modifyMenuInfo", paramMap);
		 * dao.update("metaSimpleDao.modifyMenuAuth", paramMap);
		 * dao.update("metaSimpleDao.modifyManageView", paramMap);
		 * dao.update("metaSimpleDao.updateProgrmFileNmToBtn", paramMap);
		 * dao.update("metaSimpleDao.addRowNumberColumn", paramMap);
		 * 
		 * 
		 * // 팝업 dao.update("metaPopupDao.modifyPopupProgrm", paramMap);
		 * dao.update("metaPopupDao.modifyUriSearchFrmInfo", paramMap);
		 * dao.update("metaPopupDao.modifyToastGridColumnInfo", paramMap);
		 * 
		 * dao.update("metaPopupDao.modifyPopupView", paramMap);
		 * dao.update("metaPopupDao.addRowNumberColumn", paramMap);
		 * dao.update("metaPopupDao.addSelectBtn", paramMap);
		 */
		
		try
		{
			// 토스트 그리드 컬럼 순번 생성
			String tb_meta_url_toast_grid_info_m_sq = dao.selectOne("toastGridInfo.selectSequence", paramMap);
			
			if(tb_meta_url_toast_grid_info_m_sq == null || "".equals(tb_meta_url_toast_grid_info_m_sq) || "NULL".equals(tb_meta_url_toast_grid_info_m_sq))
			{
				NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_toast_grid_info_m");
				tb_meta_url_toast_grid_info_m_sq = generator.execute();				
			}			
			paramMap.put("tb_meta_url_toast_grid_info_m_sq", tb_meta_url_toast_grid_info_m_sq);
			
			
			
			
			String tb_meta_url_search_frm_m_sq = dao.selectOne("searchFrm.selectSequence", paramMap);
			
			if(tb_meta_url_search_frm_m_sq == null || "".equals(tb_meta_url_search_frm_m_sq) || "NULL".equals(tb_meta_url_search_frm_m_sq))
			{
				NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_search_frm_m");
				tb_meta_url_search_frm_m_sq = generator.execute();				
			}
			paramMap.put("tb_meta_url_search_frm_m_sq", tb_meta_url_search_frm_m_sq);
			
			
			paramMap.put("cud_gb", "C");
			String tb_meta_url_tbl_cud_m_sq_c = dao.selectOne("tblCud.selectSequence", paramMap);
			
			if(tb_meta_url_tbl_cud_m_sq_c == null || "".equals(tb_meta_url_tbl_cud_m_sq_c) || "NULL".equals(tb_meta_url_tbl_cud_m_sq_c))
			{
				NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_tbl_cud_m");
				tb_meta_url_tbl_cud_m_sq_c = generator.execute();				
			}
			paramMap.put("tb_meta_url_tbl_cud_m_sq_c", tb_meta_url_tbl_cud_m_sq_c);
			
			paramMap.put("cud_gb", "U");
			String tb_meta_url_tbl_cud_m_sq_u = dao.selectOne("tblCud.selectSequence", paramMap);
			
			if(tb_meta_url_tbl_cud_m_sq_u == null || "".equals(tb_meta_url_tbl_cud_m_sq_u) || "NULL".equals(tb_meta_url_tbl_cud_m_sq_u))
			{
				NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_tbl_cud_m");
				tb_meta_url_tbl_cud_m_sq_u = generator.execute();				
			}
			paramMap.put("tb_meta_url_tbl_cud_m_sq_u", tb_meta_url_tbl_cud_m_sq_u);
			
			paramMap.put("cud_gb", "D");
			String tb_meta_url_tbl_cud_m_sq_d = dao.selectOne("tblCud.selectSequence", paramMap);
			
			if(tb_meta_url_tbl_cud_m_sq_d == null || "".equals(tb_meta_url_tbl_cud_m_sq_d) || "NULL".equals(tb_meta_url_tbl_cud_m_sq_d))
			{
				NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_tbl_cud_m");
				tb_meta_url_tbl_cud_m_sq_d = generator.execute();				
			}
			paramMap.put("tb_meta_url_tbl_cud_m_sq_d", tb_meta_url_tbl_cud_m_sq_d);
			
			/**
			 * path	
			/adm/sym/menu/grp/
			
			table_name	
			comtnmenuinfo
			
			upperMenuNo	
			8000000
			
			menuNo	
			8130000
			
			progrmFileNmPre	
			Adm
			
			manageSubject	
			MenuGroup
			
			manageSubjectKor	
			메뉴별그룹
			
			daoNameSpace	
			menuSelectDAO
			
			jspViewPath	
			/WEB-INF/jsp/nexchal/adm/sym/type/manage.double.toast.grid.jsp
			 * 
			popupJspViewPath	
			/WEB-INF/jsp/nexchal/popup/popup.inter.grid.jsp
			 * 
			main_event_hndr_class	
			SubjectGridEventHandler
			
			popup_event_hndr_class	
			DialogItemEventHandler

			 */
			
			// 토스트 그리드 컬럼 순번 생성
			String tb_meta_url_data_modify_frm_m_sq = dao.selectOne("dataModifyFrm.selectSequence", paramMap);
			
			if(tb_meta_url_data_modify_frm_m_sq == null || "".equals(tb_meta_url_data_modify_frm_m_sq) || "NULL".equals(tb_meta_url_data_modify_frm_m_sq))
			{
				NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_data_modify_frm_m");
				tb_meta_url_data_modify_frm_m_sq = generator.execute();				
			}			
			paramMap.put("tb_meta_url_data_modify_frm_m_sq", tb_meta_url_data_modify_frm_m_sq);
			
			
			
			
			tb_meta_url_data_modify_frm_m_sq = dao.selectOne("dataModifyFrm.selectSequence2", paramMap);
			
			if(tb_meta_url_data_modify_frm_m_sq == null || "".equals(tb_meta_url_data_modify_frm_m_sq) || "NULL".equals(tb_meta_url_data_modify_frm_m_sq))
			{
				NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_data_modify_frm_m");
				tb_meta_url_data_modify_frm_m_sq = generator.execute();				
			}
			paramMap.put("tb_meta_url_data_update_frm_m_sq", tb_meta_url_data_modify_frm_m_sq);
			
			
			System.out.println("paramMap: " + paramMap);

			dao.update("admSimpleDao.modifyManageProgrm", paramMap);
			dao.update("admSimpleDao.modifyAjaxLstProgrm", paramMap);
			dao.update("admSimpleDao.modifyAjaxUpdateProgrm", paramMap);
			dao.update("admSimpleDao.modifyAjaxUpdateFrmProgrm", paramMap);
			dao.update("admSimpleDao.modifyAjaxDeleteProgrm", paramMap);
			dao.update("admSimpleDao.modifyAjaxInsertProgrm", paramMap);
			dao.update("admSimpleDao.modifyExcelDownloadProgrm", paramMap);

			dao.update("admSimpleDao.modifyTblCreateInfo", paramMap);
			dao.update("admSimpleDao.modifyTblCreateColumnInfo", paramMap);
			
			dao.update("admSimpleDao.modifyTblUpdateInfo", paramMap);
			dao.update("admSimpleDao.modifyTblUpdateColumnInfo", paramMap);
			
			dao.update("admSimpleDao.modifyTblDeleteInfo", paramMap);
			dao.update("admSimpleDao.modifyTblDeleteColumnInfo", paramMap);

			dao.update("admSimpleDao.modifyUriSearchFrmInfo", paramMap);		
			dao.update("admSimpleDao.modifyUriSearchInputInfo", paramMap);
			
			dao.update("admSimpleDao.modifyToastGridInfo", paramMap);
			dao.update("admSimpleDao.modifyToastGridColumnInfo", paramMap);
			
			

			
			dao.update("admSimpleDao.modifyDataModifyFrm", paramMap);
			dao.update("admSimpleDao.modifyDataModifyInput", paramMap);
			
			dao.update("admSimpleDao.modifyAjaxUpdateFrm", paramMap);
			dao.update("admSimpleDao.modifyAjaxUpdateInput", paramMap);

			dao.update("admSimpleDao.modifyUriExcelDownload", paramMap);
			dao.update("admSimpleDao.modifyUriExcelDownloadColumn", paramMap);

			dao.update("admSimpleDao.modifyAjaxPagingLstMapper", paramMap);			
			dao.update("admSimpleDao.modifyAjaxSimpleLstMapper", paramMap);			
			dao.update("admSimpleDao.modifyExcelDownloadMapper", paramMap);

			dao.update("admSimpleDao.modifyMenuInfo", paramMap);
			dao.update("admSimpleDao.modifyMenuAuth", paramMap);

			dao.update("admSimpleDao.modifyManageView", paramMap);
			dao.update("admSimpleDao.modifyUpdateFrm", paramMap);

			dao.update("admSimpleDao.updateProgrmFileNmToBtn", paramMap);
			dao.update("admSimpleDao.updateProgrmFileNmToSearch", paramMap);
			dao.update("admSimpleDao.addRowNumberColumn", paramMap);
			
//			dao.update("admSimpleDao.modifyDataModifyInputKeyField", paramMap);
			dao.update("admSimpleDao.modifyToastGridColumnInfoKeyField", paramMap);
			dao.update("admSimpleDao.modifyTblCUDKeyField", paramMap);
			dao.update("admSimpleDao.modifyDtlSqlMap", paramMap);
			
			modifySimplePopupMetaInfo(paramMap, request, response, model);
			
			cacheEvictor.evictAllCaches();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

	//modifyPopupPage.do
	@RequestMapping(value = "modify/popup/page")
	public void modifySimplePopupMetaInfo(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		System.out.println("paramMap: " + paramMap);
		
		
		String tb_meta_url_toast_grid_info_m_sq = dao.selectOne("toastGridInfo.selectPopupGridSequence", paramMap);
		
		if(tb_meta_url_toast_grid_info_m_sq == null || "".equals(tb_meta_url_toast_grid_info_m_sq) || "NULL".equals(tb_meta_url_toast_grid_info_m_sq))
		{
			NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_toast_grid_info_m");
			tb_meta_url_toast_grid_info_m_sq = generator.execute();			
		}		
		paramMap.put("tb_meta_url_toast_grid_info_m_sq", tb_meta_url_toast_grid_info_m_sq);
		
		
		String tb_meta_url_search_frm_m_sq = dao.selectOne("searchFrm.selectPopupGridSequence", paramMap);
		
		if(tb_meta_url_search_frm_m_sq == null || "".equals(tb_meta_url_search_frm_m_sq) || "NULL".equals(tb_meta_url_search_frm_m_sq))
		{
			NextvalGenerator generator = dao.createNextValGeneratorr("sq_meta_url_search_frm_m");
			tb_meta_url_search_frm_m_sq = generator.execute();				
		}
		paramMap.put("tb_meta_url_search_frm_m_sq", tb_meta_url_search_frm_m_sq);
		

		dao.update("metaPopupDao.modifyPopupProgrm", paramMap);
		
		dao.update("metaPopupDao.modifyUriSearchFrmInfo", paramMap);
		dao.update("metaPopupDao.modifyUriSearchInputInfo", paramMap);
		
		
		dao.update("metaPopupDao.modifyToastGridInfo", paramMap);
		dao.update("metaPopupDao.modifyToastGridColumnInfo", paramMap);

		dao.update("metaPopupDao.modifyPopupView", paramMap);
		dao.update("metaPopupDao.addRowNumberColumn", paramMap);
		dao.update("metaPopupDao.addSelectBtn", paramMap);
		cacheEvictor.evictAllCaches();
	}
	
	//modifyModifyProcess.do
	@RequestMapping(value = "modify/modify/process")
	public void modifyModifyProcess(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		System.out.println("paramMap: " + paramMap);
		
		
		dao.update("gnrSimpleDao.modifyPageRegistProgrm", paramMap);

		dao.update("gnrSimpleDao.modifyTblCreateInfo", paramMap);
		dao.update("gnrSimpleDao.modifyTblCUDKeyField", paramMap);
		
		cacheEvictor.evictAllCaches();
	}
}
