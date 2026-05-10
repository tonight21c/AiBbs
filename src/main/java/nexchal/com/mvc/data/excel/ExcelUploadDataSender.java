package nexchal.com.mvc.data.excel;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartRequest;

import nexchal.com.ajax.vo.AjaxResult;
import nexchal.com.api.DtlJsonServletWriter;
import nexchal.com.api.MapJsonServletWriter;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.excel.ExcelFileTransformer;
import nexchal.com.excel.vo.ExcelUploadDetail;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.excel.upload.ExcelUploadCntlr;
import nexchal.com.mvc.data.DataListBuilder;
import nexchal.com.mvc.data.DataProcess;
import nexchal.com.mvc.data.model.DataModelBuilder;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;
import nexchal.com.mvc.model.info.DataLstBuilderConnectedWithUrl;
import nexchal.com.var.MetaDataConf;

public class ExcelUploadDataSender extends DataProcess
{
	private static final Logger logger = LoggerFactory.getLogger(ExcelUploadDataSender.class);
	
	private ExcelUploadCntlr excelUploadCntlr;
	
	/**
	 * 
	 * @param controller
	 */
	public ExcelUploadDataSender(ExcelUploadCntlr controller)
	{
		super(controller);
		this.excelUploadCntlr = controller;
	}

	/**
	 * 엑셀업로드 마스터 정보를 활용하여 detail을 부르고 그 detail 을 활용하여
	 * 엑셀 업로드 처리한다.
	 * @param masterInfoLst
	 * @return
	 * @throws Exception
	 */
	public Boolean send(List<Map<String, Object>> masterInfoLst) throws Exception
	{
		MultipartRequest mRequest = excelUploadCntlr.getmRequest();
		HttpServletResponse response = controller.getResponse();
		NcAbstractDAO dao = controller.getDao();
	
		logger.info(mRequest.getFileMap()+"");		

		Map<String, Object> dataSet = new LinkedHashMap<String, Object>();		
		// jsonWriter 세팅
		MapJsonServletWriter jsonWriter = new MapJsonServletWriter();
		
		
		for (MultipartFile file : mRequest.getFiles("excelFile"))
		{

			InputStream is = null;
			XSSFWorkbook workbook = null;
			try
			{
				is = file.getInputStream();
				workbook = new XSSFWorkbook(is);
				ExcelFileTransformer transformer = new ExcelFileTransformer(workbook);
				
				
				
				for( Map<String, Object> masterInfo : masterInfoLst)
				{
					
					Object start_row = masterInfo.get(MetaDataConf.START_ROW);						
					Object sheet_idx = masterInfo.get(MetaDataConf.SHEET_IDX);
					
					Object header_row_start = masterInfo.get(MetaDataConf.HEADER_ROW_START);
					Object header_row_end = masterInfo.get(MetaDataConf.HEADER_ROW_END);
					
					Object excelUploadMasterSeqNo = masterInfo.get(MetaDataConf.TB_META_URL_EXCEL_UPLOAD_M_SQ);
					Object uploadFormName = masterInfo.get(MetaDataConf.UPLOAD_FRM_NAME);
					Object uploadType = masterInfo.get(MetaDataConf.UPLOAD_TYPE);
					
					int istart_row = Integer.parseInt(start_row.toString());
					int isheet_idx = Integer.parseInt(sheet_idx.toString());	
					int iheader_row_start = Integer.parseInt(header_row_start.toString());
					int iheader_row_end = Integer.parseInt(header_row_end.toString());
					
					List<ExcelUploadDetail> columnLst = dao.selectList(MetaDataConf.SELECT_EXCEL_UPLOAD_DETAIL_LIST_ID, masterInfo);
					
					List<Map<String, Object>> transform = null;
					if("A".equals(uploadType))
					{
						transform = transformer.transformToList(columnLst, isheet_idx);
					}
					else if(MetaDataConf.COLLECTION_TYPE_LIST.equals(uploadType)) 
					{
						transform = transformer.transformToList(columnLst, isheet_idx, istart_row, iheader_row_start, iheader_row_end);
					}
					
//					logger.info("transform : " + transform);

					dataSet.put(uploadFormName.toString(), transform);
				}
			} 
			catch (IOException ioe)
			{

			} 
			finally
			{
				if (is != null)
					is.close();
				if(workbook!= null) workbook.close();
			}
			
			// 업로드한 데이터를 모두 json 로 변환한다.
			logger.info("dataSet : " + dataSet);
			jsonWriter.write(dataSet, response);
		}
		

		
		return true;
	}

}
