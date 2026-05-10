package nexchal.com.mvc.cntlr.excel.upload;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.mvc.model.info.DataLstBuilderConnectedWithUrl;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;

import nexchal.com.var.MetaDataConf;

public class ExcelUploadMasterInfoCntlr extends CntlrUISet
{
	private static final Logger logger = LoggerFactory.getLogger(ExcelUploadMasterInfoCntlr.class);

	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 * @throws Exception
	 */
	public ExcelUploadMasterInfoCntlr(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
	}
	
	public ExcelUploadMasterInfoCntlr(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
	}

	/**
	 * excel upload 하는 화면관련 설정 값들을 modelMap 밀어 넣는다.
	 */
	@Override
	public Boolean action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
		QueryMetaDataConnectedWithUrl meta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_EXCEL_UPLOAD_FRM, 
				SqlComConst.URL, MetaDataConf.UPLOAD_FRM_ORD, MetaDataConf.VW_META_URL_EXCEL_UPLOAD_FRM);
		

		DataLstBuilderConnectedWithUrl builder1 = new DataLstBuilderConnectedWithUrl(this,meta);
		List<Map<String, Object>> excelUploadMasterLst = builder1.build(null);

		model.addAttribute(MetaDataConf.EXCEL_UPLOAD_MASTER_INFO_LST_NAME, excelUploadMasterLst);

		// 엑셀 업로드 마스터 정보가 없을 경우 예외를 발생한다.
		if (excelUploadMasterLst == null || excelUploadMasterLst.size() == 0)
			throw new Exception("No ExcelUpload Master Info");

		Map<String, Object> columnInfoMap = new LinkedHashMap<String, Object>();
		// 순환 반복하여 model 에 밀어 넣는다.
		for (Map<String, Object> excelUploadMaster : excelUploadMasterLst)
		{
			logger.info(MetaDataConf.UPLOAD_FRM_NAME);

			// master 정보를 가져온다.
			Object uploadFormName = excelUploadMaster.get(MetaDataConf.UPLOAD_FRM_NAME);
			Object excelUploadMasterSeqNo = excelUploadMaster.get(MetaDataConf.TB_META_URL_EXCEL_UPLOAD_M_SQ);

			logger.info(MetaDataConf.UPLOAD_FRM_NAME + " : " + uploadFormName);

			// 마스터 seq no 를 가져와서 model 에 밀어 넣는다.
			if (uploadFormName != null && excelUploadMasterSeqNo != null)
			{
				QueryMetaDataConnectedWithUrl innerMeta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_EXCEL_UPLOAD_FRM_COLUMN, 
						SqlComConst.URL, MetaDataConf.COLUMN_ORD, uploadFormName.toString() + "_columnsInfo");
				
				DataLstBuilderConnectedWithUrl innerBuilder = new DataLstBuilderConnectedWithUrl(this,innerMeta);				

//				FrmDataLstBuilder builder2 = new FrmDataLstBuilder(facade2);
				// 컬럼 목록을 모두 밀어 넣는다.
				List<Map<String, Object>> excelUploadColumnLst = innerBuilder.build(null);

				columnInfoMap.put(uploadFormName.toString() + "_columnsInfo", excelUploadColumnLst);
				// facade2.addDataListToModelMap(model, getRequest(),
				// excelUploadMasterSeqNo.toString());
			}

		}
		// 엑셀 업로드 컬럼 맵을 모델에 투입한다.
		model.addAttribute(MetaDataConf.EXCEL_UPLOAD_FRM_INFO_MAP_NAME, columnInfoMap);
		logger.info("modelMap : " + model);
		return true;
	}

}
