package nexchal.com.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * 자원반환 객체 클래스
 * @author tonig
 * SingleTern 패털 활용
 */
public class ResourceReleasingObj
{
	private static ResourceReleasingObj obj;
	
	private ResourceReleasingObj () {}
	
	/**
	 * 
	 * @return
	 */
	public static ResourceReleasingObj getInstance()
	{
		if(obj == null) obj = new ResourceReleasingObj();
		return obj;
	}
	
	/**
	 * 단순 업데이트 쿼리 이후 stmt, connection 자원 반환
	 * @param stmt
	 * @param conn
	 * @throws Exception
	 */
	public void release(Statement stmt, Connection conn) throws Exception
	{
		if (stmt != null)
			stmt.close();
		if (conn != null)			
			conn.close();
	}

	/**
	 * 연결해제 처리
	 * @param stmt
	 * @param conn
	 * @param rs
	 * @throws Exception
	 */
	public void release(Statement stmt, Connection conn, ResultSet rs) throws Exception
	{
		release(stmt, conn);
		if (rs != null)
			rs.close();
	}
}
