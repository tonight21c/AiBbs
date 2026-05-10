package nexchal.com.dao.meta.vo;

import java.io.Serializable;

import nexchal.com.data.vo.CommonDataVO;

public class ParamKey extends CommonDataVO implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 171709361360582427L;
	/**
	 * 
	 */
	
	private String tbMetaYrlSelectTreeDParamKeySq;
	private String paramKey;
	private String operator;
	private String rightOperand;
	private String prepend;
	
	public ParamKey()
	{}

	public ParamKey(final String paramKey, final String operator, final String rightOperand, final String prepend)
	{
		this.setParamKey(paramKey);
		this.setOperator(operator);
		this.setRightOperand(rightOperand);
		this.setPrepend(prepend);
	}

	public String getParamKey()
	{
		return paramKey;
	}

	public String getOperator()
	{
		return operator;
	}

	public String getRightOperand()
	{
		return rightOperand;
	}

	public String getPrepend()
	{
		return prepend;
	}

	public void setOperator(String operator)
	{
		this.operator = operator;
	}

	public void setRightOperand(String rightOperand)
	{
		this.rightOperand = rightOperand;
	}

	public void setPrepend(String prepend)
	{
		this.prepend = prepend;
	}

	public void setParamKey(String paramKey)
	{
		this.paramKey = paramKey;
	}

	public String getTbMetaYrlSelectTreeDParamKeySq()
	{
		return tbMetaYrlSelectTreeDParamKeySq;
	}

	public void setTbMetaYrlSelectTreeDParamKeySq(String tbMetaYrlSelectTreeDParamKeySq)
	{
		this.tbMetaYrlSelectTreeDParamKeySq = tbMetaYrlSelectTreeDParamKeySq;
	}

}
