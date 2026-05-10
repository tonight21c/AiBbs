package nexchal.com.var;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Configuration
@PropertySource(value = {"classpath:/nexchal/properties/nexchal.properties"})
public class NcProperty 
{
	private static final Logger LOGGER = LoggerFactory.getLogger(NcProperty.class);	
	
	@Value("${Globals.pageUnit}")
	private String pageUnit;
	
	@Value("${Globals.pageSize}")
	private String pageSize;


	/**
	 * page 당 목록 개수를 세팅한다. properties pageUnit
	 * @return
	 */
	public int getPageUnit()
	{
		if(pageUnit == null) return 0;
		return Integer.parseInt(pageUnit);
	}

	/**
	 * @see
	 * @return
	 */
	public int getPageSize()
	{
		if(pageSize == null) return 0;
		return Integer.parseInt(pageSize);
	}
}
