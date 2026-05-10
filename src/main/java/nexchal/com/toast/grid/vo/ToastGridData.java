package nexchal.com.toast.grid.vo;

public class ToastGridData
{
	private ToastGridPagination pagination;
	private Object contents;
	
	public ToastGridData(Object contents, ToastGridPagination pagination)
	{
		this.pagination = pagination;
		this.contents = contents;
	}	

	public ToastGridPagination getPagination()
	{
		return pagination;
	}

	public void setPagination(ToastGridPagination pagination)
	{
		this.pagination = pagination;
	}

	public Object getContents()
	{
		return contents;
	}

	public void setContents(Object contents)
	{
		this.contents = contents;
	}
	
}
