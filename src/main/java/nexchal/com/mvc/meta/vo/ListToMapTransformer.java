package nexchal.com.mvc.meta.vo;

import java.util.List;
import java.util.Map;

public abstract class ListToMapTransformer <T>
{
	protected List<T> list;	
	

	protected ListToMapTransformer(List<T> list)
	{
		this.list = list;
	}

	/**
	 * 리스트를 map으로 변환한다.
	 * @param list
	 * @return
	 */
	public abstract Map<String, Object> transform();
}
