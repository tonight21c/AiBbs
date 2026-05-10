package nexchal.com.mvc;

import nexchal.com.mvc.cntlr.CntlrCom;

public abstract class MvcProcess
{
	protected final CntlrCom controller;
	
	protected MvcProcess(final CntlrCom controller)
	{
		this.controller = controller;
	}
	
	public CntlrCom getController()
	{
		return controller;
	}
}
