package nexchal.com.mvc.data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import egovframework.com.cmm.LoginVO;
import nexchal.com.context.BeanFinder;
import nexchal.com.context.BeanNames;
import nexchal.com.dao.NcAbstractDAO;


import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.meta.MapperSelector;
import nexchal.com.mvc.data.model.SimpleDataModelBuilder;
import nexchal.com.mvc.meta.vo.ListToMapTransformer;
import nexchal.com.mvc.meta.vo.PaginationInfoBuilder;
import nexchal.com.mvc.meta.vo.UrlMapperParamToMap;
import nexchal.com.util.cache.CacheStorage;
import nexchal.com.mvc.meta.vo.SqlMapParamVO;
import nexchal.com.mvc.meta.vo.SqlMapVO;
import nexchal.com.var.CacheNames;
import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 */
public class ReadingMapperResultBuilder
{
	/**
	 * 
	 */
	private static final Logger logger = LoggerFactory.getLogger(SimpleDataModelBuilder.class);
	/**
	 * 
	 */
	private CntlrCom controller;
	/**
	 * 
	 */
	private String indexParamName;
	/**
	 * 
	 */
	private String pageSizeKey;
	/**
	 * 
	 */
	private String pageUnitKey;

	/**
	 * 
	 * @param process
	 */
	public ReadingMapperResultBuilder(DataProcess process)
	{
		controller = process.getController();
		indexParamName = process.getIndexParamName();
		pageSizeKey = process.getPageSizeKey();
		pageUnitKey = process.getPageUnitKey();
	}

	/**
	 * 
	 * @param paramMap
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public List<SqlRunResult> build(Map<String, Object> paramMap) throws Exception
	{
		logger.info(this.getClass() + "::getData run");

		NcAbstractDAO dao = controller.getDao();
		HttpServletRequest request = controller.getRequest();

		MapperSelector sqlMapSelector = new MapperSelector();
		List<SqlMapVO> sqlMapperLst = sqlMapSelector.select(controller, "R");
		
		CacheStorage cacheStorage = (CacheStorage)BeanFinder.getBean(request, BeanNames.CACHE_STORAGE) ;

		PaginationInfoBuilder pp = new PaginationInfoBuilder(indexParamName, pageSizeKey, pageUnitKey);

		List<SqlRunResult> resultLst = new ArrayList<SqlRunResult>();
		
		// 세션을 통하여 자신의 상세정보를 연동하기 위한 loginVO 객체 가져오기
		LoginVO loginVO = null;
		Object voObj = EgovUserDetailsHelper.getAuthenticatedUser();
		
		if(voObj != null && voObj instanceof LoginVO) loginVO = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();

		// 해당 url 에 맞는 tbl 목록을 가져와서 반복하여 데이터를 가져온다.
		if (sqlMapperLst != null)
		{
			for (SqlMapVO tmp : sqlMapperLst)
			{
				List<SqlMapParamVO> paramLst = dao.selectCachedList(cacheStorage, CacheNames.SQL_MAP_PARAMETER, MetaDataConf.SELECT_URL_SQLMAP_PARAM_ID, tmp);
				ListToMapTransformer<SqlMapParamVO> transformer = new UrlMapperParamToMap<SqlMapParamVO>(paramLst, loginVO);
				Map<String, Object> innerParamMap = transformer.transform();

				// request를 활용하여 변환된 parameter를 밀어 넣는다.
				innerParamMap.putAll(paramMap);
				

				String modelMapKey = tmp.getModelMapKey();
				String collectionType = tmp.getCollectionType();
				String sqlId = tmp.getSqlmapId();
				Object data = null;

				if (collectionType != null && sqlId != null)
				{

					SqlRunResult result = new SqlRunResult(modelMapKey, collectionType);					

					if (MetaDataConf.COLLECTION_TYPE_DETAIL.equals(collectionType))
					{
						data = dao.selectOne(sqlId, innerParamMap);
					} else if (MetaDataConf.COLLECTION_TYPE_LIST.equals(collectionType))
					{
						data = dao.selectList(sqlId, innerParamMap);
					} else if (MetaDataConf.COLLECTION_TYPE_PAGING.equals(collectionType) 
							&& indexParamName != null)
					{
						String total_sql_id = tmp.getTotalSqlmapId();
						Object totalData = dao.selectOne(total_sql_id, innerParamMap);
						PaginationInfo paginationInfo = pp.build(innerParamMap, totalData);

						String paginationUiObjName = tmp.getPaginationUiObjName();

						data = dao.selectList(sqlId, innerParamMap);

						result.setPaginationInfo(paginationInfo);
						result.setPaginationUiObjName(paginationUiObjName);

					}

					result.setData(data);

					if (data != null)
						resultLst.add(result);
					
					
					tmp.setParamObj(innerParamMap);

				}

			}
			logger.info(this.getClass() + "::getData terminate");

		}

		return resultLst;

	}
}
