package nexchal.com.dao.command.abs;

import org.apache.ibatis.jdbc.SQL;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.util.CommandUtil;
import nexchal.com.dao.command.util.UdWhereExpSetter;
import nexchal.com.dao.command.util.UpdateSetSetter;
import nexchal.com.mvc.cntlr.meta.TblNmExtractor;

public class DeleteCommand extends CUDCommand
{
//	private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

	public DeleteCommand(NcAbstractDAO dao, CommandProps props)
	{
		super(dao, props);
		// TODO Auto-generated constructor stub
	}

	@Override
	public Integer execute() throws Exception
	{
		// TODO Auto-generated method stub		
		SQL sql = buildSQLObj();
//		LOGGER.debug(sql.toString());
		return getDao().queryUpdate(sql.toString());
	}


	@Override
	public SQL buildSQLObj() throws Exception {
		// TODO Auto-generated method stub
		SQL sql = new SQL();	
		

		// 테이블 명 설정		
		String tblNm = getProps().getTblName();
		sql.DELETE_FROM(tblNm);		

		// where 절 설정
		CommandUtil whereExpAdder = new UdWhereExpSetter(sql);
		whereExpAdder.action(getProps());
		
		return sql;
	}

}
