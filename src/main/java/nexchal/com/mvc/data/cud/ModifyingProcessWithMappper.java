package nexchal.com.mvc.data.cud;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.meta.MapperSelector;
import nexchal.com.mvc.meta.vo.SqlMapVO;

/**
 * Sql mapper 로 데이터 변경하는 프로세스를 담당한다.
 * 
 * @author tonig
 *
 */
public class ModifyingProcessWithMappper
{

	private static final Logger logger = LoggerFactory.getLogger(ModifyingProcessWithMappper.class);

	private final CntlrCom controller;
	private MapperSelector sqlMapSelector;
	private List<SqlMapVO> sqlMapperLst;

	public ModifyingProcessWithMappper(final CntlrCom controller)
	{
		this.controller = controller;
	}

	/**
	 * url 과 클래스 타입을 활용하여 수행할 sql 목록들을 활용하여 수정 sql 문을 수행한다.
	 */
	@SuppressWarnings("unchecked")
	public void updateData(Map<String, Object> paramMap) throws Exception
	{
		logger.info(this.getClass() + "::updateData terminate");

		NcAbstractDAO dao = controller.getDao();

		// logger.info("command : " + command);

		if(sqlMapSelector == null) sqlMapSelector = new MapperSelector();
		if(sqlMapperLst == null) sqlMapperLst = sqlMapSelector.select(controller, "U");

		// 해당 url 에 맞는 tbl 목록을 가져와서 반복하여 데이터를 가져온다.
		if (sqlMapperLst != null)
		{
			for (SqlMapVO tmp : sqlMapperLst)
			{
				String sql_id = tmp.getSqlmapId();
				dao.update(sql_id, paramMap);
			}

		}

		logger.info(this.getClass() + "::updateData terminate");
	}
	
	
	
	public void updateData(List<Map<String, Object>> paramMap) throws Exception
	{
		logger.info(this.getClass() + "::updateData terminate");

		if(paramMap!= null && paramMap.size() > 0)
		{
			for(Map<String,Object> tmp : paramMap)
			{
				updateData(tmp);
			}
		}
	}

}
