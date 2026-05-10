package nexchal.com.mvc.cntlr;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.url.RefererSaver;

import nexchal.com.var.NcPropertyService;


public abstract class CntlrCom
{
	protected NcAbstractDAO dao;
	protected HttpServletResponse response;
	protected HttpServletRequest request;
	protected String url;

	protected NcPropertyService propertiesService;	

	public CntlrCom(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		this.request = request;
		this.response = response;		
		this.dao = dao;
	}
	
	public CntlrCom(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		this.request = request;
		this.response = response;		
		this.dao = dao;
		this.url = url;
	}

	/**
	 * 이동할 url을 가져온다.
	 * 
	 * @param request
	 */
	public void saveTempReferer(String refererName)
	{
		RefererSaver saver = new RefererSaver(getRequest(), refererName);
		saver.saveTempReferer();
	}

	/**
	 * 이동할 url을 가져온다.
	 * 
	 * @param request
	 */
	public String loadTempReferer(String refererName)
	{
		RefererSaver saver = new RefererSaver(getRequest(), refererName);
		return saver.loadTempReferer();
	}
	
	/**
	 * sql mapper 를 활용하여 단일 데이터를 가져와 modelmap에 투입
	 * 
	 * @param model
	 * @param vo
	 * @throws Exception
	 */
	public abstract Object action(ModelMap model) throws Exception;
	
	public abstract Object action(ModelMap model, Map<String, Object> paramMap) throws Exception;
	
	
	protected abstract Object doConcrete(ModelMap model, Map<String,Object> paramMap) throws Exception;
	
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
