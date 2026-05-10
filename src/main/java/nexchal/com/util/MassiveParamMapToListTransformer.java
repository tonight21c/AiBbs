package nexchal.com.util;

import java.util.ArrayList;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONArray;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 같은 유형의 데이터 집단이 한꺼번에 입력할 시 Map<Stirng,Object> 유형으로 변환하는 class
 * @author tonig
 */
public class MassiveParamMapToListTransformer
{
	private static final Logger logger = LoggerFactory.getLogger(MassiveParamMapToListTransformer.class);
	
	private HttpServletRequest request = null;
	
	private String rowKey = null;
	
	private String uuidPrefix = null;
	public MassiveParamMapToListTransformer()
	{
		
	}
	
	/**
	 * 
	 * @param request
	 * @param rowKey
	 * @param uuidPrefix
	 */
	public MassiveParamMapToListTransformer(HttpServletRequest request, String rowKey, String uuidPrefix)
	{
		this.request = request;
		this.rowKey = rowKey;
		this.uuidPrefix = uuidPrefix;
	}
	
	/**
	 * 
	 * @return
	 * @throws Exception
	 */
	public List<Map<String,Object>> transform() throws Exception
	{
		if(rowKey == null) throw new NullPointerException("rowKey is null");
		
		List<Map<String,Object>> transFormedList = new ArrayList<Map<String,Object>>();
		
		logger.info("rowKey : " + rowKey);	
		
		logger.info("request.getParameterValues(rowKey) : " + request.getParameterValues(rowKey));
		
		
		Enumeration<String> paramNames = request.getParameterNames();		
		Map<String, String[]> paramMap = request.getParameterMap();
		
		// 경로변수 값을 담은 Map 객체를 가져온다.
		Map<String, String> pathVarsMap = PathVarValueExtractor.getPathVarMap(request);
		Set<String> pathVars = pathVarsMap.keySet();
		
		
		String[] uuids = request.getParameterValues(rowKey);
		
//		logger.info("values [] : " + uuids.length);
//		Iterator<String> itrNames = null;
//		Iterator<String> itrNames = paramNames.asIterator(); // parameter 이름을 iterator
		
		
		
		List<String> paramLst = new ArrayList<String>();
		
		while(paramNames.hasMoreElements())
		{
			paramLst.add(paramNames.nextElement());
		}
		
		for(String pathVar : pathVars)
		{
			paramLst.add(pathVar);
		}
		
		logger.info("paramLst : " + paramLst);
		
		if(uuids!=null && uuids.length > 0)
		{
			for(String uuid : uuids)
			{			
				logger.info("uuid :" + uuid);
				Map<String,Object> innerParamMap = new LinkedHashMap<String,Object>();
				for(String paramName : paramLst)
				{				
					if(paramName.contains(uuid)) // 파라미터 이름 문자열 키값이 있을 경우
					{					
						String replacedName = paramName.replace(uuidPrefix + uuid, "");					
						String[] paramObj = paramMap.get(paramName);//파라미터의 값을 담는 배열을 가져온다.
						
						// 값이 라도 있으면 값을 밀어 넣는다.
						if(paramObj != null && paramObj.length > 0) innerParamMap.put(replacedName, String.join(",", paramObj));
					}
					
					// 경로 변수
					if(pathVars.contains(paramName)) 
					{
						String pathVarsVal = PathVarValueExtractor.getPathVarValue(request, paramName);
						innerParamMap.put(paramName, pathVarsVal);
					}
				}
				transFormedList.add(innerParamMap);
				
			}
		}
		
		
		JSONArray jo = new JSONArray(transFormedList);
		
		logger.info("jo : " + jo);		
		return transFormedList;
	}

	/**
	 * @return the request
	 */
	public HttpServletRequest getRequest()
	{
		return request;
	}

	/**
	 * @param request the request to set
	 */
	public void setRequest(HttpServletRequest request)
	{
		this.request = request;
	}

	/**
	 * @return the rowKey
	 */
	public String getRowKey()
	{
		return rowKey;
	}

	/**
	 * @param rowKey the rowKey to set
	 */
	public void setRowKey(String rowKey)
	{
		this.rowKey = rowKey;
	}

	/**
	 * @return the uuidPrefix
	 */
	public String getUuidPrefix()
	{
		return uuidPrefix;
	}

	/**
	 * @param uuidPrefix the uuidPrefix to set
	 */
	public void setUuidPrefix(String uuidPrefix)
	{
		this.uuidPrefix = uuidPrefix;
	}
}
