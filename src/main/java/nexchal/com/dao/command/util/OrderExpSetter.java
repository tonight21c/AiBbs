package nexchal.com.dao.command.util;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.ibatis.jdbc.SQL;

import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.dao.meta.vo.OrderByExp;
import nexchal.com.util.StringUtil;

/**
 * where 절 표현식을 추가하는 클래스
 * 
 * @author tonig
 *
 */
public class OrderExpSetter implements CommandUtil
{
	private SQL sql;

	public OrderExpSetter(SQL sql)
	{
		this.sql = sql;
	}

	/**
	 * 정렬기준 구절을 설정한다.
	 */
	public CommandUtil action(CommandProps props)
	{
		// TODO Auto-generated method stub
		
		Collection<OrderByExp> orderLst = props.getOrderLst();

		if (orderLst != null)
		{
			for (OrderByExp obj : orderLst)
			{
				String exp = "";
				exp += obj.getOrderField();
				exp += " " + obj.getOrderType();
				sql.ORDER_BY(exp);
			}
		}

		return this;
	}

	
}
