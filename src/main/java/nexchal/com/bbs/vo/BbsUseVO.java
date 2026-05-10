package nexchal.com.bbs.vo;

import java.io.Serializable;

public class BbsUseVO extends BbsMasterVO implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -7662075897774781724L;
	private String trgetId;
	private String registSeCode;

	public String getRegistSeCode()
	{
		return registSeCode;
	}

	public void setRegistSeCode(String registSeCode)
	{
		this.registSeCode = registSeCode;
	}

	public String getTrgetId()
	{
		return trgetId;
	}

	public void setTrgetId(String trgetId)
	{
		this.trgetId = trgetId;
	}

}
