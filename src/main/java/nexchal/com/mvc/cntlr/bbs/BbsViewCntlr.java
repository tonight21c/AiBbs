package nexchal.com.mvc.cntlr.bbs;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;

import nexchal.com.bbs.BbsInfo;
import nexchal.com.bbs.BbsInfoBuilder;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.data.model.MapperDataModelBuilder;
import nexchal.com.mvc.view.CtrlrVwGroupFac;
import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.var.MetaDataConf;

public class BbsViewCntlr extends CntlrUISet
{

	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 */
	public BbsViewCntlr(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
	}
	
	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 */
	public BbsViewCntlr(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao, url);
	}

	/**
	 * URL 에 대응되는 jsp 경로를 가져오거나 게시판 정보를 밀어 넣는다.
	 * 
	 * @param model
	 * @return
	 * @throws Exception
	 */
	public String action(ModelMap model) throws Exception
	{
		// 게시판 제반 정보 밀어 넣는다. - 차후 정보를 활용해서 뷰를 다양하게 꾸밀 수 있는 기반 마련
		BbsInfoBuilder builder = new BbsInfoBuilder(this);		
		BbsInfo bbsInfo = builder.build();		
		model.addAttribute(MetaDataConf.BBS_INFO_KEY_NAME, bbsInfo);
		
		
		Map<String, Object> paramMap = new RequestParamMapbuilder(getRequest()).build();

		MapperDataModelBuilder facade1 = new MapperDataModelBuilder(this);
		ModelMap newModelMap = facade1.build(paramMap);
		
		model.mergeAttributes(newModelMap);
		
		
		// 쿼리 스트링 여부
		boolean bQueryString = false;
		
		return new CtrlrVwGroupFac(this, bQueryString).buildLayout(model);
	}

}
