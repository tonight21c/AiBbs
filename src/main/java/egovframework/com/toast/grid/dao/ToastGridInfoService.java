package egovframework.com.toast.grid.dao;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.View;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.cud.InsertSingleData;
import nexchal.com.mvc.cntlr.cud.UpdateSingleData;
import nexchal.com.mvc.cntlr.excel.down.ExcelDownloadCntlr;
import nexchal.com.mvc.cntlr.frm.InsertFrmInput;
import nexchal.com.mvc.cntlr.frm.SearchFrm;
import nexchal.com.mvc.cntlr.frm.UpdateFrm;
import nexchal.com.mvc.cntlr.model.SqlMapData;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.mvc.cntlr.toast.GridColumnInfoToModel;
import nexchal.com.mvc.cntlr.toast.ToastGridModifyCntlrCom;
import nexchal.com.mvc.cntlr.toast.ajax.SendDummyJson;
import nexchal.com.mvc.cntlr.toast.ajax.ToastGridPagingList;
import nexchal.com.mvc.cntlr.toast.cud.ToastDeleteData;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.var.MetaDataConf;
import nexchal.com.var.ToastUIVars;

/**
 * 
 * @author tonig
 *
 */
@Service("toastGridInfoService")
public class ToastGridInfoService extends BizinfoContext
{

	private static final Logger logger = LoggerFactory.getLogger(ToastGridInfoService.class);
	

	/**
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@Cacheable(value="ToastGridInfo", key = "{#paramMap}")	
	public List<Map<String,Object>> gridInfoLst(@RequestParam Map<String, Object> paramMap) throws Exception
	{
		logger.info("ToastGridInfoService.gridInfoLst Called");		
		List<Map<String,Object>> gridInfoLst = dao.selectList(MetaDataConf.SELECT_TOAST_GRID_INFO_LIST_ID, paramMap);
		return gridInfoLst;
	}
}
