package nexchal.com.mvc.meta.vo;

import java.io.Serializable;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import nexchal.com.data.vo.ProgrmVO;

/**
 * 첨부필드 VO
 * @author tonig
 *
 */
public class AtchFieldVO extends ProgrmVO implements Serializable
{
	
	private static final ObjectMapper mapper = new ObjectMapper();

	/**
	 * 
	 */
	private static final long serialVersionUID = -8161800381512056695L;

	private String tbMetaAtchFieldMSq;
	private String atchFieldPrefix;
	private String tbMetaUrlTblCudDSq;

	private String columnName;
	private String tableName;
	private String cudGb;
	private String inputName;
	private String searchUrl;
	private String storePath;
	private String fileNamePre;

	public String getTbMetaAtchFieldMSq()
	{
		return tbMetaAtchFieldMSq;
	}

	public void setTbMetaAtchFieldMSq(String tbMetaAtchFieldMSq)
	{
		this.tbMetaAtchFieldMSq = tbMetaAtchFieldMSq;
	}

	public String getAtchFieldPrefix()
	{
		return atchFieldPrefix;
	}

	public void setAtchFieldPrefix(String atchFieldPrefix)
	{
		this.atchFieldPrefix = atchFieldPrefix;
	}

	public String getTbMetaUrlTblCudDSq()
	{
		return tbMetaUrlTblCudDSq;
	}

	public void setTbMetaUrlTblCudDSq(String tbMetaUrlTblCudDSq)
	{
		this.tbMetaUrlTblCudDSq = tbMetaUrlTblCudDSq;
	}

	public String getColumnName()
	{
		return columnName;
	}

	public void setColumnName(String columnName)
	{
		this.columnName = columnName;
	}

	public String getTableName()
	{
		return tableName;
	}

	public void setTableName(String tableName)
	{
		this.tableName = tableName;
	}

	public String getCudGb()
	{
		return cudGb;
	}

	public void setCudGb(String cudGb)
	{
		this.cudGb = cudGb;
	}

	public String getSearchUrl()
	{
		return searchUrl;
	}

	public void setSearchUrl(String searchUrl)
	{
		this.searchUrl = searchUrl;
	}

	public String getInputName()
	{
		return inputName;
	}

	public void setInputName(String inputName)
	{
		this.inputName = inputName;
	}

	public String getStorePath()
	{
		return storePath;
	}

	public void setStorePath(String storePath)
	{
		this.storePath = storePath;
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

	public String getFileNamePre()
	{
		return fileNamePre;
	}

	public void setFileNamePre(String fileNamePre)
	{
		this.fileNamePre = fileNamePre;
	}

}
