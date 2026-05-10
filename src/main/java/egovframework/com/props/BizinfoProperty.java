package egovframework.com.props;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Configuration
@PropertySource(value = {"classpath:/com/properties/globals.properties"})
public class BizinfoProperty 
{
	private static final Logger LOGGER = LoggerFactory.getLogger(BizinfoProperty.class);
	
	
	@Value("${MainDbmsInfo.daoBeanName}")
	private String daoBeanName;
	
	@Value("${Globals.fileStorePath}")
	private String fileStorePath;
	
	@Value("${Globals.posblAtchFileSize}")
	private int posblAtchFileSize;
	
	@Value("${Globals.addedOptions}")
	private boolean addedOptions;
	
	
	
	/**
	 * @see moebiz dao bean 값을 가져온다.
	 * @return
	 */
	public String getDaoBeanName()
	{
		return daoBeanName;
	}



	public String getFileStorePath()
	{
		return fileStorePath;
	}



	public boolean isAddedOptions()
	{
		return addedOptions;
	}



	public int getPosblAtchFileSize()
	{
		return posblAtchFileSize;
	}

	
}
