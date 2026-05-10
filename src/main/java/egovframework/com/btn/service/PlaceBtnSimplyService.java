package egovframework.com.btn.service;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.model.SqlMapData;
/**
 * 
 * @author tonig
 *
 */
@Repository("placeBtnSimplyService")
public class PlaceBtnSimplyService extends BizinfoContext
{
	
	private static final Logger logger = LoggerFactory.getLogger(PlaceBtnSimplyService.class);
	
	/**
	 * 
	 * @param paramMap
	 * @param request
	 * @param response
	 * @return
	 * @throws Exception
	 */
	@Cacheable(value="PlaceBtnSimply", key = "{#paramMap}")	
	public ModelMap selectBtnLst(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response) throws Exception
	{
		logger.info("paramMap : " + paramMap);
		logger.info("selectBtnLst called");
		SqlMapData nc = new SqlMapData(request, response, dao, "/btn/place/simply");		

		return nc.getModelMap(paramMap);
	}

	
	
}
