package nexchal.com.mvc.data.cud;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.CUDCommand;

import nexchal.com.mvc.cntlr.CntlrCom;

/**
 * 
 * @author tonig
 *
 */
public class InsDataProcess extends CUDDataProcess
{
	private static final Logger logger = LoggerFactory.getLogger(InsDataProcess.class);

	public InsDataProcess(CntlrCom controller)
	{		
		super(controller);
	}

	/**
	 * url 과 클래스 타입을 활용하여 조회할 테이블 목록을 가져온다.
	 */
	@SuppressWarnings("unchecked")
	public int insertData(Map<String, Object> paramMap) throws Exception
	{
		CntlrCom controller = getConCntlrCom();
		NcAbstractDAO dao = controller.getDao();
		setTblCud("C");
		
		List<CommandProps> propsLst = getPropsLst();
		
		HttpServletRequest reuqst = controller.getRequest();

		int generatedKey = 0;

		for (CommandProps props : propsLst)
		{

			props.setParamMap(paramMap);

			CUDCommand command = dao.createInsertCommand(props, reuqst);
			// logger.info("command : " + command);
			generatedKey = command.execute();
		}

		logger.info(this.getClass() + "::insertData terminate");

		return generatedKey;
	}

	/**
	 * 여러개의 Lst를 담을 시 한꺼번에 sql을 수행한다.
	 * @param paramMapLst
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public int insertData(List<Map<String, Object>> paramMapLst) throws Exception
	{
		CntlrCom controller = getConCntlrCom();
		NcAbstractDAO dao = controller.getDao();
		setTblCud("C");

		int generatedKey = 0;
		
		List<CommandProps> propsLst = getPropsLst();
		HttpServletRequest reuqst = controller.getRequest();

		for (CommandProps props : propsLst)
		{
			for (Map<String, Object> paramMap : paramMapLst)
			{
				props.setParamMap(paramMap);

				CUDCommand command = dao.createInsertCommand(props, reuqst);
				// logger.info("command : " + command);
				int tmpGeneratedKey = command.execute();
				generatedKey += tmpGeneratedKey;
			}
		}

		logger.info(this.getClass() + "::insertData terminate");

		return generatedKey;
	}

}
