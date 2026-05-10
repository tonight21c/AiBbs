package nexchal.com.dao;

import java.sql.Connection;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.ibatis.session.SqlSessionFactory;

import egovframework.com.cmm.service.impl.EgovComAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.CUDCommand;
import nexchal.com.dao.command.abs.NextvalGenerator;
import nexchal.com.dao.command.abs.SelectCommand;
import nexchal.com.util.cache.CacheStorage;



/**
 * NcAbstract.java 클래스 EgovComAbstractDAO를 상속한다. 상속 할 수 없으면 소스 확인 필요.
 * 
 * @author 이승재
 * @since 2023. 10. 14.
 * @version 1.0
 */
public abstract class NcAbstractDAO extends EgovComAbstractDAO
{
	/**
	 * 입력 처리 SQL mapping 을 실행한다.
	 *
	 * @param queryId - 입력 처리 SQL mapping 쿼리 ID
	 *
	 * @return DBMS가 지원하는 경우 insert 적용 결과 count
	 */
	public void setSqlSessionFactory(SqlSessionFactory sqlSession)
	{		
		super.setSqlSessionFactory(sqlSession);
	}

	/**
	 * select 쿼리를 활용한 각종 데이터 list 를 리턴한다.
	 * 
	 * @param sql
	 * @return
	 * @throws Exception
	 */
	public List<Map<String, Object>> queryObjectList(String sql) throws Exception
	{
		// datasource로 부터 연결객체 가져오기
		Connection conn = getConnFrmDataSource();
		QueryObjLstBuilder builder = new QueryObjLstBuilder(conn);

		return builder.build(sql);
	}

	/**
	 * select 쿼리를 활용한 각종 데이터 list 를 리턴한다.
	 * 
	 * @param sql
	 * @return
	 * @throws Exception
	 */
	public List<String> queryStrList(String sql) throws Exception
	{
		// datasource로 부터 연결객체 가져오기
		Connection conn = getConnFrmDataSource();
		QueryStrLstBuilder builder = new QueryStrLstBuilder(conn);

		return builder.build(sql);
	}

	

	/**
	 * insert, update, delete 쿼리 실행 하여 수정한 값 가져오기.
	 * 
	 * @param sql
	 * @return
	 * @throws Exception
	 */
	public int queryUpdate(String sql) throws Exception
	{
		Connection conn = getConnFrmDataSource();
		QueryUpdateObj obj = new QueryUpdateObj(conn);
		return obj.update(sql);
	}
	
	
	/**
	 * 단건조회 처리 SQL mapping 을 실행한다.
	 *
	 * @param queryId - 단건 조회 처리 SQL mapping 쿼리 ID
	 * @param parameterObject - 단건 조회 처리 SQL mapping 입력 데이터(key)를 세팅한 파라메터 객체(보통 VO 또는 Map)
	 *
	 * @return 결과 객체 - SQL mapping 파일에서 지정한 resultType/resultMap 에 의한 단일 결과 객체(보통 VO 또는 Map)
	 */
	public <T> T selectCachedOne(CacheStorage cacheStorage, String cacheName,String queryId, Object parameterObject) 
	{
		
		T cachedObject = cacheStorage.getValue(cacheName, queryId + "||" + parameterObject);
		
		if(cachedObject != null) return cachedObject;		
		
		cachedObject = selectOne(queryId, parameterObject);
		
		cacheStorage.putValue(cacheName, queryId + "||" + parameterObject, cachedObject);
		return cachedObject;
	}
	
	

	/**
	 * 리스트 조회 처리 SQL mapping 을 실행한다.
	 *
	 * @param queryId - 리스트 조회 처리 SQL mapping 쿼리 ID
	 * @param parameterObject - 리스트 조회 처리 SQL mapping 입력 데이터(조회 조건)를 세팅한 파라메터 객체(보통 VO 또는 Map)
	 *
	 * @return 결과 List 객체 - SQL mapping 파일에서 지정한  resultType/resultMap 에 의한 결과 객체(보통 VO 또는 Map)의 List
	 */
	public <E> List<E> selectCachedList(CacheStorage cacheStorage, String cacheName,String queryId, Object parameterObject) 
	{
		
		List<E> cachedObject = cacheStorage.getValue(cacheName, queryId + "||" + parameterObject);
		
		if(cachedObject != null) return cachedObject;		
		
		cachedObject = selectList(queryId, parameterObject);
		
		cacheStorage.putValue(cacheName, queryId + "||" + parameterObject, cachedObject);
		return cachedObject;
	}

	/**
	 * template factory 패턴을 사용하므로 하위 클래스에서 실제 구현하는 내용 확인 바람
	 * 예 : CubridDAO.java
	 * @param props
	 * @return
	 */
	
	public abstract SelectCommand createSingleSelectCommand(CommandProps props);

	public abstract SelectCommand createPagingSelectCommand(CommandProps props);

	public abstract SelectCommand createSingleColumnSelectCommand(CommandProps props);

	public abstract SelectCommand createSingleColumnFullSelectCommand(CommandProps props);

	public abstract SelectCommand createFullSelectCommand(CommandProps props);

	public abstract CUDCommand createDeleteCommand(CommandProps props);

	public abstract CUDCommand createUpdateCommand(CommandProps props, HttpServletRequest request);

	public abstract CUDCommand createInsertCommand(CommandProps props, HttpServletRequest request);
	
	public abstract NextvalGenerator createNextValGeneratorr(String sequenceName);
	
	/**
	 * 하위 DAO 에서 구현해야 함
	 * @return
	 * @throws SQLException
	 */
	protected abstract Connection getConnFrmDataSource() throws SQLException;
}
