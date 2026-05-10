package nexchal.com.dao.command.util;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

import org.apache.ibatis.jdbc.SQL;

import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.dao.meta.vo.BoolExp;
import nexchal.com.dao.meta.vo.ParamKey;
import nexchal.com.util.StringUtil;

/**
 * where 절 표현식을 추가하는 클래스
 * 
 * @author tonig
 *
 */
public class SWhereExpSetter implements CommandUtil
{
	private SQL sql;

	public SWhereExpSetter(SQL sql)
	{
		this.sql = sql;
	}

	/**
	 * 
	 */
	public CommandUtil action(CommandProps props)
	{
		// TODO Auto-generated method stub

		// 단순 where 절 만들기
		Collection<BoolExp> whereExpLst = props.getWhereExpLst();
		if(whereExpLst != null) addWhereExpLst(whereExpLst);

		// 키와 맵을 활용하여 where 절 만들기
		Collection<ParamKey> paramKeyLst = props.getParamKeyLst();
		Map<String, Object> paramMap = props.getParamMap();
		// 둘중 하나가 뭔가 없으면 안해도 됨
		if(paramMap != null && paramKeyLst != null) addWhereExpLst(paramKeyLst, paramMap);

		return this;
	}

	/**
	 * 단순하게 where 절 표현식을 좌변과 우변 그리고 연산자를 활용해서 where 절 완성 및 sql 객체에 where 추가
	 * tb_meta_url_tbl_tree_select_condition 에 있는 데이터를 주로 활용 whereExpLst json 형식 [ {
	 * LEFT_OPERAND : "LARGE_DIV" , OPERATOR : "=" , RIGHT_OPERAND : "M0001" } ]
	 * 
	 * @param sql
	 * @param whereExpLst
	 * @throws Exception
	 */
	private void addWhereExpLst(Collection<BoolExp> whereExpLst)
	{
		// TODO Auto-generated method stub

		if (whereExpLst != null && whereExpLst.size() > 0) // where 절 list를 순환 반복해서 where 절 표현식을 하나하나 만든다.
		{
			for (BoolExp expMap : whereExpLst)
			{
				String exp = "";
//				exp += StringUtil.isNullToString(expMap.get(SqlComConst.PREPEND)) + " ";
				exp += StringUtil.isNullToString(expMap.getLeftOperand()); // 좌변 항 값 추가

				String oparator = StringUtil.isNullToString(expMap.getOperator()); // 연산자 추가
				String rightOperand = StringUtil.isNullToString(expMap.getRightOperand()); // 우변 항 추가

				exp += getOperatorRightOperandExp(oparator, rightOperand);

				sql.WHERE(exp);
			}
		}

	}

	/**
	 * request를 통하여 들어온 paramMap tb_meta_url_tbl_tree_select_param_key 에 있는 데이터를 주로
	 * 활용 whereExpLst json 형식 [ { LEFT_OPERAND : "member_id" , OPERATOR : "=" ,
	 * RIGHT_OPERAND : "member_id" } ]
	 * 
	 * @param sql
	 * @param paramKeyLst
	 * @param paramMap
	 * @throws Exception
	 */
	private void addWhereExpLst(Collection<ParamKey> paramKeyLst, Map<String, Object> paramMap)
	{

		if (paramMap != null && paramMap.size() > 0) // 파라미터가 있을 경우
		{
			Set<String> keySet = paramMap.keySet();
			if (paramKeyLst != null && paramKeyLst.size() > 0)
			{
//				sql.WHERE(DEFAULT_WHERE_EXP);
				for (ParamKey expMap : paramKeyLst)
				{

					String paramKey = StringUtil.isNullToString(expMap.getParamKey());

					if (keySet.contains(paramKey))
					{
						String exp = "";
//						exp += StringUtil.isNullToString(expMap.get(SqlComConst.PREPEND));
						exp += StringUtil.isNullToString(expMap.getRightOperand());

						String oparator = StringUtil.isNullToString(expMap.getOperator());
						String rightOperand = paramMap.get(paramKey).toString();

						exp += getOperatorRightOperandExp(oparator, rightOperand);

						sql.WHERE(exp);
					}
				}
			}
		}
	}

	private String getOperatorRightOperandExp(String oparator, String rightOperand)
	{
		String exp = "";
		oparator = oparator.toLowerCase();

		if ("like".equals(oparator))
		{
			exp += " LIKE '%" + rightOperand + "%'";
			return exp;
		} else if ("join".equals(oparator))
		{
			exp += " = " + rightOperand + " ";
			return exp;
		}

		exp += oparator + " '" + rightOperand + "' ";
		return exp;
	}
}
