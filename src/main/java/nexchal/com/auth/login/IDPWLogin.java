package nexchal.com.auth.login;

import egovframework.com.cmm.LoginVO;
import egovframework.com.cmm.util.EgovFileScrty;
import nexchal.com.dao.NcAbstractDAO;

public class IDPWLogin extends Authenticator
{

	private String sqlId;
	
	public IDPWLogin(NcAbstractDAO dao, String sqlId)
	{
		super(dao);
		
		this.sqlId = sqlId;
		// TODO Auto-generated constructor stub
	}

	/**
	 * 아이디 패스워드를 활용하여 로그인 처리 한다.
	 * @param 아이디와 패스워드를 받는다.
	 * 	
	 */
	public LoginVO getMemberByLogin(LoginVO vo) throws Exception
	{

		// 1. 입력한 비밀번호를 암호화한다.
		String enpassword = EgovFileScrty.encryptPassword(vo.getPassword(), vo.getId());
		vo.setPassword(enpassword);

		// 2. 아이디와 암호화된 비밀번호가 DB와 일치하는지 확인한다.
		LoginVO loginVO = getDao().selectOne(sqlId, vo);

		// 3. 결과를 리턴한다.
		if (loginVO != null && !loginVO.getId().equals("") && !loginVO.getPassword().equals("")) // 입력한 정보가 유효할 경우
		{
			return loginVO;
		} 
		else
		{
			loginVO = null;
		}
		
		setLoginVO(loginVO);

		return loginVO;
	}

}
