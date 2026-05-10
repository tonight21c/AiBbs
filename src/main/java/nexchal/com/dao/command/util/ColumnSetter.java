package nexchal.com.dao.command.util;

import java.util.Collection;

import org.apache.ibatis.jdbc.SQL;

import nexchal.com.dao.command.CommandProps;

public class ColumnSetter implements CommandUtil
{
	private SQL sql;
	
	public ColumnSetter(SQL sql)
	{
		this.sql = sql;
	}
	
	/**
	 * 
	 * @param columnNameLst
	 */
	public CommandUtil action(CommandProps props)
	{
		// TODO Auto-generated method stub
		
		Collection<String> columnNameLst = props.getColumnNameLst();
		
		
		if (columnNameLst == null || columnNameLst.size() == 0)
			sql.SELECT("*");
		else
		{
			for (String field : columnNameLst)
			{
				sql.SELECT(field);
			}
		}
		return this;
	}
}
