package nexchal.com.data.vo;

import java.io.Serializable;

public class CommonDataVO implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 2328075087918001338L;
	private String frstRegisterId;
	private String frstRegistPnttm;
	private String lastUpdusrId;
	private String lastUpdtPnttm;
	private String delYn;
	private String rn;

	public String getFrstRegisterId()
	{
		return frstRegisterId;
	}

	public void setFrstRegisterId(String frstRegisterId)
	{
		this.frstRegisterId = frstRegisterId;
	}

	public String getFrstRegistPnttm()
	{
		return frstRegistPnttm;
	}

	public void setFrstRegistPnttm(String frstRegistPnttm)
	{
		this.frstRegistPnttm = frstRegistPnttm;
	}

	public String getLastUpdusrId()
	{
		return lastUpdusrId;
	}

	public void setLastUpdusrId(String lastUpdusrId)
	{
		this.lastUpdusrId = lastUpdusrId;
	}

	public String getLastUpdtPnttm()
	{
		return lastUpdtPnttm;
	}

	public void setLastUpdtPnttm(String lastUpdtPnttm)
	{
		this.lastUpdtPnttm = lastUpdtPnttm;
	}

	public String getDelYn()
	{
		return delYn;
	}

	public void setDelYn(String delYn)
	{
		this.delYn = delYn;
	}

	public String getRn()
	{
		return rn;
	}

	public void setRn(String rn)
	{
		this.rn = rn;
	}
}
