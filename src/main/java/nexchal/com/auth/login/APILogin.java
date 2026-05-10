package nexchal.com.auth.login;

import egovframework.com.cmm.LoginVO;
import nexchal.com.dao.NcAbstractDAO;

public class APILogin extends Authenticator
{

	public APILogin(NcAbstractDAO dao)
	{
		super(dao);
		// TODO Auto-generated constructor stub
	}

	@Override
	public <T> T getMemberByLogin(LoginVO vo)
	{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean isAuthenticated(LoginVO vo)
	{
		// TODO Auto-generated method stub
		return false;
	}


}
