package nexchal.com.func;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ListMerger 
{
	private static final Logger logger = LoggerFactory.getLogger(ListMerger.class);
	
	/**
	 * 맵의 키셋을 가져와서 순환 반복하여 체크한다.
	 * @param map
	 * @param searchStr
	 * @return
	 */
	public static List<Map<String,Object>> mergeLists(List<Map<String,Object>> dst, List<Map<String,Object>> src) throws Exception
	{
		if( src == null && dst == null) throw new Exception("List is null");
		if( src.size() == 0 && dst == null) throw new Exception("List'size is zero");
		if( src == null && dst.size() == 0) throw new Exception("List'size is zero");
		
		if(src == null || src.size() == 0) return dst;
		if(dst == null || dst.size() == 0) return src;
		
		for(Map<String,Object> srcObj : src)
		{
			dst.add(srcObj);
		}
		
		return dst;
	}
}
