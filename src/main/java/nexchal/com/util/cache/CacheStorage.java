package nexchal.com.util.cache;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.stereotype.Repository;

@Repository("cacheStorage")
public class CacheStorage
{
	@Autowired
	private CacheManager cacheManager;
	
	private static final Logger logger = LoggerFactory.getLogger(CacheStorage.class);

		/**
	 * 
	 * @param cacheName
	 * @param key
	 * @param value
	 */
	public void putValue(String cacheName, Object key, Object value)
	{
		Cache cache = cacheManager.getCache(cacheName);
		if (cache != null)
		{
			cache.put(key, value); // 캐시 저장
			logger.info(key + " - Cache Saved");
		}
	}

	/**
	 * 
	 * @param cacheName
	 * @param key
	 * @return
	 */
	public <T> T getValue(String cacheName, Object key)
	{
		Cache cache = cacheManager.getCache(cacheName);
		if (cache != null)
		{
			logger.info(key + " - Cache Hit");
			Cache.ValueWrapper wrapper = cache.get(key);
			return (wrapper != null) ? (T)wrapper.get() : null;
		}
		return null;
	}
}
