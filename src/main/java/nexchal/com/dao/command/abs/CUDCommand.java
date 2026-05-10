package nexchal.com.dao.command.abs;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;

public abstract class CUDCommand extends AbstractCommand
{
	public CUDCommand(NcAbstractDAO dao, CommandProps props)
	{
		super(dao, props);
		// TODO Auto-generated constructor stub
	}

	private static final Logger logger = LoggerFactory.getLogger(CUDCommand.class);
}
