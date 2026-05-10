package nexchal.com.mvc.meta.vo;

import java.io.Serializable;
import java.util.List;

import nexchal.com.data.vo.ProgrmVO;

public class DataModifyFrm extends ProgrmVO implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -4780979824587284700L;
	private String submitEventHndlr;
	private String tbMetaUrlDataModifyFrmMSq;
	private String modifyFrmName;
	private String method;
	private String frmOrd;
	private String cssClass;
	private String action;
	private String viewJspPath;
	private String modelAttribute;
	private List<DataModifyInput> modifyInputLst;
	private String uploadFrmName;
	private String tbMetaUrlExcelUploadMSq;
	private String tbMetaUrlBtnMSq;

	public String getSubmitEventHndlr()
	{
		return submitEventHndlr;
	}

	public void setSubmitEventHndlr(String submitEventHndlr)
	{
		this.submitEventHndlr = submitEventHndlr;
	}

	public String getTbMetaUrlDataModifyFrmMSq()
	{
		return tbMetaUrlDataModifyFrmMSq;
	}

	public void setTbMetaUrlDataModifyFrmMSq(String tbMetaUrlDataModifyFrmMSq)
	{
		this.tbMetaUrlDataModifyFrmMSq = tbMetaUrlDataModifyFrmMSq;
	}


	public String getMethod()
	{
		return method;
	}

	public void setMethod(String method)
	{
		this.method = method;
	}

	public String getFrmOrd()
	{
		return frmOrd;
	}

	public void setFrmOrd(String frmOrd)
	{
		this.frmOrd = frmOrd;
	}

	public String getCssClass()
	{
		return cssClass;
	}

	public void setCssClass(String cssClass)
	{
		this.cssClass = cssClass;
	}

	public String getAction()
	{
		return action;
	}

	public void setAction(String action)
	{
		this.action = action;
	}

	public String getModifyFrmName()
	{
		return modifyFrmName;
	}

	public void setModifyFrmName(String modifyFrmName)
	{
		this.modifyFrmName = modifyFrmName;
	}

	public String getViewJspPath()
	{
		return viewJspPath;
	}

	public void setViewJspPath(String viewJspPath)
	{
		this.viewJspPath = viewJspPath;
	}

	public String getModelAttribute()
	{
		return modelAttribute;
	}

	public void setModelAttribute(String modelAttribute)
	{
		this.modelAttribute = modelAttribute;
	}

	public List<DataModifyInput> getModifyInputLst()
	{
		return modifyInputLst;
	}

	public void setModifyInputLst(List<DataModifyInput> modifyInputLst)
	{
		this.modifyInputLst = modifyInputLst;
	}

	public String getUploadFrmName()
	{
		return uploadFrmName;
	}

	public void setUploadFrmName(String uploadFrmName)
	{
		this.uploadFrmName = uploadFrmName;
	}

	public String getTbMetaUrlExcelUploadMSq()
	{
		return tbMetaUrlExcelUploadMSq;
	}

	public void setTbMetaUrlExcelUploadMSq(String tbMetaUrlExcelUploadMSq)
	{
		this.tbMetaUrlExcelUploadMSq = tbMetaUrlExcelUploadMSq;
	}

	public String getTbMetaUrlBtnMSq()
	{
		return tbMetaUrlBtnMSq;
	}

	public void setTbMetaUrlBtnMSq(String tbMetaUrlBtnMSq)
	{
		this.tbMetaUrlBtnMSq = tbMetaUrlBtnMSq;
	}
}
