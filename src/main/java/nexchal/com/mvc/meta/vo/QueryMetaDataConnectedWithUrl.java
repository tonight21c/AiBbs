package nexchal.com.mvc.meta.vo;

/**
 * 
 * @author tonig
 *
 */
public class QueryMetaDataConnectedWithUrl
{
	private final String tblName;	
	private final String urlField;	
	private final String modelName;
	private final String ordVarNm;

	/**
	 * 
	 * @param urlField
	 * @param ynField
	 * @param tblName
	 * @param modelName
	 * @param ynValue
	 */
	public QueryMetaDataConnectedWithUrl(
			final String tblName,
			final String urlField,	
			final String ordVarNm,
			final String modelName)
	{
		this.urlField = urlField;		
		this.tblName = tblName;
		this.modelName = modelName;
		this.ordVarNm = ordVarNm;
	}

	public String getUrlField()
	{
		return urlField;
	}	
	public String getTblName()
	{
		return tblName;
	}

	public String getModelName()
	{
		return modelName;
	}

	public String getOrdVarNm()
	{
		// TODO Auto-generated method stub
		return ordVarNm;
	}
}
