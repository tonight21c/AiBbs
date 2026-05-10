package nexchal.com.mvc.meta.vo;

import java.io.Serializable;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import nexchal.com.var.MetaDataConf;

public class SelectTreeDetail extends SelectTree implements Serializable
{
	private static final ObjectMapper mapper = new ObjectMapper();
	/**
	 * 
	 */
	private static final long serialVersionUID = -5659613090341691880L;

	private String tableName;

	private String alias;
	private String offsetCount;
	private String collectionType;
	private String isLeaf;

	private String tbMetaUrlSelectTreeDSq;

	private String upperTbMetaUrlSelectTreeDSq;

	public String getTableName()
	{
		return tableName;
	}

	public void setTableName(String tableName)
	{
		this.tableName = tableName;
	}

	public String getAlias()
	{
		return alias;
	}

	public void setAlias(String alias)
	{
		this.alias = alias;
	}

	public String getOffsetCount()
	{
		return offsetCount;
	}

	public void setOffsetCount(String offsetCount)
	{
		this.offsetCount = offsetCount;
	}

	public String getCollectionType()
	{
		return collectionType;
	}

	public void setCollectionType(String collectionType)
	{
		this.collectionType = collectionType;
	}

	public String getIsLeaf()
	{
		return isLeaf;
	}

	public void setIsLeaf(String isLeaf)
	{
		this.isLeaf = isLeaf;
	}

	public String getTbMetaUrlSelectTreeDSq()
	{
		return tbMetaUrlSelectTreeDSq;
	}

	public void setTbMetaUrlSelectTreeDSq(String tbMetaUrlSelectTreeDSq)
	{
		this.tbMetaUrlSelectTreeDSq = tbMetaUrlSelectTreeDSq;
	}

	public String getUpperTbMetaUrlSelectTreeDSq()
	{
		return upperTbMetaUrlSelectTreeDSq;
	}

	public void setUpperTbMetaUrlSelectTreeDSq(String upperTbMetaUrlSelectTreeDSq)
	{
		this.upperTbMetaUrlSelectTreeDSq = upperTbMetaUrlSelectTreeDSq;
	}
	
	public boolean isTopAncestor()
	{
		return MetaDataConf.TOP_ANCESTOR_SEQ_NO.equals(upperTbMetaUrlSelectTreeDSq);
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
