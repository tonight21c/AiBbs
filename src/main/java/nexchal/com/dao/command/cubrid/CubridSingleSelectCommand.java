package nexchal.com.dao.command.cubrid;

import org.apache.ibatis.jdbc.SQL;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;

import nexchal.com.dao.command.abs.SingleRowSelectCommand;
import nexchal.com.dao.command.util.ColumnSetter;
import nexchal.com.dao.command.util.CommandUtil;
import nexchal.com.dao.command.util.SWhereExpSetter;

public class CubridSingleSelectCommand extends SingleRowSelectCommand
{
	public CubridSingleSelectCommand(NcAbstractDAO dao, CommandProps props)	
	{
		super(dao,props);
		// TODO Auto-generated constructor stub
	}

	/**
	 * 
	 */
	@Override
	public SQL buildSQLObj() throws Exception
	{
		// TODO Auto-generated method stub
		SQL sql = new SQL();				

		// 컬럼명 설정
		CommandUtil columnSetter = new ColumnSetter(sql);		
		columnSetter.action(getProps());
		
		// 테이블 명 설정
		String tblName = getProps().getTblName();		
		sql.FROM(tblName);
		
		// where 절 설정
		CommandUtil whereExpAdder = new SWhereExpSetter(sql);		
		whereExpAdder.action(getProps());


//		addWhereExpLst();
		
		// 단순 한개의 데이터만 가져오므로 한개만 가져오는 것으로 세팅한다.		
		sql.LIMIT(1);
		
		
		return sql;
	}

}
