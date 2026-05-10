package nexchal.com.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Db connection 을 받아 query 스트링 리스트를 조립하는 클래스
 * @author tonig
 *
 */
public class QueryUpdateObj 
{
	/**
	 * db connection 객체
	 */
	private final Connection conn;	
	private static final Logger logger = LoggerFactory.getLogger(QueryUpdateObj.class);
	
	/**
	 * 
	 * @param conn
	 * @param rs
	 * @param stmt
	 */
	public QueryUpdateObj(final Connection conn)
	{
		this.conn = conn;		
		
	}
	
	/**
	 * insert, update, delete 쿼리 실행 하여 수정한 값 가져오기.
	 * 
	 * @param sql
	 * @return
	 * @throws Exception
	 */
	public int update(String sql) throws Exception
	{
		Statement stmt = conn.createStatement();

		Exception throwException = null;

		int result = 0;		

		try
		{
			result = updateQry(stmt, sql);
		} catch (Exception e)
		{
			throwException = e; // 일단 리소스를 종료해야 하므로 외부의 exception 변수 할당
			logger.error(e.getMessage());
		} finally
		{
			// 리소스 할당되어 있으면 무조건 종료해야 할 것
			ResourceReleasingObj.getInstance().release(stmt, conn);
		}

		// 할당된 리소스는 무조건 종료해야 하기 때문에 일단 종료하고 외부의 예외를 던진다.
		if (throwException != null)
			throw throwException;

		return result;
	}
	
	
	/**
	 * update를 수행할 때 생성된 pk 값을 얻어야 한다.
	 * @param stmt
	 * @param sql
	 * @return
	 */
	private synchronized int updateQry(Statement stmt, String sql)
	{
		int generatedKey = 0;
		try
		{			
			// 쿼리 실행 및 resultset 가져오기

			generatedKey = stmt.executeUpdate(sql);		
			
			// 생성된 키값 가져오기
//			rs = stmt.getGeneratedKeys();
//
//			if (rs.next())
//			{
//				generatedKey = rs.getInt(1);
//				logger.info("generatedKey : " + generatedKey);
//			}
		} 
		catch (NullPointerException npe)
		{
			logger.debug(npe.getMessage());
		} 
		catch (SQLException e)
		{
			// TODO Auto-generated catch block
		} 
		finally
		{
//			try
//			{
//				if (rs != null && rs.getFetchSize() > 0 && !rs.isClosed())
//					rs.close();
//			} catch (SQLException e)
//			{
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
		}

		return generatedKey;
	}
}
