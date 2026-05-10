package nexchal.com.dao.command.cubrid;

import java.util.List;

import org.apache.ibatis.jdbc.SQL;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.abs.NextvalGenerator;
import nexchal.com.var.MetaDataConf;

/**
 * cubrid 전용 시퀀스 다음값을 가져오는 클래스
 * -- tibero나 오라클일 경우 다른 클래스를 구현한다.
 * @author tonig
 *
 */
public class CubridNextValGenerator extends NextvalGenerator
{
	private final String sequenceName;

	/**
	 * dao 객체와 sequence 명을 활용하여 객체를 생성한다.
	 * @param dao
	 * @param sequenceName
	 */
	public CubridNextValGenerator(NcAbstractDAO dao, final String sequenceName)
	{
		super(dao, null);
		
		this.sequenceName = sequenceName;
		// TODO Auto-generated constructor stub
	}

	/**
	 * sequence 다음 값을 가져온다.
	 */
	@Override
	public String execute() throws Exception
	{
		// TODO Auto-generated method stub
		
		SQL sql = buildSQLObj();
		
		List<String> nextValLst = dao.queryStrList(sql.toString());
		
		if(nextValLst.size() > 0) return nextValLst.get(0);
		
		return null;
	}

	
	/**
	 * 
	 */
	@Override
	public SQL buildSQLObj() throws Exception
	{
		// TODO Auto-generated method stub				
		
		SQL sql = new SQL();
		sql.FROM( MetaDataConf.CUBRID_DUMMY_TBL_NAME);
		
		sql.SELECT(sequenceName+".nextVal");
		
		return sql;
	}

}
