package nexchal.com.mvc.view;

import org.springframework.ui.ModelMap;
public interface CtrlrVwFac
{	
	public <T> T buildLayout(ModelMap model) throws Exception;
}
