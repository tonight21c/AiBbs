package nexchal.com.mvc.meta.locator;


import java.util.List;

import javax.servlet.http.HttpServletRequest;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.meta.vo.SelectTree;
import nexchal.com.mvc.meta.vo.SelectTreeDetail;
import nexchal.com.mvc.meta.vo.UrlVO;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.var.MetaDataConf;


public class UrlTblTreeListBuilder
{
	private final CntlrCom controller;	

	public UrlTblTreeListBuilder(final CntlrCom controller)
	{
		this.controller = controller;	
	}
	
	
	public List<SelectTreeDetail> build()
	{
		NcAbstractDAO dao = controller.getDao();
		HttpServletRequest request = controller.getRequest();
		
		String url = UrlExtractor.getInstance().getUrl(request, false);
		
		SelectTreeDetail detailVO = new SelectTreeDetail();
		detailVO.setUrl(url);
		
		
		return dao.selectList(MetaDataConf.SELECT_URL_SELECT_TREE_D_ID, detailVO);
	}
}
