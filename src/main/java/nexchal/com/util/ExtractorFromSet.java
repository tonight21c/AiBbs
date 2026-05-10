package nexchal.com.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ExtractorFromSet
{
	private final List<Map<String,Object>> lst;
	public ExtractorFromSet(final List<Map<String,Object>> lst)
	{
		this.lst = lst;
	}
	
	public List<Object> extractSpecificFieldValues(String keyName)
	{
		List<Object> ret = new ArrayList<Object>();
		if(lst != null && lst.size() > 0)
		{
			for(Map<String,Object> tmp : lst)
			{
				ret.add(tmp.get(keyName));
			}
		}
			
		return ret;
	}
}
