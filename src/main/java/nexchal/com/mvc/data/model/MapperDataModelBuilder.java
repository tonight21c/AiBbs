package nexchal.com.mvc.data.model;

import java.util.List;
import java.util.Map;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;


import nexchal.com.var.MetaDataConf;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.DataProcess;
import nexchal.com.mvc.data.ReadingMapperResultBuilder;

import nexchal.com.mvc.data.SqlRunResult;
import nexchal.com.util.StringUtil;


/**
 * 
 * @author tonig
 *
 */
public class MapperDataModelBuilder extends DataProcess
{		
	
	private static final Logger logger = LoggerFactory.getLogger(MapperDataModelBuilder.class);	

	/**
	 * 
	 * @param controller
	 */
	public MapperDataModelBuilder(CntlrCom controller)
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
	public MapperDataModelBuilder(CntlrCom controller, String indexParamName, String pageSizeKey, String pageUnitKey)
	{
		super(controller, indexParamName, pageSizeKey, pageUnitKey);		
	}

	/**
	 * 
	 * @param paramMap
	 * @return
	 * @throws Exception
	 */
	public ModelMap build(final Map<String, Object> paramMap) throws Exception
	{
		logger.info( this.getClass() + "::getData run");		
		
		ModelMap model = new ModelMap();
		
		ReadingMapperResultBuilder builder = new ReadingMapperResultBuilder(this);		
		List<SqlRunResult> resultLst = builder.build(paramMap);
		
		//
		if (resultLst != null)
		{
			for(SqlRunResult tmp : resultLst)
			{
				String modelMapKey = tmp.getModelMapKey();
				String collectionType = tmp.getCollectionType();				
				Object data = tmp.getData();
				
				
				if (modelMapKey != null 
					&& collectionType != null
					&& data != null)
				{
					if(MetaDataConf.COLLECTION_TYPE_PAGING.equals(collectionType) 
							&& getIndexParamName() != null) // paging
					{				
						
						PaginationInfo paginationInfo = tmp.getPaginationInfo();
						String paginationUiObjName = tmp.getPaginationUiObjName();
												
						if ( !StringUtil.isEmpty(paginationUiObjName)) {
							model.addAttribute(paginationUiObjName, paginationInfo);
						}
							
					}
					
					model.addAttribute(modelMapKey, data);
				}					
			}
		}
		logger.info( this.getClass() + "::getData terminate");	
		return model;		
	}
}
