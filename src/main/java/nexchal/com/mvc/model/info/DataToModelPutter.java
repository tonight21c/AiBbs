package nexchal.com.mvc.model.info;

import java.util.List;
import java.util.Map;

import org.springframework.ui.ModelMap;

import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.DataListBuilder;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;

/**
 * 
 * @author tonig
 *
 */
public class DataToModelPutter
{
	private final DataListBuilder builder;

	/**
	 * 
	 * @param controller
	 * @param tblName
	 * @param urlField
	 * @param ynField
	 * @param modelName
	 * @param ynValue
	 */
	public DataToModelPutter(final DataListBuilder builder)
	{		
		this.builder = builder;
	}

	/**
	 * URL 및 query string 을 활용하여 연관된 테이블에 저장데이터를 가져오고 나서
	 * model Map에 밀어 넣는다.
	 */
	@SuppressWarnings("unchecked")
	public void put(ModelMap model) throws Exception
	{
		// table 목록 가져오기
		List<?> tblLst = buildDataLst();		
		QueryMetaDataConnectedWithUrl meta = builder.getMeta();
		String modelName = meta.getModelName();
		model.addAttribute(modelName, tblLst);

	}

	@SuppressWarnings("unchecked")
	public <T> T buildDataLst() throws Exception
	{
		// table 목록 가져오기		
		return builder.build(null);
	}

	@SuppressWarnings("unchecked")
	public <T> T buildData() throws Exception
	{
		// table 목록 가져오기
		List<T> tblLst = buildDataLst();

		if (tblLst != null && tblLst.size() > 0)
		{
			return tblLst.get(0);
		}

		return null;
	}
}
