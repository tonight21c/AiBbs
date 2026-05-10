package nexchal.com.bbs.vo;

import java.io.Serializable;

import nexchal.com.data.vo.CommonDataVO;

public class BbsMasterVO extends CommonDataVO implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 2256794933571030384L;
	private String bbsId;
	private String bbsNm;
	private String bbsIntrcn;
	private String bbsTyCode;
	private String bbsAttrbCode;
	private String replyPosblAt;
	private String fileAtchPosblAt;
	private String atchPosblFileNumber;
	private String atchPosblFileSize;
	private String useAt;
	private String tmplatId;

	public String getBbsId()
	{
		return bbsId;
	}

	public void setBbsId(String bbsId)
	{
		this.bbsId = bbsId;
	}

	public String getBbsNm()
	{
		return bbsNm;
	}

	public void setBbsNm(String bbsNm)
	{
		this.bbsNm = bbsNm;
	}

	public String getBbsIntrcn()
	{
		return bbsIntrcn;
	}

	public void setBbsIntrcn(String bbsIntrcn)
	{
		this.bbsIntrcn = bbsIntrcn;
	}

	public String getBbsTyCode()
	{
		return bbsTyCode;
	}

	public void setBbsTyCode(String bbsTyCode)
	{
		this.bbsTyCode = bbsTyCode;
	}

	public String getBbsAttrbCode()
	{
		return bbsAttrbCode;
	}

	public void setBbsAttrbCode(String bbsAttrbCode)
	{
		this.bbsAttrbCode = bbsAttrbCode;
	}

	public String getReplyPosblAt()
	{
		return replyPosblAt;
	}

	public void setReplyPosblAt(String replyPosblAt)
	{
		this.replyPosblAt = replyPosblAt;
	}

	public String getFileAtchPosblAt()
	{
		return fileAtchPosblAt;
	}

	public void setFileAtchPosblAt(String fileAtchPosblAt)
	{
		this.fileAtchPosblAt = fileAtchPosblAt;
	}

	public String getAtchPosblFileNumber()
	{
		return atchPosblFileNumber;
	}

	public void setAtchPosblFileNumber(String atchPosblFileNumber)
	{
		this.atchPosblFileNumber = atchPosblFileNumber;
	}

	public String getAtchPosblFileSize()
	{
		return atchPosblFileSize;
	}

	public void setAtchPosblFileSize(String atchPosblFileSize)
	{
		this.atchPosblFileSize = atchPosblFileSize;
	}

	public String getUseAt()
	{
		return useAt;
	}

	public void setUseAt(String useAt)
	{
		this.useAt = useAt;
	}

	public String getTmplatId()
	{
		return tmplatId;
	}

	public void setTmplatId(String tmplatId)
	{
		this.tmplatId = tmplatId;
	}

}
