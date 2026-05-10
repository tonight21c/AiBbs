package nexchal.com.mvc.cntlr.btn;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;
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
public class BtnCntlr extends CntlrUISet
{	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public BtnCntlr(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param model
	 */
	public Boolean action(ModelMap model) throws Exception
	{		
		
		QueryMetaDataConnectedWithUrl meta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_BTN_M, 
				SqlComConst.URL, MetaDataConf.ORDR, MetaDataConf.BTN_MASTER_NAME);
		
		DataLstBuilderConnectedWithUrl builder = new DataLstBuilderConnectedWithUrl(this,meta);		
		DataToModelPutter facade = new DataToModelPutter(builder);		
		facade.put(model);

		return true;
	}
	

}
