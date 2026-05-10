package nexchal.com.mvc.cntlr.toast.cud;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrUISet;
import nexchal.com.mvc.data.cud.DelDataProcess;
import nexchal.com.mvc.data.cud.DeleteProcessWithMappper;
import nexchal.com.util.MassiveParamMapToListTransformer;
import nexchal.com.var.MetaDataConf;

public class ToastDeleteData extends CntlrUISet
{
	private static final Logger logger = LoggerFactory.getLogger(ToastDeleteData.class);
	
	public ToastDeleteData(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao) throws Exception
	{
		// TODO Auto-generated constructor stub
		super(request, response, dao);
	}
	
	public ToastDeleteData(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String url) throws Exception
	{
		super(request, response, dao, url);
	}

	/**
	 * 
	 */
	public Boolean action(ModelMap model) throws Exception
	{
		// TODO Auto-generated method stub
//		Map<String, Object> paramMap = new MassiveParamMapTransformer(getRequest(), false).transform();
		DelDataProcess facade = new DelDataProcess(this);		
		
		MassiveParamMapToListTransformer transformer = new MassiveParamMapToListTransformer(getRequest(), MetaDataConf.UUID, "_");
		List<Map<String, Object>> paramLst = transformer.transform();
		
		logger.info("paramLst : " +paramLst);
		
		facade.deleteData(paramLst);
		
		
		DeleteProcessWithMappper mapper = new DeleteProcessWithMappper(this);
		mapper.deleteData(paramLst);
		
		return true;
	}
}
