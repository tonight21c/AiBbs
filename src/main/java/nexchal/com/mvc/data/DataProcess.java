package nexchal.com.mvc.data;

import nexchal.com.mvc.MvcProcess;
import nexchal.com.mvc.cntlr.CntlrCom;

/**
 * 
 * @author tonig
 *
 */
public abstract class DataProcess extends MvcProcess
{		
		
	
	private String indexParamName;
	private String pageSizeKey;
	private String pageUnitKey;

	/**
	 * 
	 * @param controller
	 */
	public DataProcess(CntlrCom controller)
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
	public DataProcess(final CntlrCom controller, final String indexParamName, 
			final String pageSizeKey, final String pageUnitKey)
	{
		super(controller);
		this.indexParamName = indexParamName;
		this.pageSizeKey = pageSizeKey;
		this.pageUnitKey = pageUnitKey;
	}	

	public String getIndexParamName()
	{
		return indexParamName;
	}

	public String getPageSizeKey()
	{
		return pageSizeKey;
	}

	public String getPageUnitKey()
	{
		return pageUnitKey;
	}
}
