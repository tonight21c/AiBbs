package nexchal.com.mvc.data.model;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.ModelMap;

import nexchal.com.dao.command.abs.AbstractCommand;
import nexchal.com.mvc.model.CommandTreeExcutor;
import nexchal.com.util.StringUtil;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.DataProcess;
import nexchal.com.mvc.data.ReadingCommandBuilder;
import nexchal.com.mvc.data.ReadingCommandResultBuilder;
import nexchal.com.mvc.data.SqlRunResult;
import nexchal.com.mvc.meta.locator.UrlTblTreeListBuilder;
import nexchal.com.mvc.meta.vo.SelectTree;

/**
 * 
 * @author tonig
 *
 */
public class SimpleDataModelBuilder extends DataProcess
{		
	
	private static final Logger logger = LoggerFactory.getLogger(SimpleDataModelBuilder.class);	

	/**
	 * 
	 * @param controller
	 */
	public SimpleDataModelBuilder(CntlrCom controller)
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
	public SimpleDataModelBuilder(CntlrCom controller, String indexParamName, String pageSizeKey, String pageUnitKey)
	{
		super(controller, indexParamName, pageSizeKey, pageUnitKey);		
	}

	/**
	 * sql을 실행하고 실행된 결과물을 modelmap 밀어넣고 그 modelmap 리턴한다.
	 * @param paramMap
	 * @return
	 * @throws Exception
	 */
	public ModelMap build(Map<String, Object> paramMap) throws Exception
	{
		logger.info( this.getClass() + "::getData run");		
		
		ReadingCommandResultBuilder builder = new ReadingCommandResultBuilder(this);		
		List<SqlRunResult> runResult = builder.build(paramMap);
		
		ModelMap model = new ModelMap();
		if (runResult != null && runResult.size() > 0) // 트리 리스트에 저장되어 있는 노드를 순행하여 쿼리를 실행하고 저장한
		{
			for (SqlRunResult result : runResult)
			{
				//AbstractComand 가 TreNode를 상속하고 있으므로 형변환 가능하다.
				
				String modelMapKey = result.getModelMapKey();
				Object data = result.getData();
				
				if (!StringUtil.isEmpty(modelMapKey)) // 모델맵키가 비어 있지 않을 경우
					model.addAttribute(modelMapKey, data);

			}
		}
		
		logger.info( this.getClass() + "::getData terminate");
		return model;
		
				
	}
}
