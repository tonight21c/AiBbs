package nexchal.com.mvc.data;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

public class SqlRunResult
{
	private PaginationInfo paginationInfo;
	private String paginationUiObjName;
	private Object data;
	private final String modelMapKey;
	private final String collectionType;
	
	public SqlRunResult(final String modelMapKey, final String collectionType)
	{
		this.modelMapKey = modelMapKey;
		this.collectionType = collectionType;
	}

	public PaginationInfo getPaginationInfo()
	{
		return paginationInfo;
	}

	public void setPaginationInfo(PaginationInfo paginationInfo)
	{
		this.paginationInfo = paginationInfo;
	}

	public String getPaginationUiObjName()
	{
		return paginationUiObjName;
	}

	public void setPaginationUiObjName(String paginationUiObjName)
	{
		this.paginationUiObjName = paginationUiObjName;
	}

	public Object getData()
	{
		return data;
	}

	public void setData(Object data)
	{
		this.data = data;
	}

	public String getModelMapKey()
	{
		return modelMapKey;
	}

	public String getCollectionType()
	{
		return collectionType;
	}
}
