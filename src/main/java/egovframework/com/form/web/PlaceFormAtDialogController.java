package egovframework.com.form.web;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.frm.DataModifyFrmFacade;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;
import nexchal.com.var.UrlConstant;

/**
 * 
 * @author tonig
 *
 */
@Controller
public class PlaceFormAtDialogController extends BizinfoContext
{
	
	private static final Logger logger = LoggerFactory.getLogger(PlaceFormAtDialogController.class);
	
	
	
	/**
	 * 토스트 그리드의 정보 순번을 활용하여 토스트 그리드 컬럼을 가져온다.
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @return
	 * @throws Exception
	 */
	@RequestMapping(value = UrlConstant.FORM_PLACE_DIALOG)
	public String buildFrm(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{		
		DataModifyFrmFacade facade = new DataModifyFrmFacade(request, response, dao);		
		facade.action(model, paramMap);
		
		SimpleCntlrNotMenuRelated simple = new SimpleCntlrNotMenuRelated(request, response, dao, UrlConstant.FORM_PLACE_DIALOG);
		
		return simple.action(model);
	}

	
	
}
