package egovframework.com.toast.grid;

import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.View;

import egovframework.com.cmm.BizinfoContext;
import egovframework.com.toast.grid.dao.ToastGridColumnService;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.cntlr.cud.InsertSingleData;
import nexchal.com.mvc.cntlr.cud.UpdateSingleData;
import nexchal.com.mvc.cntlr.excel.down.ExcelDownloadCntlr;
import nexchal.com.mvc.cntlr.frm.InsertFrmInput;
import nexchal.com.mvc.cntlr.frm.SearchFrm;
import nexchal.com.mvc.cntlr.frm.UpdateFrm;
import nexchal.com.mvc.cntlr.model.SqlMapData;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;
import nexchal.com.mvc.cntlr.toast.GridColumnInfoToModel;
import nexchal.com.mvc.cntlr.toast.ToastGridModifyCntlrCom;
import nexchal.com.mvc.cntlr.toast.ajax.SendDummyJson;
import nexchal.com.mvc.cntlr.toast.ajax.ToastGridPagingList;
import nexchal.com.mvc.cntlr.toast.cud.ToastDeleteData;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.var.ToastUIVars;
import nexchal.com.var.UrlConstant;

/**
 * 
 * @author tonig
 *
 */
@Controller
public class ToastGridColumnController extends BizinfoContext
{

	private static final Logger logger = LoggerFactory.getLogger(ToastGridColumnController.class);	
	
	@Resource(name = "toastGridColumnService")
	private ToastGridColumnService toastGridColumnService;

	/**
	 * 토스트 그리드의 정보 순번을 활용하여 토스트 그리드 컬럼을 가져온다.
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */	
	@RequestMapping(value = UrlConstant.TOAST_GRID_COLUMN_LST)
	public String columnLst(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info(UrlConstant.TOAST_GRID_COLUMN_LST);
		ModelMap newModelMap = toastGridColumnService.columnLst(paramMap, request, response, model);		
		model.mergeAttributes(newModelMap);

		SimpleCntlrNotMenuRelated simple = new SimpleCntlrNotMenuRelated(request, response, dao, UrlConstant.TOAST_GRID_COLUMN_LST);

		return simple.action(model);
	}
}
