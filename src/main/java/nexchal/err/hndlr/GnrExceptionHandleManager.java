package nexchal.err.hndlr;

import org.egovframe.rte.fdl.cmmn.exception.handler.ExceptionHandler;
import org.egovframe.rte.fdl.cmmn.exception.manager.AbstractExceptionHandleManager;
import org.egovframe.rte.fdl.cmmn.exception.manager.ExceptionHandlerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GnrExceptionHandleManager extends AbstractExceptionHandleManager implements ExceptionHandlerService 
{
	private static final Logger LOGGER = LoggerFactory.getLogger(GnrExceptionHandleManager.class);
	
	public GnrExceptionHandleManager()
	{
		// TODO Auto-generated constructor stub
		
		System.out.println("GnrExceptionHandleManager has been initialized");
		
	}

	@Override
	public boolean run(Exception exception) throws Exception
	{
		LOGGER.info(" DefaultExceptionHandleManager.run() ");
		LOGGER.info(" enableMatcher() : " + enableMatcher());
		
		// 매칭조건이 false 인 경우
		if (!enableMatcher())
		{
			return false;
		}
		for (String pattern : patterns)
		{
			LOGGER.debug("pattern = {}, thisPackageName = {}", pattern, thisPackageName);
			LOGGER.debug("pm.match(pattern, thisPackageName) = {}", pm.match(pattern, thisPackageName));
			if (pm.match(pattern, thisPackageName))
			{
				for (ExceptionHandler eh : handlers)
				{
					eh.occur(exception, getPackageName());
				}
				break;
			}
		}
		return true;
	}
}
