package nexchal.com.dao.command.util;

import org.apache.ibatis.jdbc.SQL;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

import nexchal.com.dao.command.CommandProps;

/**
 * where 절 표현식을 추가하는 클래스
 * 
 * @author tonig
 *
 */
public class LimitSetter implements CommandUtil
{
	private SQL sql;

	public LimitSetter(SQL sql)
	{
		this.sql = sql;
	}

	/**
	 * 
	 */
	public CommandUtil action(CommandProps props)
	{
		String offsetCount = props.getOffsetCount();
		// TODO Auto-generated method stub
		PaginationInfo paginationInfo = props.getPaginationInfo();		

		if (offsetCount != null && !"".equals(offsetCount))
		{
			sql.LIMIT(offsetCount);
		}
		return this;
	}
	
}
