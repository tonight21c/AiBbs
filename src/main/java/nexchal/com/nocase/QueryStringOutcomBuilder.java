package nexchal.com.nocase;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import nexchal.com.util.RequestParamMapbuilder;



public class QueryStringOutcomBuilder extends OrderedPermutationBuilder
{

	private final HttpServletRequest request;
	
	public QueryStringOutcomBuilder(final HttpServletRequest request)
	{
		this.request = request;
	}
	
	/**
	 * 모든 경우의 수를 판단하여 도출할 수 있는 모든 query string을 추출한다.
	 * @return
	 */
	public List<String> build() throws Exception
	{		
		if(request == null) return null;
		Enumeration<String> paramKey = request.getParameterNames();
		
		List<String> retLst = new ArrayList<String>();	
		
		
		Map<String, Object> paramMap = (new RequestParamMapbuilder(request)).build();
		
		
		List<Set<String>> lst = build(paramMap.keySet());
		
		if(lst != null)
		{			
			for(Set<String> strSet : lst)
			{
				if(strSet!= null)
				{
					String [] strAr = new String[strSet.size()];
					int i = 0 ;
					for(String paramKeyStr : strSet)
					{
						strAr[i++] = paramKeyStr + "=" + paramMap.get(paramKeyStr); // 배열에 변수와 값을 밀어 넣는다.						
					}
					
					String qry = String.join("&", strAr);
					System.out.println(qry);
					retLst.add(qry);// 리스트에 쿼리를 밀어 넣는다.
				}
				
				
			}
		}
		
		return retLst;
	}
}
