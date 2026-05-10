package nexchal.com.auth.login;

import egovframework.com.cmm.LoginVO;
import egovframework.com.cmm.util.EgovFileScrty;
import nexchal.com.dao.NcAbstractDAO;

/**
 * 비밀번호 초기화 모듈
 * @author tonig
 */
public class PWInitializer 
{
	private NcAbstractDAO dao;	
	private String sqlId;
	
	/**
	 * 
	 * @param dao DAO 객체
	 * @param sqlId sqlId - 
	 */
	public PWInitializer(NcAbstractDAO dao, String sqlId)
	{
		this.dao = dao;		
		this.sqlId = sqlId;
		// TODO Auto-generated constructor stub
	}

	/**
	 * 아이디 패스워드를 활용하여 로그인 처리 한다.
	 * @param 아이디와 패스워드를 받는다.
	 * 	
	 */
	public void initPassword(LoginVO vo) throws Exception
	{

		// 1. 입력한 비밀번호를 암호화한다.
		String enpassword = EgovFileScrty.encryptPassword("1234", vo.getUserId());
		vo.setPassword(enpassword);

		// 2. 아이디와 암호화된 비밀번호가 DB와 일치하는지 확인한다.
		dao.update(sqlId, vo);	
	}

}
