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
import nexchal.com.mvc.cntlr.frm.UpdateFrm;
import nexchal.com.mvc.cntlr.model.SqlMapPagingDataLst;
import nexchal.com.mvc.view.CtrlrVwGroupFac;
import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 *
 */
public class BbsWriteFrmCntlr extends CntlrUISet
{

	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public BbsWriteFrmCntlr(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
	}
	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public BbsWriteFrmCntlr(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao, url);
	}

	/**
	 * URL 에 대응되는 jsp 경로를 가져오거나 게시판 정보를 밀어 넣는다.
	 * 게시물도 밀어 넣는다.
	 * @param model
	 * @return
	 * @throws Exception
	 */
	public Object action(ModelMap model) throws Exception
	{
		
		BbsInfoBuilder builder = new BbsInfoBuilder(this);		
		BbsInfo bbsInfo = builder.build();		
		model.addAttribute(MetaDataConf.BBS_INFO_KEY_NAME, bbsInfo);
		
		SqlMapPagingDataLst bbsDataLst = new SqlMapPagingDataLst(request, response, dao, url);
		bbsDataLst.action(model);
		
		CntlrCom nc1 = new UpdateFrm(request, response, dao, url);
		
		return nc1.action(model);
	}


}
