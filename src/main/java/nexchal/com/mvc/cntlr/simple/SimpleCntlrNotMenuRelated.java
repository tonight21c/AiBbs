package nexchal.com.mvc.cntlr.simple;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.view.CtrlrVwGroupFac;

public class SimpleCntlrNotMenuRelated extends CntlrUISet
{

	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 */
	public SimpleCntlrNotMenuRelated(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
	}
	
	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 */
	public SimpleCntlrNotMenuRelated(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao, url);
	}

	/**
	 * URL 에 대응되는 jsp 경로를 가져온다.
	 * 
	 * @param model
	 * @return
	 * @throws Exception
	 */
	public String action(ModelMap model) throws Exception
	{
		return new CtrlrVwGroupFac(this, true, false).buildLayout(model);
	}
}
