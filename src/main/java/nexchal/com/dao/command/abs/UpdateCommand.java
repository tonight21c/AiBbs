package nexchal.com.dao.command.abs;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.util.CommandUtil;
import nexchal.com.dao.command.util.UpdateSetSetter;
import nexchal.com.mvc.cntlr.meta.TblNmExtractor;
import nexchal.com.dao.command.util.UdWhereExpSetter;

import javax.servlet.http.HttpServletRequest;

import org.apache.ibatis.jdbc.SQL;

public class UpdateCommand extends CUDCommand
{
	private final HttpServletRequest request;
	public UpdateCommand(NcAbstractDAO dao, CommandProps props, HttpServletRequest request)
	{
		super(dao, props);
		this.request = request;
		// TODO Auto-generated constructor stub
	}

	@Override
	public Integer execute() throws Exception
	{
		// TODO Auto-generated method stub

		SQL sql = buildSQLObj();
//		LOGGER.debug(sql.toString());
		return getDao().queryUpdate(sql.toString());
	}

	@Override
	public SQL buildSQLObj() throws Exception
	{
		// TODO Auto-generated method stub

		SQL sql = new SQL();

		// 테이블 명 설정				
		String tblNm = getProps().getTblName();		
		sql.UPDATE(tblNm);

		// update set 절 설정
		CommandUtil updateSetSetter = new UpdateSetSetter(sql, request);
		updateSetSetter.action(getProps());

		// where 절 설정
		CommandUtil whereExpAdder = new UdWhereExpSetter(sql);
		whereExpAdder.action(getProps());

		return sql;
	}

}
