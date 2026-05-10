package nexchal.com.bbs.vo;

import java.io.Serializable;

import nexchal.com.auth.vo.GroupMemberVO;

public class BbsMngVO extends GroupMemberVO implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7194329156991999831L;

	private String bbsId;
	private String comtnbbsmnggroupSq;

	public String getComtnbbsmnggroupSq()
	{
		return comtnbbsmnggroupSq;
	}

	public void setComtnbbsmnggroupSq(String comtnbbsmnggroupSq)
	{
		this.comtnbbsmnggroupSq = comtnbbsmnggroupSq;
	}

	public String getBbsId()
	{
		return bbsId;
	}

	public void setBbsId(String bbsId)
	{
		this.bbsId = bbsId;
	}

}
