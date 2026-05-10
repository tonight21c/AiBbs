package nexchal.com.dao;

import java.sql.Connection;
import java.sql.ResultSet;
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
public class QueryStrLstBuilder 
{
	/**
	 * db connection 객체
	 */
	private final Connection conn;	
	private static final Logger logger = LoggerFactory.getLogger(QueryStrLstBuilder.class);
	
	/**
	 * 
	 * @param conn
	 * @param rs
	 * @param stmt
	 */
	public QueryStrLstBuilder(final Connection conn)
	{
		this.conn = conn;		
		
	}
	
	/**
	 * select 쿼리를 활용한 각종 데이터 list 를 리턴한다.
	 * 
	 * @param sql
	 * @return
	 * @throws Exception
	 */
	public List<String> build(String sql) throws Exception
	{

		Statement stmt = conn.createStatement();
		// 쿼리 실행 및 resultset 가져오기
		ResultSet rs = null;

		Exception throwException = null;

		List<String> result = new CopyOnWriteArrayList<String>();

		try
		{
			result = resultSetToStrList(stmt, rs, sql);
		} 
		catch (Exception e)
		{
			throwException = e; // 일단 리소스를 종료해야 하므로 외부의 exception 변수 할당
			logger.error(e.getMessage());
		} finally
		{
			// 리소스 할당되어 있으면 무조건 종료해야 할 것
			ResourceReleasingObj.getInstance().release(stmt, conn, rs);
		}

		// 할당된 리소스는 무조건 종료해야 하기 때문에 일단 종료하고 외부의 예외를 던진다.
		if (throwException != null)
			throw throwException;

		return result;
	}
	
	/**
	 * 쿼리를 수행해서 만들어진 결과를 list에 담는다.(String)
	 * @param stmt
	 * @param rs
	 * @param sql
	 * @return
	 * @throws Exception
	 */
	private List<String> resultSetToStrList(Statement stmt, ResultSet rs, String sql) throws Exception
	{
		List<String> result = new CopyOnWriteArrayList<String>();		
		// 쿼리 실행 및 resultset 가져오기
		rs = stmt.executeQuery(sql);
		
		while (!rs.isClosed() && rs.next()) // result set 순환 반복
		{
			String resObj = null; // string null 로 초기화
			// 필드명을 통한 map 세팅
			for (int i = 1; i <= rs.getMetaData().getColumnCount(); i++)
			{
				resObj = rs.getObject(i).toString();
			}
			result.add(resObj);
		}
		return result;
	} 
}
