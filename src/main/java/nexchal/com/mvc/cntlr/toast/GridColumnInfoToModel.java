package nexchal.com.mvc.cntlr.toast;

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
import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 *
 *<a href="http://localhost/adm/sym/meta/toast/grid/column/manage.do">토스트그리드 컬럼 관리</a>	
 */
public class GridColumnInfoToModel extends CntlrUISet
{

	public GridColumnInfoToModel(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
		// TODO Auto-generated constructor stub
	}
	
	public GridColumnInfoToModel(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
	}

	
	@Override
	public Boolean action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
		addGridColumnInfoToModel(model);
		return true;
	}
	
	/**
	 * url과 toast grid 컬럼 테이블을 활용하여 modelmap 그리드 컬럼 정보를 밀어 넣는다.
	 * @param model
	 * @throws Exception
	 */
	private void addGridColumnInfoToModel(ModelMap model) throws Exception
	{		
		
		QueryMetaDataConnectedWithUrl meta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_TOAST_GRID_COLUMN_M, 
				SqlComConst.URL, MetaDataConf.COLUMN_ORD, MetaDataConf.TOAST_GRID_COLUMN_INFO_LST_NAME);
		
		DataLstBuilderConnectedWithUrl builder = new DataLstBuilderConnectedWithUrl(this,meta);
		
		DataToModelPutter facade = new DataToModelPutter(builder);		
				
		facade.put(model);		
	}	

}
