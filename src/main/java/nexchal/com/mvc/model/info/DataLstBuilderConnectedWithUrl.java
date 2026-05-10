package nexchal.com.mvc.model.info;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.context.BeanFinder;
import nexchal.com.context.BeanNames;
import nexchal.com.dao.command.CommandProps;

import nexchal.com.dao.meta.vo.OrderByExp;
import nexchal.com.dao.meta.vo.ParamKey;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.DataListBuilder;
import nexchal.com.mvc.data.SimpleDataListBuilder;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.util.cache.CacheStorage;
import nexchal.com.var.CacheNames;
import nexchal.com.var.MetaDataConf;

/**
 * form 메타정보를 불러오기 위한 특수 목적용 클래스이다. 범용성이 없으니 활용하지 않기를 바란다.
 * 
 * @author tonig
 *
 */
public class DataLstBuilderConnectedWithUrl extends DataListBuilder
{
	private static final Logger logger = LoggerFactory.getLogger(DataLstBuilderConnectedWithUrl.class);

	
	/**
	 * 
	 * @param controller
	 * @param meta
	 */
	public DataLstBuilderConnectedWithUrl(final CntlrCom controller, final QueryMetaDataConnectedWithUrl meta)
	{
		super(controller, meta);		
	}

	/**
	 * @param columnName 컬럼명
	 */
	public <T> T build(String columnName) throws Exception
	{
		CntlrCom controller = getController();
		
		HttpServletRequest request = controller.getRequest();
				
		SimpleDataListBuilder builder = new SimpleDataListBuilder(controller);
		CommandProps props = makeProps(columnName);
		
		// cachestorage 빈을 가져온다.
		CacheStorage cacheStorage = (CacheStorage)BeanFinder.getBean(request, BeanNames.CACHE_STORAGE) ;
		String cacheKey = getCacheKey();
		
		// 저장되어 있는 값들을 가져온다.
		T retObj = cacheStorage.getValue(CacheNames.DATA_CONNECTED_WITH_URL, cacheKey);

		if(retObj == null) 
		{
			retObj = builder.build(props, MetaDataConf.COLLECTION_TYPE_LIST);
			cacheStorage.putValue(CacheNames.DATA_CONNECTED_WITH_URL, cacheKey, retObj);
		}
		
		return retObj;
	}
	
	private String getCacheKey()
	{
		CntlrCom controller = getController();
		
		HttpServletRequest request = controller.getRequest();
		String url = controller.getUrl();
		
		// restful 로 직접 밀어 넣지 않으면 Url Extractor 를 활용하여 url 을 추출한다.
		if(url == null || "".equals(url)) url = UrlExtractor.getInstance().getUrl(request, false);
		
		QueryMetaDataConnectedWithUrl meta = getMeta();

		String urlField = meta.getUrlField(); // 테이블에 있는 URL 필드
		String tblName = meta.getTblName(); // 테이블명
		String ordVarNm = meta.getOrdVarNm(); // 순서 기준 컬럼명
		
		String cacheKey = urlField + "||" + tblName+ "||" + ordVarNm+ "||" + url ;
		return cacheKey;
	}

	/**
	 * request 등 여러 context 관련 객체들을 활용하여
	 * 
	 * @param columnName
	 * @return
	 */
	private CommandProps makeProps(String columnName)
	{
		CntlrCom controller = getController();
		HttpServletRequest request = controller.getRequest();

		// 요청한 url 값 가져오기
		String url = controller.getUrl();
		
		// restful 로 직접 밀어 넣지 않으면 Url Extractor 를 활용하여 url 을 추출한다.
		if(url == null || "".equals(url)) url = UrlExtractor.getInstance().getUrl(request, false);
		
		QueryMetaDataConnectedWithUrl meta = getMeta();

		String urlField = meta.getUrlField(); // 테이블에 있는 URL 필드
		String tblName = meta.getTblName(); // 테이블명
		String ordVarNm = meta.getOrdVarNm(); // 순서 기준 컬럼명

		Map<String, Object> infoParamMap = new LinkedHashMap<String, Object>();
		infoParamMap.put(urlField, url);

		List<ParamKey> columnLstSelectParamKey = new ArrayList<ParamKey>();

		ParamKey paramKey = new ParamKey(urlField, "=", urlField, "");
		columnLstSelectParamKey.add(paramKey);

		List<OrderByExp> orderLst = new ArrayList<OrderByExp>();
		if (ordVarNm != null)
		{
			OrderByExp orderBy = new OrderByExp(ordVarNm, "asc");
			orderLst.add(orderBy);
		}

		//
		CommandProps props = new CommandProps()
				.setTblName(tblName)
				.setParamMap(infoParamMap)
				.setParamKeyLst(columnLstSelectParamKey)
				.setOrderLst(orderLst)
				.setDistinct(true);
		if (columnName != null && columnName.length() > 0)
			props.setColumnName(columnName);

		return props;
	}


}
