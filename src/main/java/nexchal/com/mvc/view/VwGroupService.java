package nexchal.com.mvc.view;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.abs.SelectCommand;

@Service("vwGroupService")
public class VwGroupService extends BizinfoContext
{
	@Cacheable(value="ViewInfo", key="{#props.paramMap}")
	public <T> T selectViewData(CommandProps props) throws Exception
	{
		// TODO Auto-generated method stub
		SelectCommand command = dao.createSingleSelectCommand(props);
		
		T data = command.execute();		

		if (data == null) throw new Exception("No view Info available");		
		
		
		return data;
	}

}
