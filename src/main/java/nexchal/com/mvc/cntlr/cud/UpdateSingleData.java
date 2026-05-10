package nexchal.com.mvc.cntlr.cud;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.cud.UpdDataProcess;
import nexchal.com.util.RequestParamMapbuilder;

/**
 * 
 * @author tonig
 *
 */
public class UpdateSingleData extends CntlrCom
{
	public UpdateSingleData(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub
		super(request, response, dao);
	}
	
	public UpdateSingleData(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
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
		
		UpdDataProcess facade = new UpdDataProcess(this);
		facade.updateData(paramMap);
		
		// key field 추출 클래스를 활용하여 key field 가져오기
//		KeyFieldParameterBuilder builder = new KeyFieldParameterBuilder();		
//		model.addAttribute(MetaDataConf.REDIRECT_KEY_PARAM, builder.build(props));
		
		return true;
	}

}
