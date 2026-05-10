package nexchal.com.dao.command.abs;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.util.CommandUtil;
import nexchal.com.dao.command.util.ValuesSetter;
import nexchal.com.mvc.cntlr.meta.TblNmExtractor;

import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.ibatis.jdbc.SQL;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InsertCommand extends CUDCommand
{	
	private final HttpServletRequest request;
	public InsertCommand(NcAbstractDAO dao, CommandProps props , HttpServletRequest request)
	{
		super(dao, props);
		this.request = request;
		// TODO Auto-generated constructor stub
	}

	private static final Logger logger = LoggerFactory.getLogger(InsertCommand.class);	


	@Override
	public Integer execute() throws Exception
	{
		// TODO Auto-generated method stub

		SQL sql = buildSQLObj();

		logger.debug(sql.toString());
		return getDao().queryUpdate(sql.toString());
	}

	@Override
	public SQL buildSQLObj() throws Exception
	{
		// TODO Auto-generated method stub
		SQL sql = new SQL();
		
		// 테이블 명 넣기 insert into ${tblNm}		
		String tblNm = getProps().getTblName();		
		
		sql.INSERT_INTO(tblNm);		
		
		Map<String, Object> valueMap = getProps().getParamMap();

		// valueMap 이 빈값으로 들어올 시
		if (valueMap == null)
			throw new NullPointerException("ModifyValueMap is Null");
		
		// values 절 세팅
		CommandUtil valuesSetter = new ValuesSetter(sql, request);		
		valuesSetter.action(getProps());
		
		return sql;
	}
}
