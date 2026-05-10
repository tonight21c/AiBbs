package nexchal.com.mvc.cntlr.model;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
public class DataList extends CntlrCom
{
	
	public DataList(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
	}

	/**
	 * 
	 * @param model
	 * @return 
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
		return doConcrete(model, paramMap);
	}

	@Override
	protected Boolean doConcrete(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		MapperDataModelBuilder facade = new MapperDataModelBuilder(this);		
		ModelMap newModelMap = facade.build(paramMap);
		model.mergeAttributes(newModelMap);
		return true;
	}
}
