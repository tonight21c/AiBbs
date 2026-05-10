package nexchal.com.dao.command.util;

import java.sql.SQLException;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

import org.apache.ibatis.jdbc.SQL;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.dao.meta.vo.TblCudVO;
import nexchal.com.util.StringUtil;

/**
 * where 절 표현식을 추가하는 클래스
 * 
 * @author tonig
 *
 */
public class UdWhereExpSetter implements CommandUtil
{
	private SQL sql;
	
	private static final Logger logger = LoggerFactory.getLogger(UdWhereExpSetter.class);

	public UdWhereExpSetter(SQL sql)
	{
		this.sql = sql;
	}	

	/**
	 * 
	 */
	public CommandUtil action(CommandProps props) throws Exception
	{
		// TODO Auto-generated method stub

		// 키와 맵을 활용하여 where 절 만들기
		Collection<TblCudVO> paramKeyLst = props.getCudInfoLst();
		Map<String, Object> paramMap = props.getParamMap();
		// 둘중 하나가 뭔가 없으면 안해도 됨
		if(paramMap != null && paramKeyLst != null) addWhereExpLst(paramKeyLst, paramMap);

		return this;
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
	private void addWhereExpLst(Collection<TblCudVO> paramKeyLst, Map<String, Object> paramMap) throws Exception
	{

		int i = 0;

		if (paramMap != null && paramMap.size() > 0) // 파라미터가 있을 경우
		{
			Set<String> keySet = paramMap.keySet();
			if (paramKeyLst != null && paramKeyLst.size() > 0)
			{
//				sql.WHERE(DEFAULT_WHERE_EXP);
				for (TblCudVO expMap : paramKeyLst)
				{

					String paramKey = StringUtil.isNullToString(expMap.getColumnName());
					String key_field_yn = StringUtil.isNullToString(expMap.getKeyFieldYn());
					String ctrlName = StringUtil.isNullToString(expMap.getInputName());

					logger.info("paramKey : " + paramKey + ", key_field_yn : " + key_field_yn);

					if ( (keySet.contains(paramKey) || keySet.contains(ctrlName)) 
							&& "Y".equals(key_field_yn))
					{
						
						String parameterKey = (keySet.contains(ctrlName) ? ctrlName : paramKey); // ctrl_name 의 값이 빌 경우 parameter 의 이름을 활용하여 입력한다.
						String value = StringUtil.isNullToString(paramMap.get(parameterKey));

						sql.WHERE(paramKey + " = '" + value + "' ");
						
						logger.info(paramKey + " = '" + value + "' ");
						
						i++;
					}
				}
			}
		}
		if (i == 0) {
			logger.info(sql + "");
			throw new SQLException("No Where Clause");
		}
	}
}
