package nexchal.com.mvc.data.cud;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.abs.CUDCommand;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.dao.command.CommandProps;

/**
 * 
 * @author tonig
 *
 */
public class DelDataProcess extends CUDDataProcess
{

	private static final Logger logger = LoggerFactory.getLogger(DelDataProcess.class);

	public DelDataProcess(CntlrCom controller)
	{
		super(controller);
	}
	

	/**
	 * url 과 클래스 타입을 활용하여 조회할 테이블 목록을 가져온다.
	 */
	@SuppressWarnings("unchecked")
	public int deleteData(Map<String, Object> paramMap) throws Exception
	{
		CntlrCom controller = getConCntlrCom();
		NcAbstractDAO dao = controller.getDao();
		setTblCud("D");

		int resutlCnt = 0;
		
		List<CommandProps> propsLst = getPropsLst();

		for (CommandProps props : propsLst)
		{

			props.setParamMap(paramMap);

			CUDCommand command = dao.createDeleteCommand(props);
			// logger.info("command : " + command);
			resutlCnt += (int)command.execute();
		}

		logger.info(this.getClass() + "::deleteData terminate");
		
		return resutlCnt;

		
	}

	/**
	 * 여러개의 Lst를 담을 시 한꺼번에 sql을 수행한다.
	 * @param paramMapLst
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public int deleteData(List<Map<String, Object>> paramMapLst) throws Exception
	{
		CntlrCom controller = getConCntlrCom();
		NcAbstractDAO dao = controller.getDao();
		setTblCud("D");

		int resutlCnt = 0;
		List<CommandProps> propsLst = getPropsLst();

		for (CommandProps props : propsLst)
		{

			for (Map<String, Object> paramMap : paramMapLst)
			{
				props.setParamMap(paramMap);

				CUDCommand command = dao.createDeleteCommand(props);
				// logger.info("command : " + command);
				resutlCnt += (int)command.execute();
			}
			
		}

		logger.info(this.getClass() + "::deleteData terminate");
		return resutlCnt;
	}

}
