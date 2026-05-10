package nexchal.com.dao.meta.vo;

import java.io.Serializable;

public class BoolExp implements Serializable
{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 8191448870170476885L;
	
	private String prepend;
	private String leftOperand;
	private String operator;
	private String rightOperand;

	public String getLeftOperand()
	{
		return leftOperand;
	}

	public void setLeftOperand(String leftOperand)
	{
		this.leftOperand = leftOperand;
	}

	public String getOperator()
	{
		return operator;
	}

	public void setOperator(String operator)
	{
		this.operator = operator;
	}

	public String getRightOperand()
	{
		return rightOperand;
	}

	public void setRightOperand(String rightOperand)
	{
		this.rightOperand = rightOperand;
	}

	public String getPrepend()
	{
		return prepend;
	}

	public void setPrepend(String prepend)
	{
		this.prepend = prepend;
	}
}
