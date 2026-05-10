package nexchal.com.mvc.meta.vo;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import egovframework.com.cmm.LoginVO;


public class UrlMapperParamToMap<T extends SqlMapParamVO> extends ListToMapTransformer<T>
{
	/**
	 * session 연동을 위한 로그인 정보
	 */
	private LoginVO loginVO;
	/**
	 * 
	 * @param list
	 */
	public UrlMapperParamToMap(List<T> list)
	{
		// TODO Auto-generated constructor stub
		super(list);
	}
	
	/**
	 * 
	 * @param list
	 * @param loginVO
	 */
	public UrlMapperParamToMap(List<T> list, LoginVO loginVO)
	{
		// TODO Auto-generated constructor stub
		super(list);
		this.loginVO = loginVO;
	}

	/**
	 * 리스트를 map으로 변환한다.
	 * @param list
	 * @return
	 */
	public Map<String, Object> transform()
	{
		Map<String,Object> ret = new LinkedHashMap<String,Object>();
		if(list != null && list.size() > 0)
		{			
			for(SqlMapParamVO tmp : list)
			{
//				logger.info("tmp : " + tmp);
				String param_key = tmp.getParamKey();
				if(param_key != null) // paramkey 가 있을 경우 
				{
					ret.put(param_key, tmp.getParamValue());
					
					// 세션연동 유무
					String sessionLinkYn = tmp.getSessionLinkYn();
					
					if(sessionLinkYn.equals("Y") && loginVO != null) // session 연동할 경우 
					{
						String sessionLinkType = tmp.getSessionLinkType();
						String value = "";
						switch(sessionLinkType)
						{
						case "UNIQUEID" :
							value = loginVO.getUniqId();
							break;
						case "USERNAME" :
							value = loginVO.getName();
							break;
						case "USERID" :
							value = loginVO.getId();
							break;
						}
						ret.put(param_key, value);
						
					}
					
					
					
				}
				
			}
		}
		
//		logger.info("transform : " + ret);
		
		return ret;
	}
}
