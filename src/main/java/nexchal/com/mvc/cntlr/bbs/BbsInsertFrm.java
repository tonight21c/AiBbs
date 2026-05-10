package nexchal.com.mvc.cntlr.bbs;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.ui.ModelMap;

import nexchal.com.bbs.BbsInfo;
import nexchal.com.bbs.BbsInfoBuilder;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.data.DataListBuilder;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;
import nexchal.com.mvc.model.info.DataLstBuilderConnectedWithUrl;
import nexchal.com.mvc.model.info.DataToModelPutter;
import nexchal.com.mvc.view.CtrlrVwGroupFac;
import nexchal.com.var.MetaDataConf;


/**
 * 
 * @author tonig
 *
 */
public class BbsInsertFrm extends CntlrUISet
{
	/**
	 * 
	 * @param request
	 * @param response
	 * @param dao
	 * @throws Exception
	 */
	public BbsInsertFrm(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		super(request, response, dao);
		// TODO Auto-generated constructor stub
	}
	
	public BbsInsertFrm(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
		// TODO Auto-generated constructor stub
	}

	/**
	 * 
	 */
	public String action(ModelMap model) throws Exception
	{
		
		BbsInfoBuilder builder = new BbsInfoBuilder(this);		
		BbsInfo bbsInfo = builder.build();		
		model.addAttribute(MetaDataConf.BBS_INFO_KEY_NAME, bbsInfo);
		
		QueryMetaDataConnectedWithUrl meta = new QueryMetaDataConnectedWithUrl(MetaDataConf.VW_META_URL_DATA_MODIFY_INPUT_M, 
				SqlComConst.URL, MetaDataConf.INPUT_ORD, MetaDataConf.INS_FRM_INFO_NAME);
		
		// url 과 관련 된 데이터를 가져와서 modelMap 에 밀어 넣는다.
		DataListBuilder frmLstBuilder = new DataLstBuilderConnectedWithUrl(this, meta);		
		DataToModelPutter facade = new DataToModelPutter(frmLstBuilder);

		facade.put(model);
		
		
		return new CtrlrVwGroupFac(this, false).buildLayout(model);
	}

}
