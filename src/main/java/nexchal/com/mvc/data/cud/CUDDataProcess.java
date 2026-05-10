package nexchal.com.mvc.data.cud;

import java.util.LinkedList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;


import nexchal.com.context.BeanFinder;
import nexchal.com.context.BeanNames;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.meta.vo.TblCudVO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.servlet.UrlExtractor;
import nexchal.com.util.cache.CacheStorage;
import nexchal.com.var.MetaDataConf;

/**
 * tblCud 데이터를 
 * @author tonig
 *
 */
public abstract class CUDDataProcess
{
	private List<CommandProps> propsLst;
	
	private static String CACHED_MASTER_OBJ_NAME = "TblCudM";
	private static String CACHED_DETAIL_OBJ_NAME = "TblCudD";	
	
	private CntlrCom controller;
	
	protected CUDDataProcess(CntlrCom controller)
	{
		this.controller = controller;
	}

	protected void setTblCud(String cudGb)
	{

		HttpServletRequest request = controller.getRequest();

		String url = controller.getUrl();
		
		if(url == null || "".equals(url)) url = UrlExtractor.getInstance().getUrl(request, false);
		
		NcAbstractDAO dao = controller.getDao();

		TblCudVO cudinfo = new TblCudVO();

		cudinfo.setUrl(url);
		cudinfo.setCudGb(cudGb);
		
		// cacheStorage
		CacheStorage cacheStorage = (CacheStorage)BeanFinder.getBean(request, BeanNames.CACHE_STORAGE) ;
		
		//캐시된 객체가 없을 시 
		
		List<TblCudVO> cudLst = dao.selectCachedList(cacheStorage, CACHED_MASTER_OBJ_NAME, MetaDataConf.SELECT_URL_CUD_ID, cudinfo);

		propsLst = new LinkedList<CommandProps>();

		for (TblCudVO vo : cudLst)
		{
			List<TblCudVO> columnLst = dao.selectCachedList(cacheStorage, CACHED_DETAIL_OBJ_NAME,MetaDataConf.SELECT_URL_CUD_DETAIL_ID, vo);

			CommandProps props = new CommandProps().setTblName(vo.getTableName()).setCudInfoLst(columnLst).setRequest(request);

			propsLst.add(props);
		}		
	}
	
	protected CntlrCom getConCntlrCom()
	{
		return controller;
	}
	
	protected List<CommandProps> getPropsLst()
	{
		return propsLst;
	}

}
