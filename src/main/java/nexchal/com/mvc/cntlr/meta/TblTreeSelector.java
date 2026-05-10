package nexchal.com.mvc.cntlr.meta;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.meta.vo.SqlMapVO;
import nexchal.com.mvc.meta.vo.UrlVO;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.var.MetaDataConf;

/**
 * URL 과 매칭 된 sqlmap 들을 가져오는 기능을 수행한다.
 * @author tonig
 *
 */
public class TblTreeSelector
{
	/**
	 * URL 과 매칭 된 sqlmap 들을 가져오는 기능을 수행한다.
	 * @param controller
	 * @param model
	 * @return
	 * @throws Exception
	 */
	public List<SqlMapVO> select(CntlrCom controller) throws Exception
	{
		HttpServletRequest request = controller.getRequest();		
		
		NcAbstractDAO dao = controller.getDao();		
		String url = UrlExtractor.getInstance().getUrl(request, false);
		
		
		
		UrlVO urlVO = new UrlVO();
		urlVO.setUrl(url);
		
		//uriSqlMapper.select - uriSqlMapper 검색하면 될 것
		List<SqlMapVO> mapperLst = dao.selectList(MetaDataConf.SELECT_URL_SQLMAP_ID, urlVO);

//		Map<String, Object> infoParamMap = new LinkedHashMap<String, Object>();
//		CtrlModConfig.getInstance().addRequestURLtoMap(request, infoParamMap);
//
//		List<Map<String, Object>> columnLstSelectParamKey = CtrlModConfig.getInstance().createColumnLstSelectParamKeyForUpdate("URL");
//		
//		List<Map<String, Object>> orderLst = new ArrayList<Map<String, Object>>();
//		
//		Map<String,Object> columnOrder = new LinkedHashMap<String,Object>();
//		columnOrder.put("order_field", MetaDataConf.URI_SQL_MAPPER_SEQ_NO);
//		columnOrder.put("order_type", "asc");
//		
//		orderLst.add(columnOrder);
//		
//		CommandProps props = new CommandProps()
//				.setTblName(MetaDataConf.VW_URI_SQL_MAPPER)
//				.setParamMap(infoParamMap)
//				.setParamKeyLst(columnLstSelectParamKey)
//				.setOrderLst(orderLst);
		
		
		

		// table 목록 가져오기

		return mapperLst;
	}
}
