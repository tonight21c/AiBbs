package nexchal.com.bbs.vo;

import java.io.Serializable;

public class BbsExtraField extends BbsMasterVO implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 6733171198963242457L;
	private String tbBbsExtraFieldMSq;
	private String fieldName;
	private String fieldNameKor;
	private String fieldType;
	private String reqYn;
	private String codeId;
	private String upperFieldName;
	private String upperFieldValue;
	private String pattern;
	private String maxValue;
	private String minValue;
	private String defaultValue;

	public String getTbBbsExtraFieldMSq()
	{
		return tbBbsExtraFieldMSq;
	}

	public void setTbBbsExtraFieldMSq(String tbBbsExtraFieldMSq)
	{
		this.tbBbsExtraFieldMSq = tbBbsExtraFieldMSq;
	}

	public String getFieldName()
	{
		return fieldName;
	}

	public void setFieldName(String fieldName)
	{
		this.fieldName = fieldName;
	}

	public String getFieldNameKor()
	{
		return fieldNameKor;
	}

	public void setFieldNameKor(String fieldNameKor)
	{
		this.fieldNameKor = fieldNameKor;
	}

	public String getFieldType()
	{
		return fieldType;
	}

	public void setFieldType(String fieldType)
	{
		this.fieldType = fieldType;
	}

	public String getReqYn()
	{
		return reqYn;
	}

	public void setReqYn(String reqYn)
	{
		this.reqYn = reqYn;
	}

	public String getCodeId()
	{
		return codeId;
	}

	public void setCodeId(String codeId)
	{
		this.codeId = codeId;
	}

	public String getUpperFieldName()
	{
		return upperFieldName;
	}

	public void setUpperFieldName(String upperFieldName)
	{
		this.upperFieldName = upperFieldName;
	}

	public String getUpperFieldValue()
	{
		return upperFieldValue;
	}

	public void setUpperFieldValue(String upperFieldValue)
	{
		this.upperFieldValue = upperFieldValue;
	}

	public String getPattern()
	{
		return pattern;
	}

	public void setPattern(String pattern)
	{
		this.pattern = pattern;
	}

	public String getMaxValue()
	{
		return maxValue;
	}

	public void setMaxValue(String maxValue)
	{
		this.maxValue = maxValue;
	}

	public String getMinValue()
	{
		return minValue;
	}

	public void setMinValue(String minValue)
	{
		this.minValue = minValue;
	}

	public String getDefaultValue()
	{
		return defaultValue;
	}

	public void setDefaultValue(String defaultValue)
	{
		this.defaultValue = defaultValue;
	}

}
