package nexchal.com.mvc.cntlr.cud;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper;
import org.springframework.ui.ModelMap;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import egovframework.com.cmm.LoginVO;
import nexchal.com.context.BeanFinder;
import nexchal.com.context.BeanNames;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.meta.KeyFieldParameterBuilder;
import nexchal.com.mvc.cntlr.meta.MapperSelector;
import nexchal.com.mvc.data.cud.InsDataProcess;
import nexchal.com.mvc.data.cud.ModifyingProcessWithMappper;
import nexchal.com.mvc.data.cud.UpdDataProcess;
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
public class ModifyDataWithMapper extends CntlrCom
{
	public ModifyDataWithMapper(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub
		super(request, response, dao);
	}
	
	public ModifyDataWithMapper(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		// TODO Auto-generated constructor stub
		super(request, response, dao, url);
	}

	/**
	 * 
	 * @param model
	 * @param paramMap
	 * @param class1
	 * @param request
	 * @throws Exception
	 */
	public Boolean action(ModelMap model) throws Exception
	{
		// request 객체를 활용하여 paramMap을 생성한다.
		Map<String, Object> paramMap = new RequestParamMapbuilder(getRequest()).build();
		CacheStorage cacheStorage = (CacheStorage)BeanFinder.getBean(request, BeanNames.CACHE_STORAGE) ;
		
		MapperSelector sqlMapSelector = new MapperSelector();
		List<SqlMapVO> sqlMapperLst = sqlMapSelector.select(this, "U");// 수정 및 등록하는 sqlMap 들을 찾아서 마구마구 밀어 넣는다.
		LoginVO loginVO = null;
		Object voObj = EgovUserDetailsHelper.getAuthenticatedUser();
		
		if(voObj != null && voObj instanceof LoginVO) loginVO = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();

		if (sqlMapperLst != null)
		{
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

		ModifyingProcessWithMappper process = new ModifyingProcessWithMappper(this);
		process.updateData(paramMap);

		return true;
	}

}
