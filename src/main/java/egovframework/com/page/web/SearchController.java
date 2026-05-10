package egovframework.com.page.web;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.ajax.SimpleJsonDataSender;
import nexchal.com.mvc.cntlr.model.SqlMapData;
import nexchal.com.mvc.cntlr.model.SqlMapPagingDataLst;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.mvc.cntlr.simple.SimpleCntlrNotMenuRelated;

@Controller
public class SearchController extends BizinfoContext
{
	@RequestMapping(value = "/search")
	public String search(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		SqlMapPagingDataLst dataFacade = new SqlMapPagingDataLst(request, response, dao);
		dataFacade.action(model,paramMap);	
		
		SimpleCntlrNotMenuRelated facade = new SimpleCntlrNotMenuRelated(request, response, dao);
		return facade.action(model);
	}
}
