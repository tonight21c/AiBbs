package nexchal.com.mvc.cntlr.frm;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;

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
public class SearchFrm extends CntlrUISet
{	
	private boolean menuRelated = true;
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public SearchFrm(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
		// TODO Auto-generated constructor stub
	}
	
	public SearchFrm(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, boolean menuRelated) throws Exception
	{
		super(request, response, dao);
		// TODO Auto-generated constructor stub
		this.menuRelated = menuRelated;
	}
	
	public SearchFrm(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, boolean menuRelated, String url) throws Exception
	{
		super(request, response, dao, url);
		this.menuRelated = menuRelated;
	}

	/**
	 * @param model
	 */
	public String action(ModelMap model) throws Exception
	{		
		
		QueryMetaDataConnectedWithUrl meta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_SEARCH_INPUT_M, 
				SqlComConst.URL, MetaDataConf.INPUT_ORD, MetaDataConf.SEARCH_FRM_INFO_NAME);
		
		DataLstBuilderConnectedWithUrl builder = new DataLstBuilderConnectedWithUrl(this,meta);		
		DataToModelPutter facade = new DataToModelPutter(builder);		
		facade.put(model);

		return new CtrlrVwGroupFac(this, false, menuRelated).buildLayout(model);
	}


}
