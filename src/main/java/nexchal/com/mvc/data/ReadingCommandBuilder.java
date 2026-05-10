package nexchal.com.mvc.data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.AbstractCommand;
import nexchal.com.dao.command.abs.SelectCommand;
import nexchal.com.dao.command.util.TreeCommandBuilder;

import nexchal.com.dao.meta.vo.BoolExp;
import nexchal.com.dao.meta.vo.OrderByExp;
import nexchal.com.dao.meta.vo.ParamKey;

import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.model.SimpleDataModelBuilder;
import nexchal.com.mvc.meta.vo.PaginationInfoBuilder;
import nexchal.com.mvc.meta.vo.SelectTree;
import nexchal.com.mvc.meta.vo.SelectTreeDetail;
import nexchal.com.mvc.meta.vo.UrlVO;
import nexchal.com.util.StringUtil;
import nexchal.com.var.MetaDataConf;

public class ReadingCommandBuilder
{

	private static final Logger logger = LoggerFactory.getLogger(SimpleDataModelBuilder.class);
	private static List<ParamKey> columnLstSelectParamKey;
	
	private CntlrCom controller;
	private String indexParamName;
	private String pageSizeKey;
	private String pageUnitKey;
	
	{
		columnLstSelectParamKey = new ArrayList<ParamKey>();
		
		ParamKey paramKey =  new ParamKey();
		paramKey.setRightOperand(MetaDataConf.URL_TBL_TREE_D_SEQ_NO);
		paramKey.setOperator("=");
		paramKey.setParamKey(MetaDataConf.URL_TBL_TREE_D_SEQ_NO);
		
		columnLstSelectParamKey.add(paramKey);
	}

	public ReadingCommandBuilder(DataProcess process)
	{
		controller = process.getController();
		indexParamName = process.getIndexParamName();
		pageSizeKey = process.getPageSizeKey();
		pageUnitKey = process.getPageUnitKey();
	
	}
		

	/**
	 * url 과 클래스 타입을 활용하여 조회할 테이블 목록을 가져온다.
	 */
	@SuppressWarnings("unchecked")
	public List<AbstractCommand> build(Map<String, Object> paramMap, List<SelectTreeDetail> tblLst) throws Exception
	{
		logger.info( this.getClass() + "::build run");
		NcAbstractDAO dao = controller.getDao();
		
		PaginationInfoBuilder paginationInfoBuilder = new PaginationInfoBuilder(indexParamName
				, pageSizeKey
				, pageUnitKey);

		// 가져와서 트리구조로 만들어야 한다.

		// conditionList
//		System.out.println("tblLst : " + tblLst);

		List<AbstractCommand> listTreeNode = new ArrayList<AbstractCommand>();

		// 해당 url 에 맞는 tbl 목록을 가져와서 반복하여 데이터를 가져온다.
		if (tblLst != null)
		{
			for (SelectTreeDetail tmp : tblLst)
			{
				// column

				/*
				 * Command 및 빌드 패턴을 활용하여 컬럼과 조건을 세팅, offset 등 select 문에 필요한 문법을을 세팅 하고 build 하면
				 * 쭉 데이터 들이 나올 수 있을 수 있다.
				 */			
				List<String> columnLst = dao.selectList(MetaDataConf.SELECT_TBL_TREE_COLUMN_ID, tmp);				
				
				// 조건			
				List<BoolExp> conditionLst = dao.selectList(MetaDataConf.SELECT_TBL_TREE_CONDITION_ID, tmp);				
								
				// 정렬순서				
				List<OrderByExp> orderLst = dao.selectList(MetaDataConf.SELECT_TBL_TREE_ORDER_ID, tmp);				
				
				// 파라미터 키 목록		
				List<ParamKey> paramKeyLst = dao.selectList(MetaDataConf.SELECT_TBL_TREE_PARAM_KEY_ID, tmp);

				Object isLeaf = tmp.getIsLeaf();
				int iIsLeaf = 0;

				if (isLeaf != null) iIsLeaf = Integer.parseInt(isLeaf.toString());

				String tblName = StringUtil.isNullToString(tmp.getTableName());
				String alias = StringUtil.isNullToString(tmp.getAlias());
				String offsetCount = StringUtil.isNullToString(tmp.getOffsetCount());
				String modelMapKey = StringUtil.isNullToString(tmp.getModelMapKey());
				String collectionType = StringUtil.isNullToString(tmp.getCollectionType());

				SelectCommand command = null;
				
				CommandProps dataLstProps = new CommandProps()			
						.setColumnNameLst(columnLst)
						.setWhereExpLst(conditionLst)
						.setOffsetCount(offsetCount)
						.setOrderLst(orderLst)
						.setParamKeyLst(paramKeyLst)
						.setTblName(tblName)
						.setAlias(alias)
						.setParamMap(paramMap);

				if (MetaDataConf.COLLECTION_TYPE_DETAIL.equals(collectionType)) // Detail
				{
					command = dao.createSingleSelectCommand(dataLstProps);
				}
				else if (MetaDataConf.COLLECTION_TYPE_LIST.equals(collectionType)) // List
				{
					command = dao.createFullSelectCommand(dataLstProps);
				}
				else if (MetaDataConf.COLLECTION_TYPE_PAGING.equals(collectionType) 
							&& indexParamName != null
							&& pageSizeKey != null
							&& pageUnitKey != null) // Paging
				{
					PaginationInfo paginationInfo = paginationInfoBuilder.build(paramMap);					
					dataLstProps.setPaginationInfo(paginationInfo);				
					
					command = dao.createPagingSelectCommand(dataLstProps);
				}

				command.setLeaf(iIsLeaf)
						.setParentId(tmp.getUpperTbMetaUrlSelectTreeDSq())
						.setId(tmp.getTbMetaUrlSelectTreeDSq())						
						.setModelMapKey(modelMapKey);

				// 리스트 노드에 넣어준다.
				listTreeNode.add(command);

			}

			// sub sql 을 포함한 하나의 코드를 실행한다.
			return (new TreeCommandBuilder("0").build(listTreeNode));
		}
		
		logger.info( this.getClass() + "::build terminate");
		
		return null;
		
	}
}
