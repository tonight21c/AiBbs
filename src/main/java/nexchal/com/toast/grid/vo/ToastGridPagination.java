package nexchal.com.toast.grid.vo;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

public class ToastGridPagination
{
	private int totalCount;
	private int page;
	
	public ToastGridPagination(int totalCount, int page)
	{
		this.totalCount = totalCount;
		this.page = page;
	}
	
	public ToastGridPagination(PaginationInfo paginationInfo)
	{
		this.totalCount = paginationInfo.getTotalRecordCount();
		this.page = paginationInfo.getCurrentPageNo();
	}
	
	
	public int getTotalCount()
	{
		return totalCount;
	}
	public void setTotalCount(int totalCount)
	{
		this.totalCount = totalCount;
	}
	public int getPage()
	{
		return page;
	}
	public void setPage(int page)
	{
		this.page = page;
	}
}
