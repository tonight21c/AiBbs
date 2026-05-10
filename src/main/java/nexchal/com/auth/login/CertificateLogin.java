package nexchal.com.auth.login;

import egovframework.com.cmm.LoginVO;
import nexchal.com.dao.NcAbstractDAO;

public class CertificateLogin extends Authenticator
{

	public CertificateLogin(NcAbstractDAO dao)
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

}
