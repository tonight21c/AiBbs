package nexchal.com.dao.command.abs;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.SqlCommand;
import nexchal.com.util.StringUtil;

public abstract class AbstractCommand extends CommandTreeNode implements SqlCommand
{
	protected CommandProps props;
	protected NcAbstractDAO dao;

	public AbstractCommand(NcAbstractDAO dao, CommandProps props)
	{
		// TODO Auto-generated constructor stub
		this.dao = dao;
		this.props = props;
	}

	@Override
	public String toString()
	{
		// TODO Auto-generated method stub
		String ret = null;

		try
		{
			String alias = getProps().getAlias();

			String innerAlias = StringUtil.isNullToString(alias);
			ret = buildSQLObj().toString();
			ret = "( " + ret + ") " + innerAlias + " ";
		} 
		catch (Exception e)
		{
			e.printStackTrace();
		}

		return ret;
	}

	public CommandProps getProps()
	{
		return props;
	}


	public NcAbstractDAO getDao()
	{
		return dao;
	}
}
