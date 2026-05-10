package nexchal.com.security;

import javax.annotation.Resource;
import egovframework.com.cmm.BizinfoContext;

public abstract class SecurityManageContext extends BizinfoContext
{
	@Resource(name="securedObjectConfigUpdater")
	private SecuredObjectConfigUpdater securedObjectConfigUpdater;
	
	public static final String SECURITY_SETTING_URI_CODE = "/sec";
	
	public boolean updateSecuredObjectConfigUpdate()
	{
		securedObjectConfigUpdater.update();
		return true;		
	}
}
