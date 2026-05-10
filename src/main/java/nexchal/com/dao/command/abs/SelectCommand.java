package nexchal.com.dao.command.abs;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;

public abstract class SelectCommand extends AbstractCommand
{

	private String additionalSql;

	public SelectCommand(NcAbstractDAO dao, CommandProps props)
	{
		// TODO Auto-generated constructor stub
		super(dao, props);
	}

	public String getAdditionalSql()
	{
		if (additionalSql == null)
			return "";
		return additionalSql;
	}

	public void setAdditionalSql(String additionalSql)
	{
		this.additionalSql = additionalSql;
	}

}
