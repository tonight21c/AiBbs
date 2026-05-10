package nexchal.com.mvc.cntlr.model;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.ui.ModelMap;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.model.MapperDataModelBuilder;
import nexchal.com.util.RequestParamMapbuilder;

/**
 * 
 * @author tonig
 *
 */
public class SqlMapData extends CntlrCom
{
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public SqlMapData(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
	}
	
	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public SqlMapData(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao, url);
	}
	
	/**
	 * @param model
	 * @throws Exception
	 */
	public Boolean action(ModelMap model) throws Exception
	{
		Map<String, Object> paramMap = (new RequestParamMapbuilder(request)).build();
		return doConcrete(model, paramMap);
	}


	@Override
	public Boolean action(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub		
		System.out.println("paramMap ; " + paramMap);
		return doConcrete(model, paramMap);
	}
	
	public ModelMap getModelMap(Map<String, Object> paramMap) throws Exception
	{
		MapperDataModelBuilder builder = new MapperDataModelBuilder(this);		
		System.out.println("getModelMap started - paramMap: " + paramMap);		
		return builder.build(paramMap);
	}


	@Override
	protected Boolean doConcrete(ModelMap model, Map<String, Object> paramMap) throws Exception
	{				
		ModelMap newModelMap = getModelMap(paramMap);		
		model.mergeAttributes(newModelMap);
		return true;
	}
	
	
}
