package nexchal.com.func;

import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MapKeyChecker 
{
	private static final Logger logger = LoggerFactory.getLogger(MapKeyChecker.class);
	
	/**
	 * 맵의 키셋을 가져와서 순환 반복하여 체크한다.
	 * @param map
	 * @param searchStr
	 * @return
	 */
	public static boolean containsKeyString(Map<String,?> map, String searchStr)
	{
		if(map == null) return false;
		if(searchStr == null || "".equals(searchStr)) return false;
		
		Set<String> keySet = map.keySet();		
		
//		logger.info("containsKeyString in");
		
		for(String key : keySet)
		{			
			//logger.info("key : " + key);
			//logger.info("searchStr : " + searchStr);
			//logger.info("key.contains(searchStr) : " + key.contains(searchStr));
			if(key.contains(searchStr)) return true;
		}	
		
		return false;
	}
}
