package nexchal.com.mvc.cntlr.excel.down;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;


import org.springframework.web.servlet.View;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.excel.ExcelDownloadFileBuilder;
import nexchal.com.excel.ExcelDownloadView;
import nexchal.com.excel.vo.ExcelDownload;
import nexchal.com.mvc.model.info.DataLstBuilderConnectedWithUrl;
import nexchal.com.mvc.model.info.DataToModelPutter;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.DataListBuilder;
import nexchal.com.mvc.data.cud.UpdDataProcess;
import nexchal.com.mvc.data.model.DataModelBuilder;

import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;
import nexchal.com.mvc.meta.vo.UrlVO;
import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.var.MetaDataConf;

public class ExcelDownloadCntlr extends CntlrCom
{
	private static final Logger logger = LoggerFactory.getLogger(ExcelDownloadCntlr.class);

	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 * @throws Exception
	 */
	public ExcelDownloadCntlr(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
	}	
	/**
	 * 
	 * @param model
	 * @param paramMap
	 * @param class1
	 * @param request
	 * @throws Exception
	 */
	public View action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
		Map<String, Object> paramMap = new RequestParamMapbuilder(getRequest()).build();
		return doConcrete(model, paramMap);
	}

	@Override
	public View action(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		return doConcrete(model, paramMap);
	}

	@Override
	protected View doConcrete(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub	
		
		DataModelBuilder facade = new DataModelBuilder(this);		

		ModelMap newModel = facade.build(paramMap);
		model.mergeAttributes(newModel);

		/**
		 * 
		 */
		QueryMetaDataConnectedWithUrl meta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_EXCEL_DOWNLOAD_D, 
				SqlComConst.URL, MetaDataConf.COLUMN_ORD, ExcelDownloadView.EXCEL_META_DATA);

		// url 과 관련 된 데이터를 가져와서 modelMap 에 밀어 넣는다.
		DataListBuilder frmLstBuilder = new DataLstBuilderConnectedWithUrl(this, meta);		
		DataToModelPutter facade2 = new DataToModelPutter(frmLstBuilder);
		facade2.put(model);
		
		ExcelDownloadFileBuilder fileNameBuilder = new ExcelDownloadFileBuilder(this);
		
		String fileName = fileNameBuilder.build();		

		return new ExcelDownloadView(fileName);
	}

}
