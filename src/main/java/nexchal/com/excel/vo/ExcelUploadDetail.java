package nexchal.com.excel.vo;

import java.io.Serializable;

import nexchal.com.data.vo.ProgrmVO;

public class ExcelUploadDetail extends ExcelUpload implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2684872776658926861L;

	private String tbMetaUrlExcelUploadDSq;
	private String varName;
	private String excelColumnHeader;
	private String columnOrd;

	private String ellipse;
	private String classname;
	private String cellAddress;

	public String getTbMetaUrlExcelUploadDSq()
	{
		return tbMetaUrlExcelUploadDSq;
	}

	public void setTbMetaUrlExcelUploadDSq(String tbMetaUrlExcelUploadDSq)
	{
		this.tbMetaUrlExcelUploadDSq = tbMetaUrlExcelUploadDSq;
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

	public String getEllipse()
	{
		return ellipse;
	}

	public void setEllipse(String ellipse)
	{
		this.ellipse = ellipse;
	}

	public String getClassname()
	{
		return classname;
	}

	public void setClassname(String classname)
	{
		this.classname = classname;
	}

	public String getCellAddress()
	{
		return cellAddress;
	}

	public void setCellAddress(String cellAddress)
	{
		this.cellAddress = cellAddress;
	}
}
