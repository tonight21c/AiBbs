package nexchal.com.excel.vo;

import java.io.Serializable;

import nexchal.com.data.vo.ProgrmVO;

public class ExcelUpload extends ProgrmVO implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4753961692649774859L;

	private String tbMetaUrlExcelUploadMSq;
	private String uploadFrmTitle;
	private String uploadFrmName;
	private String sheetIdx;
	private String uploadFrmOrd;
	private String uploadType;
	private String startRow;
	private String getDataUrl;
	private String createDataUrl;
	private String successCallback;
	private String interfacingObj;
	private int headerRowStart;
	private int headerRowEnd;
	private String uploadFormDownYn;

	public String getTbMetaUrlExcelUploadMSq()
	{
		return tbMetaUrlExcelUploadMSq;
	}

	public void setTbMetaUrlExcelUploadMSq(String tbMetaUrlExcelUploadMSq)
	{
		this.tbMetaUrlExcelUploadMSq = tbMetaUrlExcelUploadMSq;
	}

	public String getUploadFrmTitle()
	{
		return uploadFrmTitle;
	}

	public void setUploadFrmTitle(String uploadFrmTitle)
	{
		this.uploadFrmTitle = uploadFrmTitle;
	}

	public String getUploadFrmName()
	{
		return uploadFrmName;
	}

	public void setUploadFrmName(String uploadFrmName)
	{
		this.uploadFrmName = uploadFrmName;
	}

	public String getSheetIdx()
	{
		return sheetIdx;
	}

	public void setSheetIdx(String sheetIdx)
	{
		this.sheetIdx = sheetIdx;
	}

	public String getUploadFrmOrd()
	{
		return uploadFrmOrd;
	}

	public void setUploadFrmOrd(String uploadFrmOrd)
	{
		this.uploadFrmOrd = uploadFrmOrd;
	}

	public String getUploadType()
	{
		return uploadType;
	}

	public void setUploadType(String uploadType)
	{
		this.uploadType = uploadType;
	}

	public String getStartRow()
	{
		return startRow;
	}

	public void setStartRow(String startRow)
	{
		this.startRow = startRow;
	}

	public String getGetDataUrl()
	{
		return getDataUrl;
	}

	public void setGetDataUrl(String getDataUrl)
	{
		this.getDataUrl = getDataUrl;
	}

	public String getCreateDataUrl()
	{
		return createDataUrl;
	}

	public void setCreateDataUrl(String createDataUrl)
	{
		this.createDataUrl = createDataUrl;
	}

	public String getSuccessCallback()
	{
		return successCallback;
	}

	public void setSuccessCallback(String successCallback)
	{
		this.successCallback = successCallback;
	}

	public String getInterfacingObj()
	{
		return interfacingObj;
	}

	public void setInterfacingObj(String interfacingObj)
	{
		this.interfacingObj = interfacingObj;
	}

	public int getHeaderRowEnd()
	{
		return headerRowEnd;
	}

	public void setHeaderRowEnd(int headerRowEnd)
	{
		this.headerRowEnd = headerRowEnd;
	}

	public int getHeaderRowStart()
	{
		return headerRowStart;
	}

	public void setHeaderRowStart(int headerRowStart)
	{
		this.headerRowStart = headerRowStart;
	}

	public String getUploadFormDownYn()
	{
		return uploadFormDownYn;
	}

	public void setUploadFormDownYn(String uploadFormDownYn)
	{
		this.uploadFormDownYn = uploadFormDownYn;
	}

}
