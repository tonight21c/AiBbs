package nexchal.com.dao.command.cubrid;

import org.apache.ibatis.jdbc.SQL;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.MultiRowsSelectCommand;
import nexchal.com.dao.command.util.ColumnSetter;
import nexchal.com.dao.command.util.CommandUtil;
import nexchal.com.dao.command.util.LimitSetter;
import nexchal.com.dao.command.util.OrderExpSetter;
import nexchal.com.dao.command.util.RowNumberSetter;
import nexchal.com.dao.command.util.SWhereExpSetter;

public class PagingSelectCommand extends MultiRowsSelectCommand
{
//	private final Logger LOGGER = LoggerFactory.getLogger(this.getClass());
	

	public PagingSelectCommand(NcAbstractDAO cubridDAO, CommandProps props) {
		// TODO Auto-generated constructor stub		
		super(cubridDAO, props);
	}


	@Override
	public SQL buildSQLObj() throws Exception
	{
		// TODO Auto-generated method stub
		
		SQL sql = new SQL();
		CommandProps props = getProps();

		CommandUtil columnSetter = new ColumnSetter(sql);
		columnSetter.action(props);

		CommandUtil rowNumberSetter = new RowNumberSetter(sql);
		rowNumberSetter.action(props);

		// 테이블 명 설정
		String tblName = props.getTblName();
		sql.FROM(tblName);

		// where 절 설정
		CommandUtil whereExpAdder = new SWhereExpSetter(sql);
		whereExpAdder.action(props);
		
		// 정렬기준 설정
		CommandUtil orderExpAdder = new OrderExpSetter(sql);
		orderExpAdder.action(props);		
		
		CommandUtil limitSetter = new LimitSetter(sql);
		limitSetter.action(props);

		return sql;
	}

}
