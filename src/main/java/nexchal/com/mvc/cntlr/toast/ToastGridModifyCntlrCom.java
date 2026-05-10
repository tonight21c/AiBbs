package nexchal.com.mvc.cntlr.toast;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.cntlr.cud.ModifyMultiDataWithMapper;
import nexchal.com.mvc.data.cud.InsDataProcess;
import nexchal.com.mvc.data.cud.ModifyingProcessWithMappper;
import nexchal.com.mvc.data.cud.UpdDataProcess;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;
import nexchal.com.mvc.model.info.DataLstBuilderConnectedWithUrl;
import nexchal.com.toast.grid.ModifyDataExtractor;
import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 *
 */
public class ToastGridModifyCntlrCom extends CntlrUISet
{	
	private static final Logger logger = LoggerFactory.getLogger(ToastGridModifyCntlrCom.class);
	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 * @throws Exception 
	 */
	public ToastGridModifyCntlrCom(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
	}	
	
	public ToastGridModifyCntlrCom(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
	}
	

	
	@Override
	public Boolean action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub		
		
		QueryMetaDataConnectedWithUrl meta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_TBL_CUD_D, 
				SqlComConst.URL, null, MetaDataConf.INS_FRM_INFO_NAME);	
		
		DataLstBuilderConnectedWithUrl builder = new DataLstBuilderConnectedWithUrl(this, meta);		
		List<String> columnLst = builder.build(MetaDataConf.INPUT_NAME);
		
		logger.info("columnLst : " + columnLst);
		
		ModifyDataExtractor extractor = new ModifyDataExtractor(request, columnLst);
		
		List<Map<String,Object>> insertDataLst = extractor.extractCreatedRows();		
		List<Map<String,Object>> updateDataLst = extractor.extractUpdatedRows();
		
		InsDataProcess insProcess = new InsDataProcess(this);//		
		insProcess.insertData(insertDataLst);
		
		
		UpdDataProcess updProcess = new UpdDataProcess(this);		
		updProcess.updateData(updateDataLst);
		
		ModifyingProcessWithMappper withMapper = new ModifyingProcessWithMappper(this);
		
		withMapper.updateData(insertDataLst);
		withMapper.updateData(updateDataLst);
//			
		
		return true;
	}
	
}
