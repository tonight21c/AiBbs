package nexchal.com.auth.login;

import egovframework.com.cmm.LoginVO;
import nexchal.com.dao.NcAbstractDAO;

/**
 * template Method 패턴을 활용한 추상 클래스이다.
 * 하위 클래스는 무조건 상속을 받게 된다.
 * @author tonig
 */
public abstract class Authenticator
{
	private NcAbstractDAO dao;
	private LoginVO loginVO;
	
	/**
	 * dao 객체를 받아서 객체를 생성한다.
	 * @param dao
	 */
	public Authenticator(NcAbstractDAO dao)
	{
		this.dao = dao;
	}
	
	/**
	 * 
	 * @param args
	 * @return
	 */
	public abstract <T> T getMemberByLogin(LoginVO vo) throws Exception;
	
	/**
	 * 로그인 여부를 체크한다.
	 * @param args
	 * @return
	 */
	public boolean isAuthenticated(LoginVO vo) throws Exception
	{
		return getMemberByLogin(vo) == null;
	}

	protected NcAbstractDAO getDao()
	{
		return dao;
	}

	public LoginVO getLoginVO()
	{
		return loginVO;
	}

	protected void setLoginVO(LoginVO loginVO)
	{
		this.loginVO = loginVO;
	}
}
