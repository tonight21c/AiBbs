package nexchal.com.mvc.model;

import java.util.ArrayList;
import java.util.List;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.AbstractCommand;
import nexchal.com.mvc.data.DataProcess;
import nexchal.com.mvc.data.SqlRunResult;
import nexchal.com.mvc.meta.vo.SelectTree;
import nexchal.com.mvc.meta.vo.SelectTreeDetail;
import nexchal.com.var.MetaDataConf;

public class CommandTreeExcutor
{

	private final DataProcess process;

	public CommandTreeExcutor(final DataProcess process)
	{
		// TODO Auto-generated constructor stub
		this.process = process;
	}

	/**
	 * 
	 * @param treeList
	 * @return
	 * @throws Exception
	 */
	public List<SqlRunResult> execute(List<AbstractCommand> treeList, List<SelectTreeDetail> tblLst) throws Exception
	{
		List<SqlRunResult> runResultLst = new ArrayList<SqlRunResult>();		

		for (SelectTreeDetail tbl : tblLst)
		{

			if (!tbl.isTopAncestor())
				continue; // 최상위 노드이지 않을 경우 건너 뛴다.

			String modelMapKey = tbl.getModelMapKey();
			String collectionType = tbl.getCollectionType();

			SqlRunResult reuslt = new SqlRunResult(modelMapKey, collectionType);

			if (collectionType != null)
			{

				AbstractCommand command = findCommand(treeList, tbl);
				Object data = command.execute();
				CommandProps props = command.getProps();

				if (MetaDataConf.COLLECTION_TYPE_PAGING.equals(collectionType))
				{
					PaginationInfo paginationInfo = props.getPaginationInfo();
					String paginationUiObjName = tbl.getPaginationUiObjName();

					reuslt.setPaginationInfo(paginationInfo);
					reuslt.setPaginationUiObjName(paginationUiObjName);
				}
				reuslt.setData(data);
			}

			runResultLst.add(reuslt);

		}

		return runResultLst;
	}

	private AbstractCommand findCommand(List<AbstractCommand> treeList, SelectTree tbl)
	{
		if (treeList == null)
			return null;

		for (AbstractCommand tmp : treeList)
		{
			String id = tmp.getId();
			String tblTreeMId = tbl.getTbMetaUrlSelectTreeMSq();

			if (id.equals(tblTreeMId))
				return tmp;
		}

		return null;
	}
}
