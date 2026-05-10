package egovframework.com.cmm.util;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.ResourceBundle;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.PropertiesLoaderUtils;
import org.springframework.core.io.support.ResourcePatternResolver;

/**
 * @Class Name : EgovWildcardReloadableResourceBundleMessageSource
 * @Description : 다국어 properties 파일을 팩키지 구조의 폴더로 읽어드리는 MessageSource
 * @Modification Information
 * @ @ 수정일 수정자 수정내용 @ ------- -------- --------------------------- @ 2016.06.10
 *   장동한 최초 생성
 *
 * @author 2016 표준프레임워크 유지보수 장동한
 * @since 2016.06.10
 * @version 1.0
 * @see
 *
 */

public class EgovWildcardReloadableResourceBundleMessageSource extends org.springframework.context.support.ReloadableResourceBundleMessageSource
{
	private ResourcePatternResolver resourcePatternResolver = new PathMatchingResourcePatternResolver();

	private static final Logger logger = LoggerFactory.getLogger(EgovWildcardReloadableResourceBundleMessageSource.class);

	public void setEgovBasenames(String... basenames)
	{
//		logger.info("setEgovBasenames Called");
		if (basenames != null)
		{
			List<String> baseNames = new ArrayList<String>();
			for (int i = 0; i < basenames.length; i++)
			{

				String basename = StringUtils.trimToEmpty(basenames[i]);
				if (basename.indexOf("classpath:/") > -1 && basename.contains("*"))
				{					
					pushWildCardResources(baseNames, basename);
				}
				else if (basename.indexOf("classpath:/") > -1)
				{
					
					baseNames.add(basename);
				} 
				else if (StringUtils.isNotBlank(basename))
				{
					pushWildCardResources(baseNames, basename);
				}

			}

			logger.debug("EgovWildcardReloadableResourceBundleMessageSource>>basenames>[" + baseNames + "}");
			setBasenames(baseNames.toArray(new String[baseNames.size()]));
		}
	}

	private void pushWildCardResources(List<String> toSrcLst, String basename)
	{
		try
		{

			Resource[] resources = resourcePatternResolver.getResources(basename);

//			logger.info("basename : " + basename);
//			logger.info("resources Length : " + resources.length);

			for (int j = 0; j < resources.length; j++)
			{
				Resource resource = resources[j];
				String uri = resource.getURI().toString();
				String baseName = null;

				if (uri.indexOf(".properties") == -1)
				{
					continue;
				}

				if (resource instanceof FileSystemResource)
				{
					baseName = "classpath:" + StringUtils.substringBetween(uri, "/classes/", ".properties");
					baseName = baseName.substring(0, baseName.indexOf("_"));
					baseName = baseName.replaceAll("classpath:", "classpath:/");
					if (toSrcLst.indexOf(baseName) > -1)
					{
						continue;
					}
					;

				} else if (resource instanceof ClassPathResource)
				{
					baseName = StringUtils.substringBefore(uri, ".properties");
					baseName = baseName.substring(0, baseName.indexOf("_"));
					baseName = baseName.replaceAll("classpath:", "classpath:/");
				} else if (resource instanceof UrlResource)
				{
					baseName = "classpath:" + StringUtils.substringBetween(uri, ".jar!/", ".properties");
					baseName = baseName.substring(0, baseName.indexOf("_"));
					baseName = baseName.replaceAll("classpath:", "classpath:/");
				}

//				logger.info("baseName : " + baseName);

				if (baseName != null)
				{
					String fullName = processBasename(baseName);
					// logger.info("fullName: " + fullName);
					toSrcLst.add(fullName);
				}
			}
		} 
		catch (IOException e)
		{
			logger.debug("No message source files found for basename " + basename + ".");
		}
	}

	String processBasename(String baseName)
	{
		String prefix = StringUtils.substringBeforeLast(baseName, "/");
		String name = StringUtils.substringAfterLast(baseName, "/");
		do
		{
			name = StringUtils.substringBeforeLast(name, "_");
		} while (name.contains("_"));
		return prefix + "/" + name;
	}

	/**
	 * 모든 message properties 에 적혀있는 모든 코드를 가져온다.
	 * 
	 * @return
	 */
	public Set<String> getAllCodes()
	{
		Set<String> keys = new HashSet<>();
		

		for (String base : getBasenameSet())
		{
			// basename 에 확장자/언더스코어/경로 변형이 붙은 모든 파일 매칭
			// 예: classpath*:messages*.properties, classpath*:i18n/common*.properties

			String pattern = base + (base.endsWith("*") ? "" : "*.properties");

			try
			{
//				logger.info("pattern : " + pattern);
				Resource[] resources = resourcePatternResolver.getResources(pattern);
				for (Resource res : resources)
				{
//					logger.info("res : " + res.getFilename());
					if (res.isFile())
					{
						Properties props = PropertiesLoaderUtils.loadProperties(res); // UTF-8도 처리 가능

						for (String key : props.stringPropertyNames())
						{
							keys.add(key);
						}
					}
				}
			} catch (Exception e)
			{
				// 필요하면 로그만 남기고 계속
				e.printStackTrace();
			}
		}
		return keys;
	}
}