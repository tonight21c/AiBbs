package nexchal.com.dao.command.util;

import java.util.Collection;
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
public class RowNumberSetter implements CommandUtil
{
	private SQL sql;

	public RowNumberSetter(SQL sql)
	{
		this.sql = sql;
	}


	/**
	 * 정렬기준을 활용하여 행번호를 생성하는 함수 컬럼을 생성한다.
	 */
	public CommandUtil action(CommandProps props) 
	{
		// TODO Auto-generated method stub
		
		// orderLst 를 가져온다.
		Collection<OrderByExp> orderLst = props.getOrderLst();		
		
		if (orderLst != null && orderLst.size() > 0 ) 
		{
			String exp = " ROW_NUMBER() OVER(ORDER BY ";
			String [] ar = new String[orderLst.size()];
			
			int i = 0;
			for(OrderByExp expMap : orderLst)
			{
				String field = expMap.getOrderField();
				ar[i++] = field;
			}			
			exp += String.join(",", ar);
			exp += " ) AS rnum ";
			sql.SELECT(exp);
		}
		
		return this;

	}
}
