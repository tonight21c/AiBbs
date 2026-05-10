package egovframework.com.uss.umt.web;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import egovframework.com.cmm.LoginVO;
import egovframework.com.cmm.util.EgovFileScrty;
import nexchal.com.auth.login.IDPWLogin;

import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.util.JavaScript;
import nexchal.com.var.MetaDataConf;
import nexchal.com.var.UrlConstant;

@Controller
public class EgovUserPasswordManageController extends BizinfoContext
{
	
//	@RequestMapping("findPasswordFrm.do")
//	public Object findPasswordFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
//	{
//
//		SimpleCntlr facade = new SimpleCntlr(request, response, dao);
//		return facade.action(model);
//	}
	
	@RequestMapping(value = UrlConstant.FIND_USER_PASSWORD_FORM, method = RequestMethod.POST)
	public void findPassword(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{

		int usedCnt = dao.selectOne("checkIdDplct_S", paramMap);
		paramMap.put("usedCnt", usedCnt);

		System.out.println("paramMap: " + paramMap);
		
		JavaScript script = JavaScript.messageAndUrl("이메일을 발송하였습니다.", "/");
		
		if(usedCnt == 0)
		{
			script = JavaScript.historybackAndMessage("아이디를 확인바랍니다.");
		}
		
		List<?> userInfoLst =  dao.selectList("userInfo.findEmailAdress", paramMap);
		
		if(userInfoLst == null || userInfoLst.size() == 0)
		{
			script = JavaScript.historybackAndMessage("이메일 주소를  확인바랍니다.");
		}
		else
		{
			//이메일 발송
		}
		
		script.execute(request, response);
	}

//	@RequestMapping("updatePasswordFrm.do")
//	public Object updatePasswordFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
//	{
//
//		SimpleCntlr facade = new SimpleCntlr(request, response, dao);
//		return facade.action(model);
//	}
	
	@RequestMapping(value = UrlConstant.FIND_USER_PASSWORD, method = RequestMethod.POST)
	public void update(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		// 해당ID 가 존재 여부 확인하기 위하여 갯수 확인		
		LoginVO loginVO = (LoginVO) EgovUserDetailsHelper.getAuthenticatedUser();
		String password = (String) paramMap.get("password");

		loginVO.setPassword(password);

		IDPWLogin auth = new IDPWLogin(dao, MetaDataConf.ACTION_LOGIN_ID);
		LoginVO vo = auth.getMemberByLogin(loginVO);

		JavaScript script = JavaScript.messageAndUrl("변경되었습니다.", "/");

		if (vo == null)
		{
			script = JavaScript.historybackAndMessage("패스워드를 확인바랍니다.");
		} else
		{
			// 신규 패스워드
			String newPassword = (String) paramMap.get("newPassword");
			String newEnpassword = EgovFileScrty.encryptPassword(newPassword, vo.getId());

			loginVO.setPassword(newEnpassword);

			dao.update("loginDAO.updatePassword", loginVO);
		}

		script.execute(request, response);
	}
}
