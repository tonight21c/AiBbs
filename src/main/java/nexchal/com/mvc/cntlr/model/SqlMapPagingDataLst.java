package nexchal.com.mvc.cntlr.model;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper;
import org.springframework.ui.ModelMap;

import egovframework.com.cmm.LoginVO;
import nexchal.com.context.BeanFinder;
import nexchal.com.context.BeanNames;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.meta.MapperSelector;
import nexchal.com.mvc.data.model.MapperDataModelBuilder;
import nexchal.com.mvc.meta.vo.ListToMapTransformer;
import nexchal.com.mvc.meta.vo.SqlMapParamVO;
import nexchal.com.mvc.meta.vo.SqlMapVO;
import nexchal.com.mvc.meta.vo.UrlMapperParamToMap;
import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.util.cache.CacheStorage;
import nexchal.com.var.CacheNames;
import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 *
 */
public class SqlMapPagingDataLst extends CntlrCom
{
	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 */
	public SqlMapPagingDataLst(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub	
		super(request, response, dao);
	}
	
	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 */
	public SqlMapPagingDataLst(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		// TODO Auto-generated constructor stub	
		super(request, response, dao, url);
	}


	/**
	 * sql mapper 를 활용하여 데이터를 페이징으로 가져오고 modelmap에 투입
	 * @param model
	 * @param vo
	 * @throws Exception
	 */
	public Boolean action(ModelMap model) throws Exception
	{
		Map<String, Object> paramMap = (new RequestParamMapbuilder(request)).build();
		
		// cacheStorage
		CacheStorage cacheStorage = (CacheStorage)BeanFinder.getBean(request, BeanNames.CACHE_STORAGE) ;
		
		
		MapperSelector sqlMapSelector = new MapperSelector();
		List<SqlMapVO> sqlMapperLst = sqlMapSelector.select(this, "R");// 수정 및 등록하는 sqlMap 들을 찾아서 마구마구 밀어 넣는다.
		
		LoginVO loginVO = null;
		Object voObj = EgovUserDetailsHelper.getAuthenticatedUser();
		
		if(voObj != null && voObj instanceof LoginVO) loginVO = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();

		if (sqlMapperLst != null)
		{
			// sqlParameter 목록을 불러와서 하드하게 파람값을 밀어 넣는다.
			for (SqlMapVO tmp : sqlMapperLst)
			{
				List<SqlMapParamVO> paramLst = dao.selectCachedList(cacheStorage, CacheNames.SQL_MAP_PARAMETER, MetaDataConf.SELECT_URL_SQLMAP_PARAM_ID, tmp);
				ListToMapTransformer<SqlMapParamVO> transformer = new UrlMapperParamToMap<SqlMapParamVO>(paramLst, loginVO);
				Map<String, Object> innerParamMap = transformer.transform();
				paramMap.putAll(innerParamMap);
			}
		}
		
		return doConcrete(model, paramMap);
	}
	
	@Override
	public Boolean action(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		return doConcrete(model, paramMap);
	}

	@Override
	protected Boolean doConcrete(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		System.out.println("paramMap: " + paramMap);
		// 기존과 달리 page_index 변수명을 넣어야 한다. 넣지 않을 경우 현재 페이지번호 확인 불가.
		MapperDataModelBuilder builder = new MapperDataModelBuilder(this, MetaDataConf.PAGE_INDEX, MetaDataConf.PAGE_SIZE, MetaDataConf.PAGE_UNIT);
		
		ModelMap newModelMap = builder.build(paramMap);		
		model.mergeAttributes(newModelMap);
		return true;
	}
}
