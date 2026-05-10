package nexchal.com.mvc.cntlr.excel.upload;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.mvc.model.info.DataLstBuilderConnectedWithUrl;
import nexchal.com.mvc.model.info.DataToModelPutter;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.data.DataListBuilder;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;

import nexchal.com.var.MetaDataConf;

public class ExcelUploadColumnInfoCntlr extends CntlrUISet
{
	private static final Logger logger = LoggerFactory.getLogger(ExcelUploadColumnInfoCntlr.class);

	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 * @throws Exception
	 */
	public ExcelUploadColumnInfoCntlr(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
	}
	
	public ExcelUploadColumnInfoCntlr(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
	}

	/**
	 * 엑셀업로드 정보를 modelmap 밀어 넣는다.
	 * 
	 * @param model
	 * @param paramMap
	 * @param class1
	 * @param request
	 * @return
	 * @throws Exception
	 */
	private void addExcelUploadColumnInfoToModel(ModelMap model) throws Exception
	{
		QueryMetaDataConnectedWithUrl meta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_EXCEL_UPLOAD_FRM_COLUMN, 
				SqlComConst.URL, MetaDataConf.COLUMN_ORD, MetaDataConf.EXCEL_UPLOAD_FRM_INFO_NAME);
		
		// url 과 관련 된 데이터를 가져와서 modelMap 에 밀어 넣는다.
		DataListBuilder frmLstBuilder = new DataLstBuilderConnectedWithUrl(this, meta);		
		DataToModelPutter process = new DataToModelPutter(frmLstBuilder);
		process.put(model);
	}

	@Override
	public Boolean action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
		logger.info(this.getClass() + "::action run");
		addExcelUploadColumnInfoToModel(model);
		logger.info(this.getClass() + "::action terminate");
		return true;
	}

}
