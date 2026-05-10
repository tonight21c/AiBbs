package nexchal.com.cubrid.func;

/**
 * 반드시 패키지 선언부를 제거하고 업로드 해야 할 것
 * @author tonig
 *
 */
public class CubridStrFunc {
	public static String toCamelCase(String src)
	{
		String[] parts = src.split("_");
		String camelCaseString = "";
		for (int i = 0 ; i < parts.length; i++)
		{
			String part = parts[i];
			if(i == 0) {
				camelCaseString += part.toLowerCase();
				continue;
			}
			camelCaseString = camelCaseString + toProperCase(part);
		}
		return camelCaseString;
	}

	public static String toProperCase(String s) {
		return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
	}
}
