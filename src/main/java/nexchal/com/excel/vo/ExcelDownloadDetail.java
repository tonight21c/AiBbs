package nexchal.com.excel.vo;

import java.io.Serializable;

import nexchal.com.data.vo.ProgrmVO;

public class ExcelDownloadDetail extends ExcelDownload implements Serializable
{
	private static final long serialVersionUID = 6192843190998272804L;

	private String tbMetaUrlExcelDownloadDSq;
	private String varName;
	private String excelColumnHeader;
	private String columnOrd;

	private String columnWidth;
	private String dataFormat;

	public String getTbMetaUrlExcelDownloadDSq()
	{
		return tbMetaUrlExcelDownloadDSq;
	}

	public void setTbMetaUrlExcelDownloadDSq(String tbMetaUrlExcelDownloadDSq)
	{
		this.tbMetaUrlExcelDownloadDSq = tbMetaUrlExcelDownloadDSq;
	}

	public String getVarName()
	{
		return varName;
	}

	public void setVarName(String varName)
	{
		this.varName = varName;
	}

	public String getExcelColumnHeader()
	{
		return excelColumnHeader;
	}

	public void setExcelColumnHeader(String excelColumnHeader)
	{
		this.excelColumnHeader = excelColumnHeader;
	}

	public String getColumnOrd()
	{
		return columnOrd;
	}

	public void setColumnOrd(String columnOrd)
	{
		this.columnOrd = columnOrd;
	}

	public String getColumnWidth()
	{
		return columnWidth;
	}

	public void setColumnWidth(String columnWidth)
	{
		this.columnWidth = columnWidth;
	}

	public String getDataFormat()
	{
		return dataFormat;
	}

	public void setDataFormat(String dataFormat)
	{
		this.dataFormat = dataFormat;
	}
}
