package nexchal.com.mvc.data;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.SelectCommand;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.meta.vo.QueryMetaDataConnectedWithUrl;
import nexchal.com.var.MetaDataConf;


/**
 * 
 * @author tonig
 *
 */
public abstract class DataListBuilder
{
	// 컨트롤러에 의해 의존성이 강하다.
	private final CntlrCom controller;
	private final QueryMetaDataConnectedWithUrl meta;

	private static final Logger logger = LoggerFactory.getLogger(DataListBuilder.class);

	/**
	 * 
	 * @param process
	 */
	public DataListBuilder(final CntlrCom controller, final QueryMetaDataConnectedWithUrl meta)
	{
		this.controller = controller;
		this.meta = meta;
	}

	/**
	 * url 과 클래스 타입을 활용하여 조회할 테이블 목록을 가져온다.
	 */	
	public abstract <T> T build(String columnName) throws Exception;
	
	public CntlrCom getController()
	{
		return controller;
	}

	public QueryMetaDataConnectedWithUrl getMeta()
	{
		return meta;
	}
}
