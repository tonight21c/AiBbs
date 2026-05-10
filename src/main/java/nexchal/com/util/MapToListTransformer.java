package nexchal.com.util;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MapToListTransformer
{
	private String keyName;
	private String valueName;
	
	private static final Logger logger = LoggerFactory.getLogger(MapToListTransformer.class);
	

	public MapToListTransformer(String keyName, String valueName)
	{
		// TODO Auto-generated constructor stub
		this.keyName = keyName;
		this.valueName = valueName;
	}

	/**
	 * 리스트를 map으로 변환한다.
	 * @param list
	 * @return
	 */
	public Map<String, Object> transform(List<Map<String, Object>> list)
	{
		Map<String,Object> ret = null;
		if(list != null && list.size() > 0)
		{
			ret = new LinkedHashMap<String,Object>();
			for(Map<String,Object> tmp : list)
			{
//				logger.info("tmp : " + tmp);
				Object innerKey = tmp.get(keyName);
				if(innerKey != null) ret.put(tmp.get(keyName).toString(), tmp.get(valueName));				
			}
		}
		
//		logger.info("transform : " + ret);
		
		return ret;
	}

}
