package nexchal.com.mvc.meta.vo;

import java.io.Serializable;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import nexchal.com.data.vo.ProgrmVO;

public class SelectTree extends ProgrmVO implements Serializable
{

	private static final ObjectMapper mapper = new ObjectMapper();

	/**
	 * 
	 */
	private static final long serialVersionUID = 4104780589649973871L;

	private String modelMapKey;

	private String tbMetaUrlSelectTreeMSq;
	
	private String paginationUiObjName;

	public String getModelMapKey()
	{
		return modelMapKey;
	}

	public void setModelMapKey(String modelMapKey)
	{
		this.modelMapKey = modelMapKey;
	}

	public String getTbMetaUrlSelectTreeMSq()
	{
		return tbMetaUrlSelectTreeMSq;
	}

	public void setTbMetaUrlSelectTreeMSq(String tbMetaUrlSelectTreeMSq)
	{
		this.tbMetaUrlSelectTreeMSq = tbMetaUrlSelectTreeMSq;
	}

	public String getPaginationUiObjName()
	{
		return paginationUiObjName;
	}

	public void setPaginationUiObjName(String paginationUiObjName)
	{
		this.paginationUiObjName = paginationUiObjName;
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
