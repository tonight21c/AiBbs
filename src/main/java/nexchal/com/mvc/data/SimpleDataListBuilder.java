package nexchal.com.mvc.data;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.SelectCommand;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.var.MetaDataConf;


/**
 * 
 * @author tonig
 *
 */
public class SimpleDataListBuilder
{
	// 컨트롤러에 의해 의존성이 강하다.
	private final CntlrCom controller;

	private static final Logger logger = LoggerFactory.getLogger(SimpleDataListBuilder.class);

	/**
	 * 
	 * @param process
	 */
	public SimpleDataListBuilder(final CntlrCom controller)
	{
		this.controller = controller;
	}

	/**
	 * url 과 클래스 타입을 활용하여 조회할 테이블 목록을 가져온다.
	 */
	@SuppressWarnings("unchecked")
	public <T> T build(final CommandProps props, final String collectionType) throws Exception
	{
		logger.debug("MetaInfoLstBuilder::build run");

		NcAbstractDAO dao = controller.getDao();	

		SelectCommand command = null;		
		String columnName = props.getColumnName();
		
		
		switch(collectionType)
		{
			case MetaDataConf.COLLECTION_TYPE_PAGING: command = dao.createPagingSelectCommand(props); break;
			case MetaDataConf.COLLECTION_TYPE_LIST: command = dao.createFullSelectCommand(props); break;
			case MetaDataConf.COLLECTION_TYPE_DETAIL: command = dao.createSingleSelectCommand(props); break;			
			default: throw new Exception("No Collection Type");
		}
		
		if(columnName != null && columnName.length() > 0)
		{
			command = null;
			command = dao.createSingleColumnFullSelectCommand(props);
		}

		logger.debug("MetaInfoLstBuilder::build end");

		return command.execute();
	}
}
