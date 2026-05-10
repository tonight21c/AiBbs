package nexchal.com.mvc.cntlr.frm;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.data.model.MapperDataModelBuilder;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;
import nexchal.com.mvc.model.info.DataLstBuilderConnectedWithUrl;
import nexchal.com.mvc.model.info.DataToModelPutter;

import nexchal.com.mvc.view.CtrlrVwGroupFac;

import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 *
 */
public class UpdateFrm extends CntlrUISet
{	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public UpdateFrm(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public UpdateFrm(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
		// TODO Auto-generated constructor stub
	}



	/**
	 * 
	 * @param model
	 * @param paramMap
	 * @param class1
	 * @param request
	 * @return
	 * @throws Exception
	 */
	public String action(ModelMap model) throws Exception
	{
		Map<String, Object> paramMap = new RequestParamMapbuilder(getRequest()).build();

		MapperDataModelBuilder facade1 = new MapperDataModelBuilder(this);
		ModelMap newModelMap = facade1.build(paramMap);	
		
		model.mergeAttributes(newModelMap);		

		/*
		 * update input tag 정보 가져오기 
		 */	
		
		QueryMetaDataConnectedWithUrl meta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_DATA_MODIFY_INPUT_M, 
				SqlComConst.URL, MetaDataConf.INPUT_ORD, MetaDataConf.UPD_FRM_INFO_NAME);
		
		DataLstBuilderConnectedWithUrl builder = new DataLstBuilderConnectedWithUrl(this,meta);		
		DataToModelPutter facade2 = new DataToModelPutter(builder);		
		facade2.put(model);
		
		return new CtrlrVwGroupFac(this, false).buildLayout(model);
	}
	

}
