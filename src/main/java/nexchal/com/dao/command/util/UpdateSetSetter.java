package nexchal.com.dao.command.util;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.ibatis.jdbc.SQL;
import org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import egovframework.com.cmm.LoginVO;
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
public class UpdateSetSetter implements CommandUtil
{
	private SQL sql;
	private final HttpServletRequest request;

	public UpdateSetSetter(final SQL sql, final HttpServletRequest reuqest)
	{
		this.sql = sql;
		this.request = reuqest;
	}

	private static final Logger logger = LoggerFactory.getLogger(UpdateSetSetter.class);

	/**
	 * insert request 로 넘어온 parammap 을 활용하여
	 */
	public CommandUtil action(CommandProps props) throws Exception
	{
		// TODO Auto-generated method stub

		Map<String, Object> modifyValues = props.getParamMap();
		Collection<TblCudVO> paramKeyLst = props.getCudInfoLst();
		
		/*
		 * 로그인한 사용자의 데이터를 차용할 시 꼭 작업해야 함.
		 */
		LoginVO loginVO = null;
		Object voObj = EgovUserDetailsHelper.getAuthenticatedUser();		
		
		if(voObj != null && voObj instanceof LoginVO) loginVO = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();
		
		LoginDataSQLSetter loginDataSQLSetter = new LoginDataSQLSetter(sql, loginVO, request);

		if (modifyValues != null && modifyValues.size() > 0) // 파라미터가 있을 경우
		{
			Set<String> keySet = modifyValues.keySet();
			if (paramKeyLst != null && paramKeyLst.size() > 0)
			{
//				sql.WHERE(DEFAULT_WHERE_EXP);
				for (TblCudVO expMap : paramKeyLst)
				{
					String paramKey = StringUtil.isNullToString(expMap.getColumnName());
					String cud_gb = StringUtil.isNullToString(expMap.getCudGb());
					String ctrlName = StringUtil.isNullToString(expMap.getInputName());
					String keyFieldYn = StringUtil.isNullToString(expMap.getKeyFieldYn());
					String nullIfEmpty = expMap.getNullIfEmpty(); // 빈문자로 올 시, null 값 입력 여부
					String sessionLinkYn = expMap.getSessionLinkYn();
					String defaultValue = StringUtil.isNullToString(expMap.getDefaultValue());

					if ((keySet.contains(paramKey) || keySet.contains(ctrlName)) && "U".equals(cud_gb) && !"Y".equals(keyFieldYn) && !"Y".equals(sessionLinkYn))
					{
						String parameterKey = (keySet.contains(ctrlName) ? ctrlName : paramKey); // ctrl_name 의 값이 빌 경우 parameter 의 이름을 활용하여 입력한다.
						String value = StringUtil.isNullToString(modifyValues.get(parameterKey));
						
						if ("".equals(value) && "Y".equals(nullIfEmpty)) // 값은 비었는데, 널로 처리하길 원할 시 null 값을 집어넣는다.
							sql.SET(paramKey + " = null");
						else if ("".equals(value) && !"".equals(defaultValue)) // 값은 비었으나, 기본값이 정해져 있다면 기본값을 밀어 넣는다.							
							sql.SET(paramKey + " = '" + defaultValue + "'");
						else
							sql.SET(paramKey + " = '" + value + "'");
					}
					else // 빈값이 들어온다면 기본값으로 밀어 넣는다.
					{
						if (!"".equals(defaultValue)) // 값은 비었으나, 기본값이 정해져 있다면 기본값을 밀어 넣는다.							
							sql.SET(paramKey + " = '" + defaultValue + "'");						
					}
					
					
					if("Y".equals(sessionLinkYn) && loginVO != null)
					{
						String sessionLinkType = expMap.getSessionLinkType();					
						loginDataSQLSetter.putLoginData(paramKey, sessionLinkType, true);
					}
				}
				
			}
		}
		return this;
	}

}
