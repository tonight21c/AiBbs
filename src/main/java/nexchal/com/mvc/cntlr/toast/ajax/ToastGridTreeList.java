package nexchal.com.mvc.cntlr.toast.ajax;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;



import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.toastui.ajax.AjaxGridDataSender;
import nexchal.com.mvc.toastui.ajax.AjaxGridTreeSender;
import nexchal.com.toast.grid.vo.ToastGridData;
import nexchal.com.toast.grid.vo.ToastGridResult;
import nexchal.com.tree.TreeBuilder;
import nexchal.com.tree.TreeNode;
import nexchal.com.util.RequestParamMapbuilder;
import nexchal.com.var.ToastUIVars;

public class ToastGridTreeList extends CntlrUISet
{
	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 */
	public ToastGridTreeList(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub

		super(request, response, dao);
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
		AjaxGridTreeSender facade = new AjaxGridTreeSender(this);				
		facade.send(paramMap);
		return true;
	}

}
