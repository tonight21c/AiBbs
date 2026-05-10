package nexchal.com.mvc.meta.vo;

import java.io.Serializable;
import java.util.Map;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import nexchal.com.data.vo.ProgrmVO;

/**
 * vw_meta_url_sql_mapper view의 vo 클래스
 * @author tonig
 *
 */
public class SqlMapVO extends ProgrmVO implements Serializable
{

	private static final ObjectMapper mapper = new ObjectMapper();
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6675062220360521410L;
	private String tbMetaUrlSqlmapMSq;
	private String sqlmapId;
	private String totalSqlmapId;
	private String modelMapKey;
	private String collectionType;	
	private String paginationUiObjName;
	private String crud;
	
	private Object paramObj;



	public String getModelMapKey()
	{
		return modelMapKey;
	}

	public void setModelMapKey(String modelMapKey)
	{
		this.modelMapKey = modelMapKey;
	}

	public String getCollectionType()
	{
		return collectionType;
	}

	public void setCollectionType(String collectionType)
	{
		this.collectionType = collectionType;
	}


	public String getPaginationUiObjName()
	{
		return paginationUiObjName;
	}

	public void setPaginationUiObjName(String paginationUiObjName)
	{
		this.paginationUiObjName = paginationUiObjName;
	}

	public Object getParamObj()
	{
		return paramObj;
	}

	public void setParamObj(Object paramObj)
	{
		this.paramObj = paramObj;
	}

	public String getSqlmapId()
	{
		return sqlmapId;
	}

	public void setSqlmapId(String sqlmapId)
	{
		this.sqlmapId = sqlmapId;
	}

	public String getTotalSqlmapId()
	{
		return totalSqlmapId;
	}

	public void setTotalSqlmapId(String totalSqlmapId)
	{
		this.totalSqlmapId = totalSqlmapId;
	}

	public String getTbMetaUrlSqlmapMSq()
	{
		return tbMetaUrlSqlmapMSq;
	}

	public void setTbMetaUrlSqlmapMSq(String tbMetaUrlSqlmapMSq)
	{
		this.tbMetaUrlSqlmapMSq = tbMetaUrlSqlmapMSq;
	}

	public String getCrud()
	{
		return crud;
	}

	public void setCrud(String crud)
	{
		this.crud = crud;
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
