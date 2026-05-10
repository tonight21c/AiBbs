package egovframework.com.uss.umt.web;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import egovframework.com.cmm.LoginVO;
import egovframework.com.cmm.util.EgovFileScrty;
import nexchal.com.util.JavaScript;
import nexchal.com.var.MetaDataConf;
import nexchal.com.var.UrlConstant;

@Controller
public class EgovUserManageController extends BizinfoContext
{
	
	
	/**
	 * 회원가입 처리
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.MEMBER_REGIST)
	public void regist(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		String password = (String)paramMap.get("password");
		String userId = (String)paramMap.get("userId");		
		 
		// 비밀번호 암호화
		String enpassword = EgovFileScrty.encryptPassword(password, userId);		
		
		paramMap.put("password", enpassword);		
		dao.insert(MetaDataConf.INSERT_USER_INFO_ID, paramMap);
		
		JavaScript script = JavaScript.messageAndUrl("가입되었습니다.", "/");
		
		script.execute(request,response);
	}
	
	/**
	 * 입력한 사용자아이디의 중복여부를 체크하여 사용가능여부를 확인*
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping("/uss/umt/cmm/update")
	public void update(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		LoginVO loginVO = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();
		
		String password = (String)paramMap.get("password");
		String userId = loginVO.getId();
		 
		// 비밀번호 암호화
		String enpassword = EgovFileScrty.encryptPassword(password, userId);		
		
		paramMap.put("password", enpassword);		
		dao.insert(MetaDataConf.UPDATE_USER_INFO_ID, paramMap);
		
		JavaScript script = JavaScript.messageAndUrl("변경되었습니다.", "/");
		
		script.execute(request,response);
	}

	/**
	 * 회원가입 화면
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
//	@RequestMapping("EgovMberSbscrbView.do")
//	public Object EgovMberSbscrbView(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
//	{
//		
//		CntlrCom nc2 = new InsertFrmInput(request, response, dao);
//		nc2.action(model);
//
//		return nc2.action(model).toString();
//	}
	
	/**
	 * 회원정보 수정 화면
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
//	@RequestMapping("/uss/umt/cmm/updateFrm.do")
//	public Object updateFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
//	{
//		
//		CntlrCom nc2 = new InsertFrmInput(request, response, dao);
//		nc2.action(model);
//
//		return nc2.action(model);
//	}
	
	/**
	 * 회원정보 수정 화면
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
//	@RequestMapping("/uss/umt/cmm/ajaxUpdateFrm.do")
//	public Object ajaxUpdateFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
//	{
//		
//		LoginVO loginObj = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();
//		
//		model.addAttribute("updYn", "Y");		
//		String uniqId = loginObj.getUniqId();
//		
//		paramMap.put("esntlId", uniqId);
//		
//		// 고유키를 활용하여 사용자 정보를 불러와 modelMap 밀어 넣는다.
//		
//		SqlMapData dataFacade = new SqlMapData(request, response, dao);
//		dataFacade.action(model,paramMap);		
//		
//		SimpleCntlrNotMenuRelated facade = new SimpleCntlrNotMenuRelated(request, response, dao);
//		return facade.action(model);
//	}
	
	
	
	

	/**
	 * 입력한 사용자아이디의 중복여부를 체크하여 사용가능여부를 확인*
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
//	@RequestMapping("/uss/umt/cmm/EgovIdDplctCnfirm.do")
//	public void checkIdDplct(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
//	{
//		// 해당ID 가 존재 여부 확인하기 위하여 갯수 확인
//		int usedCnt = dao.selectOne("checkIdDplct_S", paramMap);
//		paramMap.put("usedCnt", usedCnt);
//
//		System.out.println("paramMap: " + paramMap);
//
//		// json writer 를 가져와서 json encoding 출력
//		MapJsonServletWriter dtlWriter = new MapJsonServletWriter();
//		dtlWriter.write(paramMap, response);
//	}

	
}
