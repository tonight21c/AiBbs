package nexchal.com.mvc.cntlr.cud;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;


import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.cud.ModifyingProcessWithMappper;

import nexchal.com.util.MassiveParamMapToListTransformer;

import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 *
 */
public class ModifyMultiDataWithMapper extends CntlrCom
{
	
	public ModifyMultiDataWithMapper(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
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
		return doConcrete(model, null);
	}

	@Override
	public Boolean action(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		return doConcrete(model, null);
	}

	@Override
	protected Boolean doConcrete(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub	
		
		//UpdDataProcess facade = new UpdDataProcess(this);
		
		ModifyingProcessWithMappper facade = new ModifyingProcessWithMappper(this);
		

		MassiveParamMapToListTransformer transformer = new MassiveParamMapToListTransformer(getRequest(), MetaDataConf.UUID, "_");
		List<Map<String, Object>> paramLst = transformer.transform();

		for (Map<String, Object> param : paramLst)
		{				
			facade.updateData(param);
		}
		return true;
	}
}
