package nexchal.com.service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import egovframework.com.cmm.service.EgovProperties;
import nexchal.com.context.BeanFinder;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.var.NcPropertyService;

public abstract class AbstractService 
{
	protected HttpServletRequest request;	
	protected HttpServletResponse response;
	protected NcAbstractDAO dao;
	
	/**
	 * daoBean의 이름을 지정하지 않을 경우 DbmsBiz.daoBeanName 을 확인 할 것
	 * @param request
	 */
	public AbstractService(HttpServletRequest request)
	{
		// nexchal.properties 에서 확인할 것
		this.request = request;
	}
	
	public AbstractService(HttpServletRequest request, NcAbstractDAO dao)
	{
		// nexchal.properties 에서 확인할 것
		this.request = request;
		this.dao = dao;
	}
	
	public AbstractService(HttpServletRequest request, NcAbstractDAO dao, HttpServletResponse response)
	{
		this.request = request;		
		this.dao = dao;
		this.response = response;
	}
}
