package nexchal.com.util;

import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Set;

public class CollectionTransformer
{
	public static Set<Object> EnumerationToSet(Enumeration<Object> enumeration)
	{
		Set<Object> ret = new LinkedHashSet<Object>();
		while(enumeration.hasMoreElements())
		{
			ret.add(enumeration.nextElement());
		}
		
		return ret;
	}
}
