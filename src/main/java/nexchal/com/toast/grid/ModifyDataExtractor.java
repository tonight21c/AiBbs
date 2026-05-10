package nexchal.com.toast.grid;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import nexchal.com.func.ListMerger;
import nexchal.com.var.ToastUIVars;

/**
 * 
 * @author tonig
 *
 */
public class ModifyDataExtractor
{

	private HttpServletRequest request;
	private Collection<String> columnLst;
	
	/**
	 * 
	 * @param request
	 * @param columnLst
	 */
	public ModifyDataExtractor(HttpServletRequest request, Collection<String> columnLst)
	{
		this.request = request;
		this.columnLst = columnLst;
	}
	
	/**
	 * 엑셀 컬럼 정보를 활용하여 엑셀 자료를 업로드 한다.
	 * @param model
	 * @throws Exception
	 */
	public List<Map<String, Object>> extractCreatedRows() throws Exception
	{
		ToastGridParamMapToListTransformer transformer = new ToastGridParamMapToListTransformer(request, ToastUIVars.CREATED_ROWS);
		return transformer.transform(columnLst);
	}
	
	public List<Map<String, Object>> extractUpdatedRows() throws Exception
	{
		ToastGridParamMapToListTransformer transformer = new ToastGridParamMapToListTransformer(request, ToastUIVars.UPDATED_ROWS);
		return transformer.transform(columnLst);
	}

}
