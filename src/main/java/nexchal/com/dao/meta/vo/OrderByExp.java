package nexchal.com.dao.meta.vo;

import java.io.Serializable;

public class OrderByExp implements Serializable
{
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 7057482244551591007L;
	
	
	private String orderField;
	private String orderType;
	
	
	public OrderByExp(String orderField, String orderType)
	{
		this.orderField = orderField;
		this.orderType = orderType;
	}
	
	public String getOrderField()
	{
		return orderField;
	}
	public void setOrderField(String orderField)
	{
		this.orderField = orderField;
	}
	public String getOrderType()
	{
		return orderType;
	}
	public void setOrderType(String orderType)
	{
		this.orderType = orderType;
	}
	
	

	
}
