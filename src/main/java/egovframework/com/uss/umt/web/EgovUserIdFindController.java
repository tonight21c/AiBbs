package egovframework.com.uss.umt.web;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.auth.login.IDPWLogin;
import nexchal.com.mvc.cntlr.model.SqlMapData;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.var.UrlConstant;


@Controller
public class EgovUserIdFindController extends BizinfoContext
{
	/**
	 * 아이디를 찾아 결과 화면을 표출한다.
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	// url - /auth/find/id
	@RequestMapping(value = UrlConstant.FIND_USER_ID, method = RequestMethod.POST)
	public Object findUserId(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		
		SqlMapData nc = new SqlMapData(request, response, dao); 
		nc.action(model); // 토스트 그리들 컬럼을 밀어 넣는다. 설정은 db 에서 설정 되어 있다.
		
		SimpleCntlr simple = new SimpleCntlr(request, response, dao);
		
		return simple.action(model);
	}
}
