package nexchal.com.mvc.cntlr.toast.ajax;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.toastui.ajax.AjaxGridDataSender;
import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.var.ToastUIVars;

public class ToastGridPagingList extends CntlrUISet
{
	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 */
	public ToastGridPagingList(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
	}
	
	public ToastGridPagingList(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
	}
	
	
	/**
	 * toast UI 용
	 * sql mapper 를 활용하여 데이터를 페이징으로 가져오고 modelmap에 투입
	 * @param model
	 * @param vo
	 * @throws Exception
	 */
	public Boolean action(ModelMap model) throws Exception
	{
		Map<String, Object> paramMap = (new RequestParamMapbuilder(request)).build();		
		AjaxGridDataSender facade = new AjaxGridDataSender(this, ToastUIVars.PAGE, null, ToastUIVars.PER_PAGE);				
		facade.send(paramMap);				
		
		return true;
	}

}
