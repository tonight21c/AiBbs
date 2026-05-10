package nexchal.com.mvc.cntlr.ajax;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.ajax.DataSender;
import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.var.MetaDataConf;

public class SimpleJsonDataSender extends CntlrCom
{

	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 */
	public SimpleJsonDataSender(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
	}

	/**
	 * sql mapper 를 활용하여 단일 데이터를 가져와 modelmap에 투입
	 * 
	 * @param model
	 * @param vo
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
		DataSender sender = new DataSender(this);		
		
		sender.send(paramMap);		
		return true;
	}

}
