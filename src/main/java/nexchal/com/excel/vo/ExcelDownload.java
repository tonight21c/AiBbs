package nexchal.com.excel.vo;

import java.io.Serializable;

import nexchal.com.data.vo.ProgrmVO;

public class ExcelDownload extends ProgrmVO implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3485712194782715467L;

	private String tbMetaUrlExcelDownloadMSq;	
	private String fileName;
	private String addTimestampYn;
	

	public String getFileName()
	{
		return fileName;
	}

	public void setFileName(String fileName)
	{
		this.fileName = fileName;
	}

	public String getAddTimestampYn()
	{
		return addTimestampYn;
	}

	public void setAddTimestampYn(String addTimestampYn)
	{
		this.addTimestampYn = addTimestampYn;
	}

	public String getTbMetaUrlExcelDownloadMSq()
	{
		return tbMetaUrlExcelDownloadMSq;
	}

	public void setTbMetaUrlExcelDownloadMSq(String tbMetaUrlExcelDownloadMSq)
	{
		this.tbMetaUrlExcelDownloadMSq = tbMetaUrlExcelDownloadMSq;
	}


}
