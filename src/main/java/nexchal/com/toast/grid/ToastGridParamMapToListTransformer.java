package nexchal.com.toast.grid;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONArray;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.func.MapKeyChecker;
import nexchal.com.util.MassiveParamMapToListTransformer;

public class ToastGridParamMapToListTransformer extends MassiveParamMapToListTransformer
{
	public static final String TOAST_GRID_CHILDREN_KEY = "_children";
	public static final String TOAST_GRID_ROWNUM_KEY = "rowNum";
	
	private static final Logger logger = LoggerFactory.getLogger(ToastGridParamMapToListTransformer.class);
	/**
	 * 
	 * @param request
	 * @param rowKey
	 * @param uuidPrefix
	 */
	public ToastGridParamMapToListTransformer(HttpServletRequest request, String uuidPrefix)
	{
		setRequest(request);
		setUuidPrefix(uuidPrefix);
	}
	
	/**
	 * 
	 * @return
	 * @throws Exception
	 */
	public List<Map<String,Object>> transform(Collection<String> columnInfoLst) throws Exception
	{
		
		HttpServletRequest request = getRequest();
		String uuidPrefix = getUuidPrefix();
		
		
		
		List<Map<String,Object>> transFormedList = new ArrayList<Map<String,Object>>();
		
		Map<String, String[]> paramMap = request.getParameterMap();		
		
		logger.info("uuidPrefix : " + uuidPrefix);
		logger.info("columnInfoLst: " + columnInfoLst);
				
		
		for(int i = 0; MapKeyChecker.containsKeyString(paramMap, uuidPrefix + "[" + i + "]") ; i++)		
		{			
			
			Map<String,Object> innerParamMap = new LinkedHashMap<String,Object>();
			for(String columnInfo : columnInfoLst) // 일반적인 속성값 추출
			{
				String paramObjKey = uuidPrefix+"[" + i + "]["+columnInfo+"]";
				if(columnInfo.equals(TOAST_GRID_ROWNUM_KEY))//rowNum 을 추출하려고 할 경우
				{
					paramObjKey = uuidPrefix+"[" + i + "][_attributes]["+columnInfo+"]";
				}

				String[] paramObj = paramMap.get(paramObjKey);//파라미터의 값을 담는 배열을 가져온다.				
					
				if(paramObj != null) innerParamMap.put(columnInfo, String.join(",", paramObj));

			}			
			transFormedList.add(innerParamMap);
			
			String childrenKey = uuidPrefix + "[" + i + "][" + TOAST_GRID_CHILDREN_KEY + "]";
			
			// 트리 그리드에서 자식노드가 넘어올 시 재귀호출하여 변환한다.
			if(MapKeyChecker.containsKeyString(paramMap, childrenKey ))
			{
				ToastGridParamMapToListTransformer childTransfer = new ToastGridParamMapToListTransformer(request,childrenKey);
				List<Map<String,Object>> childTransFormedList = childTransfer.transform(columnInfoLst);
				transFormedList.addAll(childTransFormedList);
			}
			
		}
		
		System.gc();
		
		JSONArray jo = new JSONArray(transFormedList);
		
		logger.info("jo : " + jo);		
		return transFormedList;
	}
	
	
}
