package nexchal.com.mvc.cntlr.excel.upload;

import java.util.List;
import java.util.Map;


import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;
import org.springframework.web.multipart.MultipartHttpServletRequest;


import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;

import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.data.DataListBuilder;
import nexchal.com.mvc.data.excel.ExcelUploadDataSender;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;
import nexchal.com.mvc.model.info.DataLstBuilderConnectedWithUrl;

import nexchal.com.var.MetaDataConf;

public class ExcelUploadCntlr extends CntlrUISet
{
	private static final Logger logger = LoggerFactory.getLogger(ExcelUploadCntlr.class);
	
	
	private final MultipartHttpServletRequest mRequest;
	
	
	
	/**
	 * 
	 * @param mRequest
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public ExcelUploadCntlr(final MultipartHttpServletRequest mRequest, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(mRequest, response, dao);
		this.mRequest = mRequest;
	}
	
	/**
	 * 
	 * @param mRequest
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public ExcelUploadCntlr(final MultipartHttpServletRequest mRequest, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(mRequest, response, dao, url);
		this.mRequest = mRequest;
	}

	@Override
	public Boolean action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
		QueryMetaDataConnectedWithUrl meta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_EXCEL_UPLOAD_M, 
				SqlComConst.URL, MetaDataConf.UPLOAD_FRM_ORD, MetaDataConf.VW_META_URL_EXCEL_UPLOAD_M);
		
		
		
		
		// url 과 관련 된 데이터를 가져와서 modelMap 에 밀어 넣는다.
		DataListBuilder masterLstBuilder = new DataLstBuilderConnectedWithUrl(this, meta);		
		List<Map<String, Object>> masterInfoLst =  masterLstBuilder.build(null);

		ExcelUploadDataSender sender = new ExcelUploadDataSender(this);
		sender.send(masterInfoLst);
		return true;
	}

	public MultipartHttpServletRequest getmRequest()
	{
		return mRequest;
	}


}
