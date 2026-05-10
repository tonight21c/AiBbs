package nexchal.com.dao.meta.vo;

import java.io.Serializable;

public class SequenceVO extends TblCudVO implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8182287626097666386L;

	private String tbMetaUrlSequenceMSq;
	private String sequenceName;
	private String valuePrefix;

	public String getTbMetaUrlSequenceMSq()
	{
		return tbMetaUrlSequenceMSq;
	}

	public void setTbMetaUrlSequenceMSq(String tbMetaUrlSequenceMSq)
	{
		this.tbMetaUrlSequenceMSq = tbMetaUrlSequenceMSq;
	}

	public String getSequenceName()
	{
		return sequenceName;
	}

	public void setSequenceName(String sequenceName)
	{
		this.sequenceName = sequenceName;
	}

	public String getValuePrefix()
	{
		return valuePrefix;
	}

	public void setValuePrefix(String valuePrefix)
	{
		this.valuePrefix = valuePrefix;
	}


}
