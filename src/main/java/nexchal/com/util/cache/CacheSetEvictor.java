package nexchal.com.util.cache;

import nexchal.com.var.CacheNames;

public class CacheSetEvictor
{
	public static void evictMenuCacheSet(CacheEvictor cacheEvictor)
	{
		cacheEvictor.evictCache( CacheNames.MENU_LST);
		cacheEvictor.evictCache(CacheNames.HEADER_MENU_LST);
		cacheEvictor.evictCache(CacheNames.LEFT_MENU_LST);
		cacheEvictor.evictCache(CacheNames.MENU_NO);
		cacheEvictor.evictCache(CacheNames.MENU_LOCATION);		
	}
	
	public static void evictBbsCacheSet(CacheEvictor cacheEvictor)
	{
		cacheEvictor.evictCache(CacheNames.BBS_EXTRA_FIELD_LST);
		cacheEvictor.evictCache(CacheNames.BBS_MASTER);
		cacheEvictor.evictCache(CacheNames.BBS_MASTER_OPTN);
		cacheEvictor.evictCache(CacheNames.BBS_USE);
		
	}
}
