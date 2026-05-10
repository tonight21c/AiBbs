package nexchal.com.util.cache;

import java.util.Collection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Repository;

@Repository("cacheEvictor")
public class CacheEvictor
{
	@Autowired
	private CacheManager cacheManager;
	
	private static final Logger logger = LoggerFactory.getLogger(CacheEvictor.class);

	/**
	 * 캐시이름을 활용하여 캐시를 삭제한다.
	 * 
	 * @param cacheName
	 */
	public void evictCache(String cacheName)
	{
		Cache cache = cacheManager.getCache(cacheName);
		cache.clear();
		
		logger.info(cacheName + " has been cleared");
	}

	/**
	 * 모든 캐시를 삭제한다.
	 */
	public void evictAllCaches()
	{
		Collection<String> caches = cacheManager.getCacheNames();
		for (String cacheName : caches)
		{
			cacheManager.getCache(cacheName).clear();
			logger.info(cacheName + " has been cleared");
		}
	}

}
