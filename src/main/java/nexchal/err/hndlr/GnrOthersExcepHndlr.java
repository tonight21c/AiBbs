package nexchal.err.hndlr;


import org.egovframe.rte.fdl.cmmn.exception.handler.ExceptionHandler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GnrOthersExcepHndlr implements ExceptionHandler {

	private static final Logger LOGGER = LoggerFactory.getLogger(GnrOthersExcepHndlr.class);

    @Override
	public void occur(Exception exception, String packageName) {
    	LOGGER.error(packageName, exception);
    }
}
