package nexchal.com.mvc.cntlr.toast;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.ui.ModelMap;

import egovframework.com.toast.grid.dao.ToastGridInfoService;
import nexchal.com.context.BeanFinder;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;
import nexchal.com.mvc.model.info.DataLstBuilderConnectedWithUrl;
import nexchal.com.mvc.model.info.DataToModelPutter;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.var.MetaDataConf;

public class GridInfoToModel extends CntlrUISet
{
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public GridInfoToModel(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
		// TODO Auto-generated constructor stub
	}
	
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public GridInfoToModel(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
		// TODO Auto-generated constructor stub
	}

	/**
	 * 
	 * @param model
	 */
	@Override
	public Boolean action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
		addGridInfoToModel(model);
		return true;
	}
	
	/**
	 * 
	 * @param model
	 * @throws Exception
	 */
	private void addGridInfoToModel(ModelMap model) throws Exception
	{
		// 실행할 쿼리의 정보를 담는 객체	
		
		String url = UrlExtractor.getInstance().getUrl(request, false);
		// 생성자를 통하여 url 값 지정하였으면 url 값을 지정한다.
		if(this.url != null) url = this.url;
		
		Map<String,Object> paramMap = new LinkedHashMap<String, Object>();
		
		paramMap.put(MetaDataConf.URL_KEY.toLowerCase(), url);
		
		String tbMetaUrlToastGridInfoMSq = request.getParameter("tbMetaUrlToastGridInfoMSq");
		if(tbMetaUrlToastGridInfoMSq != null && !"".equals(tbMetaUrlToastGridInfoMSq))
		{
			paramMap.put("tbMetaUrlToastGridInfoMSq", tbMetaUrlToastGridInfoMSq);
		}
		
		ToastGridInfoService service = (ToastGridInfoService)BeanFinder.getBean(request, MetaDataConf.ToastGridInfoService);
		
		System.out.println(paramMap+"");
		
		List<Map<String,Object>> gridInfoLst = service.gridInfoLst(paramMap);
		
		model.addAttribute(MetaDataConf.TOAST_GRID_INFO_LST_NAME, gridInfoLst);
		
//		DataLstBuilderConnectedWithUrl builder = new DataLstBuilderConnectedWithUrl(this,meta);
				
//		DataToModelPutter facade = new DataToModelPutter(builder);
//		facade.put(model);
	}

}
