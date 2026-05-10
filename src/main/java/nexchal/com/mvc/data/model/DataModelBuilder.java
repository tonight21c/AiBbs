package nexchal.com.mvc.data.model;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;

import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.DataProcess;

/**
 * 
 * @author tonig
 *
 */
public class DataModelBuilder extends DataProcess
{		
	
	private static final Logger logger = LoggerFactory.getLogger(DataModelBuilder.class);	

	/**
	 * 
	 * @param controller
	 */
	public DataModelBuilder(CntlrCom controller)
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
	public DataModelBuilder(CntlrCom controller, String indexParamName, String pageSizeKey, String pageUnitKey)
	{
		super(controller, indexParamName, pageSizeKey, pageUnitKey);		
	}

	/**
	 * 
	 * @param paramMap
	 * @return
	 * @throws Exception
	 */
	public ModelMap build(Map<String, Object> paramMap) throws Exception
	{
		logger.info( this.getClass() + "::getData run");
		
		
		ModelMap model = new ModelMap();
		
		SimpleDataModelBuilder builder1 = new SimpleDataModelBuilder(controller, getIndexParamName(), getPageSizeKey(), getPageUnitKey());
		ModelMap model1 = builder1.build(paramMap);
		
		model.mergeAttributes(model1);
		
		MapperDataModelBuilder builder2 = new MapperDataModelBuilder(controller, getIndexParamName(), getPageSizeKey(), getPageUnitKey());
		ModelMap model2 = builder2.build(paramMap);
		
		model.mergeAttributes(model2);
		
		return model;		
	}
}
