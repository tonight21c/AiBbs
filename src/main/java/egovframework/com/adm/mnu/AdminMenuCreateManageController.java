package egovframework.com.adm.mnu;

import nexchal.com.util.MassiveParamMapToListTransformer;

import nexchal.com.util.cache.CacheSetEvictor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Map;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


/**
 * 메뉴목록 관리및 메뉴생성, 사이트맵 생성을 처리하는 비즈니스 구현 클래스
 *
 * @author 개발환경 개발팀 이용
 * @since 2009.06.01
 * @version 1.0
 * @see
 * 
 *      <pre>
 * &lt;&lt; 개정이력(Modification Information) &gt;&gt;
 *
 *   수정일      수정자           수정내용
 *  -------    --------    ---------------------------
 *   2009.03.20  이  용          최초 생성
 * 	 2011.07.29	 서준식          사이트맵 저장경로 수정
 *   2011.08.31  JJY            경량환경 템플릿 커스터마이징버전 생성
 *
 *      </pre>
 */

@Controller
public class AdminMenuCreateManageController extends egovframework.com.cmm.BizinfoContext
{
	
	private static final Logger logger = LoggerFactory.getLogger(AdminMenuCreateManageController.class);
	
	/**
	 * 메뉴생성관리에서 체크된 메뉴 업데이트 처리
	 * @param paramMap
	 * @param request
	 * @param response
	 * @param model
	 * @throws Exception
	 */
	@RequestMapping(value = "/adm/com/grid/modify/mnu/mcm")
	public void ajaxUpdate(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		logger.info("paramMap:" + paramMap);
		
		MassiveParamMapToListTransformer trasnformer = new MassiveParamMapToListTransformer(request, "uuid", "_");
		
		List<Map<String,Object>> menuNoLst = trasnformer.transform();
		
		paramMap.put("menuNoLst", menuNoLst);
		
		logger.info("paramMap:"+ paramMap);
		
		dao.update("menuManageDAO.addMenuCreat", paramMap);		
		dao.update("menuManageDAO.deleteMenuCreat", paramMap);
		
		// 메뉴 관련 캐시 업데이트
		
		CacheSetEvictor.evictMenuCacheSet(cacheEvictor);
	}
	

}
