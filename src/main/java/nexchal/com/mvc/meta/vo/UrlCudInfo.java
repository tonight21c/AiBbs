package nexchal.com.mvc.meta.vo;

import java.io.Serializable;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * vw_devUriSql_mapper view의 vo 클래스
 * @author tonig
 *
 */
public class UrlCudInfo implements Serializable
{
	
	private static final ObjectMapper mapper = new ObjectMapper();

	/**
	 * 
	 */
	private static final long serialVersionUID = -4050353902871093749L;

	/**
	 * 직렬화 하기 윈한 serial version id 자동생성
	 */

	private String urlTblCudInfoSeqNo;
	private String tableName;
	private String columnName;
	private String insYn;
	private String default_value;
	private String keyFieldYn;
	private String updYn;
	private String insUrl;
	private String updUrl;
	private String delUrl;
	private String dataType;
	private String dataFormat;
	private String ctrlName;
	private String orderNo;
	
	public String getTableName()
	{
		return tableName;
	}
	public void setTableName(String tableName)
	{
		this.tableName = tableName;
	}
	public String getColumnName()
	{
		return columnName;
	}
	public void setColumnName(String columnName)
	{
		this.columnName = columnName;
	}
	public String getInsYn()
	{
		return insYn;
	}
	public void setInsYn(String insYn)
	{
		this.insYn = insYn;
	}
	public String getDefault_value()
	{
		return default_value;
	}
	public void setDefault_value(String default_value)
	{
		this.default_value = default_value;
	}
	public String getKeyFieldYn()
	{
		return keyFieldYn;
	}
	public void setKeyFieldYn(String keyFieldYn)
	{
		this.keyFieldYn = keyFieldYn;
	}
	public String getUpdYn()
	{
		return updYn;
	}
	public void setUpdYn(String updYn)
	{
		this.updYn = updYn;
	}
	public String getInsUrl()
	{
		return insUrl;
	}
	public void setInsUrl(String insUrl)
	{
		this.insUrl = insUrl;
	}
	public String getUpdUrl()
	{
		return updUrl;
	}
	public void setUpdUrl(String updUrl)
	{
		this.updUrl = updUrl;
	}
	public String getDelUrl()
	{
		return delUrl;
	}
	public void setDelUrl(String delUrl)
	{
		this.delUrl = delUrl;
	}
	public String getDataType()
	{
		return dataType;
	}
	public void setDataType(String dataType)
	{
		this.dataType = dataType;
	}
	public String getDataFormat()
	{
		return dataFormat;
	}
	public void setDataFormat(String dataFormat)
	{
		this.dataFormat = dataFormat;
	}
	public String getCtrlName()
	{
		return ctrlName;
	}
	public void setCtrlName(String ctrlName)
	{
		this.ctrlName = ctrlName;
	}
	public String getOrderNo()
	{
		return orderNo;
	}
	public void setOrderNo(String orderNo)
	{
		this.orderNo = orderNo;
	}
	public String getUrlTblCudInfoSeqNo()
	{
		return urlTblCudInfoSeqNo;
	}
	public void setUrlTblCudInfoSeqNo(String urlTblCudInfoSeqNo)
	{
		this.urlTblCudInfoSeqNo = urlTblCudInfoSeqNo;
	}
	
	@Override
	public String toString()
	{
		try
		{
			return mapper.writeValueAsString(this);
		} catch (JsonProcessingException e)
		{
			return "{}";
		}
	}

}
