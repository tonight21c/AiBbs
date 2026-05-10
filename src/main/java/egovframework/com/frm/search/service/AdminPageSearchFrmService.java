package egovframework.com.frm.search.service;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.frm.DataModifyFrmFacade;
import nexchal.com.mvc.cntlr.model.SqlMapData;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.var.UrlConstant;

/**
 * 
 * @author tonig
 *
 */
@Service("adminPageSearchFrmService")
public class AdminPageSearchFrmService extends BizinfoContext
{
	
	private static final Logger logger = LoggerFactory.getLogger(AdminPageSearchFrmService.class);
	
	
	@Cacheable(value="AdminPageSearchFrm", key = "{#paramMap}")
	public ModelMap selectAdminSearchInputLst(Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response) throws Exception
	{		
		logger.info("paramMap : " + paramMap);
		logger.info("selectAdminSearchInputLst called");
		SqlMapData nc = new SqlMapData(request, response, dao, UrlConstant.BUILD_SEARCH_FRM);		

		return nc.getModelMap(paramMap);
	}
	

	
	
}
