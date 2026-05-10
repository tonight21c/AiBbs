package nexchal.com.mvc.cntlr.excel.upload;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;
import org.springframework.web.multipart.MultipartHttpServletRequest;


import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.data.excel.ExcelUploadDataSender;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.var.MetaDataConf;

public class ExcelUploadTreeCntlr extends ExcelUploadCntlr
{
	private static final Logger logger = LoggerFactory.getLogger(ExcelUploadTreeCntlr.class);
	
	/**
	 * 
	 * @param mRequest
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public ExcelUploadTreeCntlr(final MultipartHttpServletRequest mRequest, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(mRequest, response, dao);
	}

	@Override
	public Boolean action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
		
		HttpServletRequest request = this.getRequest();
		
		String url = UrlExtractor.getInstance().getUrl(request, false);
		
		Map<String,Object> paramMap = new LinkedHashMap<String,Object>();
		paramMap.put(MetaDataConf.URL_KEY, url);				

		List<Map<String, Object>> masterInfoLst = dao.selectList(MetaDataConf.SELECT_EXCEL_UPLOAD_FRM_TREE_LIST_ID, paramMap);			

		ExcelUploadDataSender sender = new ExcelUploadDataSender(this);
		sender.send(masterInfoLst);
		return true;
	}


}
