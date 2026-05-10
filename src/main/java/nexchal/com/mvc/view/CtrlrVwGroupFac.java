package nexchal.com.mvc.view;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.ModelMap;

import nexchal.com.context.BeanFinder;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.SelectCommand;
import nexchal.com.dao.meta.vo.ParamKey;
import nexchal.com.menu.MenuMap;
import nexchal.com.menu.MenuService;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.meta.UrlParamMapSetter;
import nexchal.com.mvc.model.CtrlModConfig;
import nexchal.com.var.MetaDataConf;

public class CtrlrVwGroupFac implements CtrlrVwFac
{
	private final CntlrCom controller;
	private final boolean bQueryString;
	private final boolean menuRelated;
	
	//캐싱하기 위한 service 로 변환
	private static VwGroupService vwGroupService;
	private MenuService menuService;

	public CtrlrVwGroupFac(final CntlrCom controller, final boolean bQueryString)
	{
		this.controller = controller;
		this.bQueryString = bQueryString;
		this.menuRelated = true;
		
		if(vwGroupService == null)
			vwGroupService = (VwGroupService) BeanFinder.getBean(controller.getRequest(), "vwGroupService");
		menuService = new MenuService(controller.getRequest(), controller.getDao());
	}
	
	public CtrlrVwGroupFac(final CntlrCom controller, final boolean bQueryString, final boolean menuRelated)
	{
		this.controller = controller;
		this.bQueryString = bQueryString;
		this.menuRelated = menuRelated;
		
		if(vwGroupService == null)
			vwGroupService = (VwGroupService) BeanFinder.getBean(controller.getRequest(), "vwGroupService");
		menuService = new MenuService(controller.getRequest(), controller.getDao());
	}

	/**
	 * @vw_group 을 활용하여 레이아웃에 해당되는 데이터를 SQL로 불러내어 model 에 집어 넣는다.
	 * jsp에서 model 에 저장되어 잇는 데이터를 활용하여 화면을 구성한다.
	 */
	public <T> T buildLayout(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
		
		HttpServletRequest request = controller.getRequest();// request 를 가져온다.
		Map<String, Object> paramMap = new LinkedHashMap<String, Object>();

		String url = controller.getUrl();
		
		UrlParamMapSetter setter = new UrlParamMapSetter(request, bQueryString, url); // request 객체를 활용하여 url 가져와서 밀어 넣는 역할
		setter.putUrlValue(paramMap, CtrlModConfig.URL_KEY);		
		
		List<ParamKey> columnLstSelectParamKey = new ArrayList<ParamKey>();

		ParamKey paramKey = new ParamKey(MetaDataConf.URL_KEY, "=", MetaDataConf.URL_KEY, "");
		columnLstSelectParamKey.add(paramKey);

//		NcAbstractDAO dao = controller.getDao();		
//		Map<String, Object> data = dao.selectOne(MetaDataConf.SELECT_VIEW_INFO_ID, paramMap);
		
		CommandProps props = new CommandProps()
				.setParamMap(paramMap)
				.setTblName(MetaDataConf.VIEW_INFO)
				.setParamKeyLst(columnLstSelectParamKey);
		
		
		
		Map<String, T> data = vwGroupService.selectViewData(props);		

		if (data == null) throw new Exception("No view Info available");
		
		if(menuRelated)
		{
			String menuNo = menuService.getMenuNo(request);
			List<MenuMap> locationMenuLst = menuService.getLocationMenuLst(menuNo);
			Object menuNm = null;
			
			// 메뉴의 위치 리스트를 순환하면서 메뉴명을 추출한다
			for(MenuMap tmpMenu : locationMenuLst)
			{
				String tmpMenuNo = tmpMenu.getId();
				if(tmpMenuNo!= null && tmpMenuNo.equals(menuNo))
				{
					menuNm = tmpMenu.get(MetaDataConf.MENU_NM);
				}
			}
			
			// 메뉴번호와, 메뉴 위치를 뷰에 전달한다.		
			model.addAttribute(MetaDataConf.MENU_NO, menuNo);
			model.addAttribute(MetaDataConf.LOCATION_MENU_LST, locationMenuLst);
			model.addAttribute(MetaDataConf.MENU_NM, menuNm);
		}
		
		model.mergeAttributes(data);
		return data.get("layout_jsp_path");
	}

}
