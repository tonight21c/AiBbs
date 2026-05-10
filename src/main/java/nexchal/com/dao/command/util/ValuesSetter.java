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
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.dao.meta.vo.TblCudVO;
import nexchal.com.util.StringUtil;

/**
 * insert 문에 있는 values 구문을 세팅하는 클래스
 * 
 * @author tonig
 *
 */
public class ValuesSetter implements CommandUtil
{
	private final SQL sql;
	private final HttpServletRequest request;

	public ValuesSetter(final SQL sql, final HttpServletRequest reuqest)
	{
		this.sql = sql;
		this.request = reuqest;
	}
	
	private static final Logger logger = LoggerFactory.getLogger(ValuesSetter.class);

	/**
	 * insert request 로 넘어온 parammap 을 활용하여 
	 */
	public CommandUtil action(CommandProps props) throws Exception
	{
		// TODO Auto-generated method stub		

		Map<String, Object> modifyValues = props.getParamMap();
		
				
		LoginVO loginVO = null;
		Object voObj = EgovUserDetailsHelper.getAuthenticatedUser();
		
		if(voObj != null && voObj instanceof LoginVO) loginVO = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();

		// 입력한 데이터가 한개도 없을 경우 예외를 발생한다.
		if (modifyValues == null || modifyValues.size() == 0)
		{
			throw new Exception("No Ins Data");
		}

		// 파라미터 키 목록을 가져온다. AbstractCommnad getParamKeyLst() 에 참조
		// tb_meta_url_TBL_CUD_INFO 에 있는 데이터를 가져온다.
		Collection<TblCudVO> paramKeyLst = props.getCudInfoLst();
		
		LoginDataSQLSetter loginDataSQLSetter = new LoginDataSQLSetter(sql, loginVO, request);

		if (modifyValues != null && modifyValues.size() > 0) // 파라미터가 있을 경우
		{
			Set<String> keySet = modifyValues.keySet(); // form을 통하여 넘어온 값의 parameter set을 만든다.
			if (paramKeyLst != null && paramKeyLst.size() > 0) // tb_meta_url_TBL_CUD_INFO 에서 가져온 데이터가 있을 경우 순환 반복한다.
			{
//				sql.WHERE(DEFAULT_WHERE_EXP);
				for (TblCudVO expMap : paramKeyLst) //
				{

					String paramKey = StringUtil.isNullToString(expMap.getColumnName()); // column_name
					 // ins_yn 여부(아닐경우도 있다.
					String cud_gb = StringUtil.isNullToString(expMap.getCudGb());
					String ctrlName = StringUtil.isNullToString(expMap.getInputName());					

					logger.info("paramKey : " + paramKey);
					logger.info("ins_yn : " + cud_gb);
					logger.info("ctrlName : " + ctrlName);

					logger.info("keySet : " + keySet);
					logger.info("keySet.contains(paramKey) : " + keySet.contains(paramKey));
					logger.info("\"Y\".equals(ins_yn) : " + "C".equals(cud_gb));
					
					// request 파라미터 키와 입력 받고자 하는 컨트롤 이름이 있으며, 해당 정보가 입력 정보일 경우
					if ((keySet.contains(paramKey) || keySet.contains(ctrlName)) && "C".equals(cud_gb))
					{
						String parameterKey = (keySet.contains(ctrlName) ? ctrlName : paramKey); // ctrl_name 의 값이 빌 경우 parameter 의 이름을 활용하여 입력한다.
						String value = StringUtil.isNullToString(modifyValues.get(parameterKey));
						if (!"".equals(value))
							sql.VALUES(paramKey, "'" + value + "'");
					}					
				}				
				
				// request 파라미터와 관계없이 부수적인 데이터를 입력해야 할 경우 순번을 돈다.
				for (TblCudVO expMap : paramKeyLst) //sequnce와 관련되어 있는 것들을 불러와서 value에 밀어 넣는다.
				{
					String sequenceName = expMap.getSequenceName();
					String paramKey = StringUtil.isNullToString(expMap.getColumnName()); // column_name
					String sessionLinkYn = expMap.getSessionLinkYn();
					String valuePrefix = expMap.getValuePrefix();
					
					
					if(sequenceName != null && !"".equals(sequenceName)) // sequence 명이 명시되어 있을 경우 다음값 을 생성한다.
					{
						String sequenceValueForm = ( valuePrefix != null ? "'" + valuePrefix + "' || " : ""  );					
						sql.VALUES(paramKey, sequenceValueForm + sequenceName + ".nextVal");						
					}
					
					// 세션 연동 여부
					if("Y".equals(sessionLinkYn) && loginVO != null)
					{
						String sessionLinkType = expMap.getSessionLinkType();					
						loginDataSQLSetter.putLoginData(paramKey, sessionLinkType, false);
					}
				}
			}
		}
		return this;
	}

}
