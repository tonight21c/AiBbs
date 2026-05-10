package nexchal.com.mvc.data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.dao.NcAbstractDAO;

import nexchal.com.dao.command.abs.AbstractCommand;

import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.data.model.SimpleDataModelBuilder;
import nexchal.com.mvc.meta.locator.UrlTblTreeListBuilder;
import nexchal.com.mvc.meta.vo.SelectTree;
import nexchal.com.mvc.meta.vo.SelectTreeDetail;
import nexchal.com.mvc.model.CommandTreeExcutor;

public class ReadingCommandResultBuilder
{

	private static final Logger logger = LoggerFactory.getLogger(SimpleDataModelBuilder.class);

	private final DataProcess process;
	private final CntlrCom controller;

	public ReadingCommandResultBuilder(final DataProcess process)
	{
		this.process = process;
		this.controller = process.getController();
	}

	/**
	 * url 과 클래스 타입을 활용하여 조회할 테이블 목록을 가져온다.
	 */
	public List<SqlRunResult> build(Map<String, Object> paramMap) throws Exception
	{
		logger.info(this.getClass() + "::getData run");

		UrlTblTreeListBuilder urlTblTreeListBuilder = new UrlTblTreeListBuilder(controller);
		List<SelectTreeDetail> tblLst = urlTblTreeListBuilder.build();

		ReadingCommandBuilder builder = new ReadingCommandBuilder(process);
		List<AbstractCommand> commandTree = builder.build(paramMap, tblLst);

		List<SqlRunResult> runResultLst = new ArrayList<SqlRunResult>();

		for (SelectTreeDetail tbl : tblLst)
		{

			if (!tbl.isTopAncestor())
				continue; // 최상위 노드이지 않을 경우 건너 뛴다.

			String modelMapKey = tbl.getModelMapKey();
			String collectionType = tbl.getCollectionType();
			SqlRunResult reuslt = new SqlRunResult(modelMapKey, collectionType);

			runResultLst.add(reuslt);

		}

		//
		CommandTreeExcutor executor = new CommandTreeExcutor(process);

		logger.info(this.getClass() + "::getData terminate");

		return executor.execute(commandTree, tblLst);

	}
}
