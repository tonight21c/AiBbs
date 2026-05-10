package egovframework.com.cmm;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.util.cache.CacheEvictor;

public abstract class BizinfoContext
{
	@Resource(name = "AiBbsDAO")
	protected NcAbstractDAO dao;
	
	@Autowired
	protected CacheEvictor cacheEvictor;
	
	@Autowired
    protected EgovMessageSource egovMessageSource;
	
	public NcAbstractDAO getDao()
	{
		return dao;
	}
}
