package nexchal.com.dao.meta.vo;

import java.io.Serializable;

import nexchal.com.data.vo.ProgrmVO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class TblCudVO extends ProgrmVO implements Serializable
{
	
	private static final ObjectMapper mapper = new ObjectMapper();

	/**
	 * 
	 */
	private static final long serialVersionUID = -5521807102832977140L;
	private String tbMetaUrlTblCudMSq;
	private String tableName;
	private String columnName;
	private String defaultValue;
	private String keyFieldYn;
	private String dataType;
	private String dataFormat;
	private String inputName;
	private String cudGb;
	private String sequenceName;
	private String sessionLinkYn;
	private String sessionLinkType;
	private String valuePrefix;
	private String nullIfEmpty;
	private String tbMetaUrlTblCudDSq;

	public String getTbMetaUrlTblCudMSq()
	{
		return tbMetaUrlTblCudMSq;
	}

	public void setTbMetaUrlTblCudMSq(String tbMetaUrlTblCudMSq)
	{
		this.tbMetaUrlTblCudMSq = tbMetaUrlTblCudMSq;
	}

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

	public String getDefaultValue()
	{
		return defaultValue;
	}

	public void setDefaultValue(String defaultValue)
	{
		this.defaultValue = defaultValue;
	}

	public String getKeyFieldYn()
	{
		return keyFieldYn;
	}

	public void setKeyFieldYn(String keyFieldYn)
	{
		this.keyFieldYn = keyFieldYn;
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

	public String getInputName()
	{
		return inputName;
	}

	public void setInputName(String inputName)
	{
		this.inputName = inputName;
	}

	public String getCudGb()
	{
		return cudGb;
	}

	public void setCudGb(String cudGb)
	{
		this.cudGb = cudGb;
	}

	public String getSequenceName()
	{
		return sequenceName;
	}

	public void setSequenceName(String sequenceName)
	{
		this.sequenceName = sequenceName;
	}

	public String getSessionLinkYn()
	{
		return sessionLinkYn;
	}

	public void setSessionLinkYn(String sessionLinkYn)
	{
		this.sessionLinkYn = sessionLinkYn;
	}

	public String getSessionLinkType()
	{
		return sessionLinkType;
	}

	public void setSessionLinkType(String sessionLinkType)
	{
		this.sessionLinkType = sessionLinkType;
	}

	public String getValuePrefix()
	{
		return valuePrefix;
	}

	public void setValuePrefix(String valuePrefix)
	{
		this.valuePrefix = valuePrefix;
	}

	public String getNullIfEmpty()
	{
		return nullIfEmpty;
	}

	public void setNullIfEmpty(String nullIfEmpty)
	{
		this.nullIfEmpty = nullIfEmpty;
	}

	public String getTbMetaUrlTblCudDSq()
	{
		return tbMetaUrlTblCudDSq;
	}

	public void setTbMetaUrlTblCudDSq(String tbMetaUrlTblCudDSq)
	{
		this.tbMetaUrlTblCudDSq = tbMetaUrlTblCudDSq;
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
