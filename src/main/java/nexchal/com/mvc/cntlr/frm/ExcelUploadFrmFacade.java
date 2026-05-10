package nexchal.com.mvc.cntlr.frm;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.ui.ModelMap;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.meta.vo.DataModifyFrm;
import nexchal.com.mvc.meta.vo.DataModifyInput;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;
import nexchal.com.mvc.model.info.DataLstBuilderConnectedWithUrl;
import nexchal.com.mvc.model.info.DataToModelPutter;
import nexchal.com.mvc.view.CtrlrVwGroupFac;
import nexchal.com.var.MetaDataConf;


/**
 * 
 * @author tonig
 *
 */
public class ExcelUploadFrmFacade extends CntlrUISet
{
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public ExcelUploadFrmFacade(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
		// TODO Auto-generated constructor stub
	}
	
	public ExcelUploadFrmFacade(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
	}

	/**
	 * 
	 */
	public Boolean action(ModelMap model) throws Exception
	{
	
		return true;
	}
	
	/**
	 * 
	 */
	@Override
	public Boolean action(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		
		//excelUpload.select 확인할 것
		List<DataModifyFrm> formLst = dao.selectList(MetaDataConf.SELECT_EXCEL_UPLOAD_FRM_LIST_ID, paramMap);		
		model.addAttribute(MetaDataConf.EXCEL_UPLOAD_FRM_LST_NAME, formLst);
		
		return true;
	}

	/**
	 * 
	 */
	@Override
	protected Boolean doConcrete(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		
		
		
		return true;
	}
}
