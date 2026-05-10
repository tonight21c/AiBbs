package nexchal.com.bbs;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.servlet.HandlerMapping;

import nexchal.com.bbs.vo.BbsExtraField;
import nexchal.com.bbs.vo.BbsMasterOptnVO;
import nexchal.com.bbs.vo.BbsMasterVO;
import nexchal.com.bbs.vo.BbsUseVO;
import nexchal.com.context.BeanFinder;

import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.util.PathVarValueExtractor;


public class BbsInfoBuilder
{
	private final CntlrCom controller;
	
	private static final String PARAM_BBS_ID = "bbsId";
	private BbsInfoDAO bbsInfoDAO;	
	
	public BbsInfoBuilder(CntlrCom controller)
	{
		this.controller = controller;
		this.bbsInfoDAO = (BbsInfoDAO)BeanFinder.getBean(controller.getRequest(), "bbsInfoDAO");
	}
	
	/**
	 * 각 데이터별로 통합하는 BbsINfo 객체를 만들어서 넘겨준다.
	 * bbsId를 활용하여 밀어 넣는다.
	 * @return
	 */
	public BbsInfo build()
	{
		HttpServletRequest request = controller.getRequest();
		
		String bbsId = request.getParameter(PARAM_BBS_ID);
		
		// query string 이 아닌 pathVar 로 진행 한다면, PathVar을 뽑아본다.
		if(bbsId == null || "".equals(bbsId)) bbsId = PathVarValueExtractor.getPathVarValue(request, PARAM_BBS_ID);		
		// default로 설정한다.
		if(bbsId == null || "".equals(bbsId)) bbsId = "BBSMSTR_BBBBBBBBBBBB";
		
//		NcAbstractDAO dao = controller.getDao();
		
		Map<String,Object> params = new LinkedHashMap<String, Object>();		
		params.put("bbsId" , bbsId);
		
		// 각 데이터별로 통합하는 BbsINfo 객체를 만들어서 넘겨준다.
		BbsMasterVO bbsMasterVO = bbsInfoDAO.selectBbsMasterVO(params);
		BbsMasterOptnVO bbsMasterOptnVO = bbsInfoDAO.selectBbsMasterOptnVO(params);
		BbsUseVO bbsUseVO = bbsInfoDAO.selectBbsUseVO(params);
		
		List<BbsExtraField> bbsExtraFieldLst  = bbsInfoDAO.selectBbsExtraFieldLst(params);
		
		
		
		
		BbsInfo info = new BbsInfo(bbsExtraFieldLst, bbsMasterOptnVO, bbsMasterVO, bbsUseVO);
		
		return info;
	}
}
