package nexchal.com.mvc.cntlr.cud;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;


import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.cud.InsDataProcess;
import nexchal.com.util.MassiveParamMapToListTransformer;
import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 *
 */
public class InsertMultiData extends CntlrCom
{
	
	public InsertMultiData(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub
		super(request, response, dao);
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
		// TODO Auto-generated method stub
		Map<String, Object> paramMap = new RequestParamMapbuilder(getRequest()).build();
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
		
		InsDataProcess facade = new InsDataProcess(this);

		MassiveParamMapToListTransformer transformer = new MassiveParamMapToListTransformer(getRequest(), MetaDataConf.UUID, "_");
		List<Map<String, Object>> paramLst = transformer.transform();

		for (Map<String, Object> param : paramLst)
		{
			facade.insertData(param);
		}
		return true;
	}
}
