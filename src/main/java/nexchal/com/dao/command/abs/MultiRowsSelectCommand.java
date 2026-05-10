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

public abstract class MultiRowsSelectCommand extends SelectCommand
{
	public MultiRowsSelectCommand(NcAbstractDAO dao, CommandProps props)	
	{
		super(dao,props);
		// TODO Auto-generated constructor stub
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<?> execute() throws Exception
	{
		// TODO Auto-generated method stub	
		
		SQL sql = buildSQLObj();
		
//		LOGGER.debug(sql + getAdditionalSql());		
		
		return getDao().queryObjectList(sql + getAdditionalSql());
	}


}
