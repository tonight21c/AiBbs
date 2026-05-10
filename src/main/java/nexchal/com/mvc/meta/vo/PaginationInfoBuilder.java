package nexchal.com.mvc.meta.vo;

import java.util.Map;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import nexchal.com.var.NcPropertyService;

public class PaginationInfoBuilder
{
	private String indexParamName, pageSizeKey, pageUnitKey;

	public PaginationInfoBuilder(String indexParamName, String pageSizeKey, String pageUnitKey)
	{
		// TODO Auto-generated constructor stub
		this.indexParamName = indexParamName;
		this.pageSizeKey = pageSizeKey;
		this.pageUnitKey = pageUnitKey;
	}

	/**
	 * 
	 * @param paramMap
	 * @param totalData
	 * @return
	 */
	public PaginationInfo build(Map<String, Object> paramMap)
	{
		int pageSize = 0;
		int pageUnit = 0;

		Object sPageSize = paramMap.get(pageSizeKey);
		Object sPageUnit = paramMap.get(pageUnitKey);
		
		NcPropertyService propertiesService = NcPropertyService.getInstance();

		if (sPageSize == null )
		{
			pageSize = propertiesService.getPageSize();			
		}
		else
		{
			pageSize = Integer.parseInt(sPageSize.toString());
		}
		
		
		if (sPageUnit == null)
		{
			pageUnit = propertiesService.getPageUnit();
		}
		else
		{
			pageUnit = Integer.parseInt(sPageUnit.toString());
		}

		PaginationInfo paginationInfo = new PaginationInfo();

		Object pageIndex = paramMap.get(indexParamName);

		if (pageIndex == null)
			pageIndex = "1";

		// 페이징 인덱스 가져오기
		int iPage = Integer.parseInt(pageIndex.toString());

		paginationInfo.setCurrentPageNo(iPage);
		paginationInfo.setRecordCountPerPage(pageUnit);
		paginationInfo.setPageSize(pageSize);				

		return paginationInfo;
	}

	/**
	 * 
	 * @param paramMap
	 * @param totalData
	 * @return
	 */
	public PaginationInfo build (Map<String, Object> paramMap, Object totalData)
	{
		PaginationInfo paginationInfo = build(paramMap);
		CurrentPageReviser reviser = new CurrentPageReviser(paginationInfo);
		
		// 총 데이터 갯수를 int 형으로 변환한다.
		if (totalData != null)
		{
			int iTotalData = Integer.parseInt(totalData.toString());
			paginationInfo.setTotalRecordCount(iTotalData);			
			
			int curPageNo = reviser.reviseCurPageNo();
			paginationInfo.setCurrentPageNo(curPageNo);
		}
		
		paramMap.put("firstIndex", paginationInfo.getFirstRecordIndex());
		paramMap.put("lastIndex", paginationInfo.getLastRecordIndex());
		paramMap.put("recordCountPerPage", paginationInfo.getRecordCountPerPage());

		return paginationInfo;
	}
}
