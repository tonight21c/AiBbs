package nexchal.com.util;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

/**
 * 
 * @author tonig
 *
 */
public class RequestParamMapbuilder
{
	private HttpServletRequest request;	
	
	/**
	 * 
	 * @param request
	 * @param rowKey
	 * @param uuidPrefix
	 */
	public RequestParamMapbuilder()
	{				
	}

	/**
	 * 
	 * @param request
	 * @param rowKey
	 * @param uuidPrefix
	 */
	public RequestParamMapbuilder(HttpServletRequest request)
	{
		this.setRequest(request);		
	}

	/**
	 * request 객체를 활용하여 paramMap 을 만든다.
	 * @return
	 * @throws Exception
	 */
	public Map<String, Object> build() throws Exception
	{			
		
		Map<String, Object> transFormedMap = new LinkedHashMap<String, Object>();

		// query string 정비
		Enumeration<String> paramNames = getRequest().getParameterNames();
		Map<String, String[]> paramMap = getRequest().getParameterMap();		
		
		// 경로변수 값을 담은 Map 객체를 가져온다.
		Map<String, String> pathVarsMap = PathVarValueExtractor.getPathVarMap(request);
		Set<String> pathVars = pathVarsMap.keySet();
		
		// queryString의 변수 집단을 순환 하면서 값을 밀어 넣는다.
		while (paramNames.hasMoreElements())
		{
			String paramName = paramNames.nextElement();

			String[] paramObj = paramMap.get(paramName);
			
			if(paramObj == null) continue;
			
			// insert 및 update 문 수행 시 ',' 를 넣어준다. (이외에는 배열 그대로 넣는다.) - checkbox 를 통하여 데이터가 넘어올 시!!
			if(paramObj.length < 2) transFormedMap.put(paramName, String.join(",", paramObj));
			else transFormedMap.put(paramName, paramObj);
		
		}
		
		// 경로변수명을 순환하면서 값을 밀어 넣는다.
		for(String pathVar : pathVars)
		{
			String pathVarsVal = PathVarValueExtractor.getPathVarValue(request, pathVar);
			transFormedMap.put(pathVar, pathVarsVal);
		}
		
		return transFormedMap;
	}

	public HttpServletRequest getRequest()
	{
		return request;
	}

	public void setRequest(HttpServletRequest request)
	{
		this.request = request;
	}
}
