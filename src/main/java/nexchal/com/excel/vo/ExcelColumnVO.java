package nexchal.com.excel.vo;

import java.io.Serializable;

public class ExcelColumnVO implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -8702436798821404357L;
	private final int idx;
	private final String varName;
	
	public ExcelColumnVO(final int idx, final String header)
	{
		this.idx = idx;
		this.varName = header;
	}
	
	public String getVarName()
	{
		return varName;
	}
	
	public int getIdx()
	{
		return idx;
	}
	
}
