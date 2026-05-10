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
public class UpdDataProcess extends CUDDataProcess
{
	private static final Logger logger = LoggerFactory.getLogger(UpdDataProcess.class);

	
	

	public UpdDataProcess(CntlrCom controller)
	{
		super(controller);
	}
	

	/**
	 * url 과 클래스 타입을 활용하여 조회할 테이블 목록을 가져온다.
	 */
	@SuppressWarnings("unchecked")
	public void updateData(Map<String, Object> paramMap) throws Exception
	{
		CntlrCom controller = getConCntlrCom();
		NcAbstractDAO dao = controller.getDao();
		setTblCud("U");
		
		HttpServletRequest request = controller.getRequest();

		
		List<CommandProps> propsLst = getPropsLst();

		for (CommandProps props : propsLst)
		{

			props.setParamMap(paramMap);

			CUDCommand command = dao.createUpdateCommand(props, request);
			// logger.info("command : " + command);
			command.execute();
		}

		logger.info(this.getClass() + "::updateData terminate");

		
	}

	/**
	 * 여러개의 Lst를 담을 시 한꺼번에 sql을 수행한다.
	 * @param paramMapLst
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	public void updateData(List<Map<String, Object>> paramMapLst) throws Exception
	{
		CntlrCom controller = getConCntlrCom();
		NcAbstractDAO dao = controller.getDao();
		setTblCud("U");

		// 추적하기 위한 request 객체가 핊요
		HttpServletRequest request = controller.getRequest();
		
		List<CommandProps> propsLst = getPropsLst();

		for (CommandProps props : propsLst)
		{

			for (Map<String, Object> paramMap : paramMapLst)
			{
				props.setParamMap(paramMap);

				CUDCommand command = dao.createUpdateCommand(props, request);
				// logger.info("command : " + command);
				command.execute();
			}
			
		}

		logger.info(this.getClass() + "::updateData terminate");

	}

}
