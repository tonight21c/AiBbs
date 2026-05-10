package nexchal.com.mvc.meta.vo;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;


public class CurrentPageReviser
{
	private final PaginationInfo paginationInfo;

	public CurrentPageReviser(final PaginationInfo paginationInfo)
	{
		// TODO Auto-generated constructor stub
		this.paginationInfo = paginationInfo;
	}
	
	public int reviseCurPageNo()
	{
		int lastPageNo = paginationInfo.getLastPageNo();
		int curPageNo = paginationInfo.getCurrentPageNo();
				
		return (curPageNo > lastPageNo ? lastPageNo : curPageNo);
	}

}
