package nexchal.com.mvc.cntlr;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.ui.ModelMap;
import nexchal.com.dao.NcAbstractDAO;


public abstract class CntlrUISet extends CntlrCom
{
	public CntlrUISet(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		
		super(request, response, dao);
	}
	
	public CntlrUISet(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
	}

	
	/**
	 * sql mapper 를 활용하여 단일 데이터를 가져와 modelmap에 투입
	 * 
	 * @param model
	 * @param vo
	 * @throws Exception
	 */
	public abstract Object action(ModelMap model) throws Exception;
	
	public Object action(ModelMap model, Map<String, Object> paramMap) throws Exception
	{
		return null;		
	}
	
	protected Object doConcrete(ModelMap model, Map<String,Object> paramMap) throws Exception
	{
		return null;
	}
	
	public NcAbstractDAO getDao()
	{
		return dao;
	}

	public HttpServletResponse getResponse()
	{
		return response;
	}

	public HttpServletRequest getRequest()
	{
		return request;
	}

	public String getUrl()
	{
		return url;
	}

}
