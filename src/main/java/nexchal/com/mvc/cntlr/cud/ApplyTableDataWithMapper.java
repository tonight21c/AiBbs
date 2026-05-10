package nexchal.com.mvc.cntlr.cud;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.cud.DeleteProcessWithMappper;
import nexchal.com.mvc.data.cud.ModifyingProcessWithMappper;
import nexchal.com.util.MassiveParamMapToListTransformer;
import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 *
 */
public class ApplyTableDataWithMapper extends CntlrCom
{
	
	public ApplyTableDataWithMapper(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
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
		return true;
	}
	
	public Boolean update(ModelMap model, String rowNumVarName) throws Exception
	{
		// TODO Auto-generated method stub	
		
		//UpdDataProcess facade = new UpdDataProcess(this);
		
		ModifyingProcessWithMappper facade = new ModifyingProcessWithMappper(this);
		DeleteProcessWithMappper facade2 = new DeleteProcessWithMappper(this);

		MassiveParamMapToListTransformer transformer = new MassiveParamMapToListTransformer(getRequest(), MetaDataConf.UUID, "_");
		List<Map<String, Object>> paramLst = transformer.transform();	
		
		
		Map<String, Object> param = null; // 마지막 데이터를 활용하여 삭제처리
		for(int i = 0 ; i < paramLst.size(); i++)
		{
			param = paramLst.get(i);
			param.put(rowNumVarName, (i+1) + "");
			facade.updateData(param);
		}
		
		facade2.deleteData(param);

		return true;
	}
}
