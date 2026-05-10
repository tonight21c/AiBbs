package nexchal.com.dao;

import java.sql.Connection;
import java.sql.SQLException;

import javax.servlet.http.HttpServletRequest;

import org.apache.ibatis.session.SqlSessionFactory;

import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.CUDCommand;
import nexchal.com.dao.command.abs.SelectCommand;
import nexchal.com.dao.command.cubrid.CubridNextValGenerator;
import nexchal.com.dao.command.cubrid.CubridSingleSelectCommand;
import nexchal.com.dao.command.abs.DeleteCommand;
import nexchal.com.dao.command.abs.InsertCommand;
import nexchal.com.dao.command.abs.NextvalGenerator;
import nexchal.com.dao.command.abs.UpdateCommand;
import nexchal.com.dao.command.cubrid.FullSelectCommand;
import nexchal.com.dao.command.cubrid.PagingSelectCommand;
import nexchal.com.dao.command.cubrid.SingleColumnFullSelectCommand;
import nexchal.com.dao.command.cubrid.SingleColumnSelectCommand;
import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.commons.dbcp2.PoolableConnectionFactory;
import org.apache.commons.dbcp2.PoolingConnection;

/**
 * Factory Method 패턴을 활용한다.
 * @author tonig
 *
 */
public class CubridDAO extends NcAbstractDAO
{		
	private BasicDataSource dataSource;
	private PoolingConnection poolConnection;
	
	public CubridDAO(SqlSessionFactory sqlSession, BasicDataSource dataSource) {
		// TODO Auto-generated constructor stub
		super.setSqlSessionFactory(sqlSession);
		System.out.println("CubridDAO Contructor called");
		this.dataSource = dataSource;
	}	

	@Override
	public SelectCommand createPagingSelectCommand(CommandProps props)
	{
		// TODO Auto-generated method stub
		return new PagingSelectCommand(this, props);
	}

	@Override
	public CUDCommand createDeleteCommand(CommandProps props)
	{
		// TODO Auto-generated method stub
		return new DeleteCommand(this, props);
	}

	@Override
	public CUDCommand createUpdateCommand(CommandProps props, HttpServletRequest request)
	{
		// TODO Auto-generated method stub
		return new UpdateCommand(this, props, request);
	}

	@Override
	public CUDCommand createInsertCommand(CommandProps props, HttpServletRequest request)
	{
		// TODO Auto-generated method stub
		return new InsertCommand(this, props, request);
	}

	@Override
	public SelectCommand createSingleSelectCommand(CommandProps props)
	{
		// TODO Auto-generated method stub
		return new CubridSingleSelectCommand(this, props);
	}

	@Override
	public SelectCommand createSingleColumnSelectCommand(CommandProps props)
	{
		// TODO Auto-generated method stub
		return new SingleColumnSelectCommand(this, props);
	}

	@Override
	public SelectCommand createFullSelectCommand(CommandProps props) {
		// TODO Auto-generated method stub
		return new FullSelectCommand(this, props);
	}

	@Override
	public SelectCommand createSingleColumnFullSelectCommand(CommandProps props) {
		// TODO Auto-generated method stub
		return new SingleColumnFullSelectCommand(this, props);
	}

	@Override
	public NextvalGenerator createNextValGeneratorr(String sequenceName)
	{
		// TODO Auto-generated method stub
		return new CubridNextValGenerator(this, sequenceName);
	}

	/**
	 * @desc dataSource로 부터  dbconnection 가져오기
	 * dbcp 기능을 구현하고 있어 풀로부터 dbconnection을 가져온다.
	 */
	@Override
	protected Connection getConnFrmDataSource() throws SQLException
	{
		// TODO Auto-generated method stub
		if(dataSource == null)  // datasource가 초기화 되지 않을 시
		{
			throw new SQLException("DataSources is not available");		
		}		
		return dataSource.getConnection();
	}

	

}
