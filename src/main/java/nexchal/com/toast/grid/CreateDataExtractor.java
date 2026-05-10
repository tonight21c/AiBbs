package nexchal.com.toast.grid;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import nexchal.com.func.ListMerger;
import nexchal.com.var.ToastUIVars;

/**
 * request 객체를 활용하여 created_rows 
 * @author tonig
 *
 */
public class CreateDataExtractor
{

	private HttpServletRequest request;
	private Collection<String> columnLst;
	public CreateDataExtractor(HttpServletRequest request, Collection<String> columnLst)
	{
		this.request = request;
		this.columnLst = columnLst;
	}
	/**
	 * 엑셀 컬럼 정보를 활용하여 엑셀 자료를 업로드 한다.
	 * 
	 * @param model
	 * @throws Exception
	 */
	public List<Map<String, Object>> extract() throws Exception
	{
		ToastGridParamMapToListTransformer transformer = new ToastGridParamMapToListTransformer(request, ToastUIVars.CREATED_ROWS);
		List<Map<String,Object>> extractLst1 = transformer.transform(columnLst);		
		
		return extractLst1;		
	}

}
