package egovframework.com.cmm;

import javax.servlet.http.HttpServletRequest;

import egovframework.com.props.BizinfoPropertyService;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.service.AbstractService;

public abstract class BizinfoService extends AbstractService
{

	public BizinfoService(HttpServletRequest request)
	{
		super(request);
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * DAO 객체를 불러온다. bizinfo용만
	 */
	public NcAbstractDAO getDao()
	{
		// TODO Auto-generated method stub
		BizinfoPropertyService props = BizinfoPropertyService.getInstance();		
		return props.getDao(request);
	}

}
