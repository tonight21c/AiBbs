package nexchal.com.mvc.meta.vo;

import java.io.Serializable;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * vw_meta_url_sql_mapper view의 vo 클래스
 * 
 * @author tonig
 *
 */
public class SqlMapParamVO extends SqlMapVO implements Serializable
{
	private static final ObjectMapper mapper = new ObjectMapper();

	/**
	 * 
	 */
	private static final long serialVersionUID = 3586140629887824011L;
	private String paramKey;
	private String paramValue;
	private String sessionLinkType;
	private String sessionLinkYn;
	
	private String tbMetaUrlSqlmapParamMSq;

	public String getParamKey()
	{
		return paramKey;
	}

	public void setParamKey(String paramKey)
	{
		this.paramKey = paramKey;
	}

	public String getParamValue()
	{
		return paramValue;
	}

	public void setParamValue(String paramValue)
	{
		this.paramValue = paramValue;
	}

	public String getTbMetaUrlSqlmapParamMSq()
	{
		return tbMetaUrlSqlmapParamMSq;
	}

	public void setTbMetaUrlSqlmapParamMSq(String tbMetaUrlSqlmapParamMSq)
	{
		this.tbMetaUrlSqlmapParamMSq = tbMetaUrlSqlmapParamMSq;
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
