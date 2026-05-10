package nexchal.com.util;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.servlet.HandlerMapping;

public class PathVarValueExtractor
{
	public static Map<String,String> getPathVarMap(HttpServletRequest request)	
	{
		
		try
		{
			Map<String, String> pathVariables =
			        (Map<String, String>) request.getAttribute(HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE);
			
			return pathVariables;
		}
		catch(RuntimeException e)
		{
			return null;
		}
		
	}
	
	public static String getPathVarValue(HttpServletRequest request, String varName)
	{
		Map<String, String> pathVariables = getPathVarMap(request);
		if(pathVariables == null) return null;
		
		return pathVariables.get(varName);
	}
	
}
