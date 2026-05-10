package nexchal.com.dao.command.cubrid;

import java.util.List;

import org.apache.ibatis.jdbc.SQL;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.MultiRowsSelectCommand;
import nexchal.com.dao.command.util.CommandUtil;
import nexchal.com.dao.command.util.OrderExpSetter;
import nexchal.com.dao.command.util.SWhereExpSetter;

/**
 * 
 * @author tonig
 */
public class SingleColumnFullSelectCommand extends MultiRowsSelectCommand
{
//	private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());

	public SingleColumnFullSelectCommand(NcAbstractDAO dao, CommandProps props)
	{
		// TODO Auto-generated constructor stub

		super(dao, props);
	}

	@Override
	public List<String> execute() throws Exception
	{
		// TODO Auto-generated method stub
		SQL sql = buildSQLObj();

//		LOGGER.debug(sql + getAdditionalSql());		

		return getDao().queryStrList(sql + getAdditionalSql());
	}

	@Override
	public SQL buildSQLObj() throws Exception
	{
		// TODO Auto-generated method stub
		SQL sql = new SQL();

		// 컬럼명 설정
		String columnName = getProps().getColumnName();
		if(getProps().isDistinct())
			sql.SELECT_DISTINCT(columnName);
		else
			sql.SELECT(columnName);		

		// 테이블 명 설정
		String tblName = getProps().getTblName();
		sql.FROM(tblName);

		// where 절 설정
		CommandUtil whereExpAdder = new SWhereExpSetter(sql);
		whereExpAdder.action(getProps());
		
		// 정렬기준 설정
		CommandUtil orderExpAdder = new OrderExpSetter(sql);
		orderExpAdder.action(getProps());		

		return sql;
	}

}
