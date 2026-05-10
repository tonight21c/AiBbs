package nexchal.com.excel;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.ModelMap;
import nexchal.com.dao.NcAbstractDAO;

import nexchal.com.excel.vo.ExcelDownload;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.meta.vo.UrlVO;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.var.MetaDataConf;

public class ExcelDownloadFileBuilder
{
	
	private final CntlrCom controller;
	
	public ExcelDownloadFileBuilder(CntlrCom controller)
	{
		this.controller = controller;
	}
	
	public String build() throws Exception
	{	
		
		HttpServletRequest request = controller.getRequest();
		NcAbstractDAO dao = controller.getDao();
		
		// request 를 활용하여 엑셀 다운로드 정보 가져오기
		String url = UrlExtractor.getInstance().getUrl(request,false);
		
		UrlVO urlVO = new UrlVO();
		urlVO.setUrl(url);
		
		ExcelDownload fileNameInfo = dao.selectOne(MetaDataConf.SELECT_EXCEL_DOWNLOAD_FILE_NAME_ID, urlVO);		
		
		if(fileNameInfo==null) throw new Exception("No Excel File Info");
		
		String fileName =fileNameInfo.getFileName();
		String addTimeStampYn = fileNameInfo.getAddTimestampYn();
		
		if("Y".equals(addTimeStampYn)) 
		{
			fileName += "_" + System.currentTimeMillis();
		}
		
		if(!fileName.toLowerCase().contains(".xlsx")) fileName += ".xlsx";

		return fileName;
	}
}
