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

/**
 * @author david 
 */
public class PagingListJsonSender extends CntlrCom
{
	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 */
	public PagingListJsonSender(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
	}
	
	
	
	/**
	 * 
	 */
	@Override
	public Boolean action(ModelMap model) throws Exception
	{
			
		Map<String, Object> paramMap = (new RequestParamMapbuilder(request)).build();		
		return doConcrete(model, paramMap);
	}



	/**
	 * @model modelMap
	 * @paramMap 파라미터를 담은 맵 객체
	 */
	@Override
	public Boolean action(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		return doConcrete(model, paramMap);
	}
	
	/**
	 * 
	 */
	@Override
	protected Boolean doConcrete(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		// TODO Auto-generated method stub
		DataSender sender = new DataSender(this, MetaDataConf.PAGE_INDEX, null, null);		
		
		sender.send(paramMap);
		return true;
	}
}
