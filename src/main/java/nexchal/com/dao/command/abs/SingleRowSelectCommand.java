package nexchal.com.dao.command.abs;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.jdbc.SQL;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.SelectCommand;
import nexchal.com.dao.command.util.ColumnSetter;
import nexchal.com.dao.command.util.CommandUtil;
import nexchal.com.dao.command.util.SWhereExpSetter;

public abstract class SingleRowSelectCommand extends SelectCommand
{
	public SingleRowSelectCommand(NcAbstractDAO dao, CommandProps props)	
	{
		super(dao,props);
		// TODO Auto-generated constructor stub
	}

	@SuppressWarnings("unchecked")
	@Override
	public Map<String,Object> execute() throws Exception
	{
		// TODO Auto-generated method stub	
		
		SQL sql = buildSQLObj();

		List<Map<String, Object>> objLst = getDao().queryObjectList(sql + getAdditionalSql());

		// sql 쿼리가 하나도 리턴되지 않을 시 null 로 리턴한다.
		if (objLst == null || objLst.size() == 0) return null;		
		sql = null;// 메모리 누수 방지
		return objLst.get(0);
	}

}
