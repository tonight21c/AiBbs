package nexchal.com.mvc.data.ajax;

import java.util.Map;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;

import nexchal.com.ajax.vo.AjaxResult;
import nexchal.com.api.DtlJsonServletWriter;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.DataProcess;
import nexchal.com.mvc.data.model.DataModelBuilder;

public class DataSender extends DataProcess
{
	private static final Logger logger = LoggerFactory.getLogger(DataSender.class);
	
	/**
	 * 
	 * @param controller
	 */
	public DataSender(CntlrCom controller)
	{
		super(controller);
	
	}
	
	/**
	 * 
	 * @param controller
	 * @param indexParamName
	 * @param pageSizeKey
	 * @param pageUnitKey
	 */
	public DataSender(CntlrCom controller, String indexParamName, String pageSizeKey, String pageUnitKey)
	{
		super(controller, indexParamName, pageSizeKey, pageUnitKey);		
	}
	
	/**
	 * url과 sqlmapperid 매칭되는 리스트를 가져와서 
	 * @param model
	 * @param paramMap
	 * @throws Exception
	 */
	public void send(Map<String, Object> paramMap) throws Exception
	{
		logger.info( this.getClass() + "::send run");
		DataModelBuilder facade = new DataModelBuilder(controller, getIndexParamName(), getPageSizeKey(), getPageUnitKey());
		ModelMap data = facade.build(paramMap);
		
		// 쿼리 데이터 
		AjaxResult result = new AjaxResult(true, data, paramMap);		
		
		DtlJsonServletWriter dtlWriter = new DtlJsonServletWriter();
		HttpServletResponse response = controller.getResponse();
		dtlWriter.write(result, response);
		
		logger.info( this.getClass() + "::send end");
	}

	

}
