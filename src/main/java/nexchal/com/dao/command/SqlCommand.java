package nexchal.com.dao.command;

import org.apache.ibatis.jdbc.SQL;

public interface SqlCommand 
{
	public <T> T execute() throws Exception;	
	public SQL buildSQLObj() throws Exception;
	
}
