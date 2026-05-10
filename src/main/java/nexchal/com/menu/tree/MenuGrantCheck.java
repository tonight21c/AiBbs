package nexchal.com.menu.tree;

import java.util.List;

import nexchal.com.auth.UserAuth;
import nexchal.com.menu.MenuMap;

public interface MenuGrantCheck
{	
	public boolean isAuthenticated(List<MenuMap> menuLst, List<UserAuth> memberAuth);
}
