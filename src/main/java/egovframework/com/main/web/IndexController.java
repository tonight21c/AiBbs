package egovframework.com.main.web;


import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;

import egovframework.com.cmm.BizinfoContext;
import egovframework.com.props.BizinfoPropertyService;
import nexchal.com.context.NullTest;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.menu.MenuService;
import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.tree.TreeBuilder;
import nexchal.com.tree.TreeNode;
import nexchal.com.tree.util.TreeTraverse;
import nexchal.com.tree.util.TreeTraverser;

@Controller
public class IndexController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(IndexController.class);

	@RequestMapping("/test.do")
	public void test(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		NullTest test = new NullTest();
		test.nullRefTest();
		throw new Exception("testsdafsdfasdf");
	}

	@RequestMapping("/transaction.do")
	public void transaction(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		NullTest test = new NullTest();
		test.nullRefTest();
		throw new Exception("testsdafsdfasdf");
	}

	@RequestMapping("/EgovPageLink.do")
	public String EgovPageLink(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		String ret = "";
		try
		{
			logger.debug("/cmm/main/mainPage.do opened");
			System.out.println("status code : " + response.getStatus());
			
//			EgovJdbcUserDetailsManager manager = new EgovJdbcUserDetailsManager();
//
//			manager.updateUser(null);
			
//			reloader.reload();

			SimpleCntlr facade = new SimpleCntlr(request, response, dao);
			ret = facade.action(model);
		} catch (Exception e)
		{
			e.printStackTrace();
		}
		return ret;
		
	}
	
	@RequestMapping("/cop/bbs/selectBoardList.do")
	public String selectBoardList(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		String ret = "";
		try
		{
			logger.debug("/cmm/main/mainPage.do opened");
			System.out.println("status code : " + response.getStatus());
			
//			EgovJdbcUserDetailsManager manager = new EgovJdbcUserDetailsManager();
//
//			manager.updateUser(null);
			
//			reloader.reload();

			SimpleCntlr facade = new SimpleCntlr(request, response, dao);
			ret = facade.action(model);
		} catch (Exception e)
		{
			e.printStackTrace();
		}
		return ret;
		
	}
	
	@RequestMapping("/uss/olh/faq/admin/FaqListInqire.do")
	public String FaqListInqire(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		String ret = "";
		try
		{
			logger.debug("/cmm/main/mainPage.do opened");
			System.out.println("status code : " + response.getStatus());
			
//			EgovJdbcUserDetailsManager manager = new EgovJdbcUserDetailsManager();
//
//			manager.updateUser(null);
			
//			reloader.reload();

			SimpleCntlr facade = new SimpleCntlr(request, response, dao);
			ret = facade.action(model);
		} catch (Exception e)
		{
			e.printStackTrace();
		}
		return ret;
		
	}
	
	@RequestMapping("/uss/olh/qna/QnaListInqire.do")
	public String QnaListInqire(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		String ret = "";
		try
		{
			logger.debug("/cmm/main/mainPage.do opened");
			System.out.println("status code : " + response.getStatus());
			
//			EgovJdbcUserDetailsManager manager = new EgovJdbcUserDetailsManager();
//
//			manager.updateUser(null);
			
//			reloader.reload();

			SimpleCntlr facade = new SimpleCntlr(request, response, dao);
			ret = facade.action(model);
		} catch (Exception e)
		{
			e.printStackTrace();
		}
		return ret;
		
	}
	
	@RequestMapping("/uss/olp/qnn/EgovQustnrRespondInfoManageList.do")
	public String EgovQustnrRespondInfoManageList(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		String ret = "";
		try
		{
			logger.debug("/cmm/main/mainPage.do opened");
			System.out.println("status code : " + response.getStatus());
			
//			EgovJdbcUserDetailsManager manager = new EgovJdbcUserDetailsManager();
//
//			manager.updateUser(null);
			
//			reloader.reload();

			SimpleCntlr facade = new SimpleCntlr(request, response, dao);
			ret = facade.action(model);
		} catch (Exception e)
		{
			e.printStackTrace();
		}
		return ret;
		
	}
	
	@RequestMapping("/uss/olp/qmc/EgovQustnrManageList.do")
	public String EgovQustnrManageList(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		String ret = "";
		try
		{
			logger.debug("/cmm/main/mainPage.do opened");
			System.out.println("status code : " + response.getStatus());
			
//			EgovJdbcUserDetailsManager manager = new EgovJdbcUserDetailsManager();
//
//			manager.updateUser(null);
			
//			reloader.reload();

			SimpleCntlr facade = new SimpleCntlr(request, response, dao);
			ret = facade.action(model);
		} catch (Exception e)
		{
			e.printStackTrace();
		}
		return ret;
		
	}
	
	@RequestMapping("/uss/olp/qtm/EgovQustnrTmplatManageList.do")
	public String EgovQustnrTmplatManageList(HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		String ret = "";
		try
		{
			logger.debug("/cmm/main/mainPage.do opened");
			System.out.println("status code : " + response.getStatus());
			
//			EgovJdbcUserDetailsManager manager = new EgovJdbcUserDetailsManager();
//
//			manager.updateUser(null);
			
//			reloader.reload();

			SimpleCntlr facade = new SimpleCntlr(request, response, dao);
			ret = facade.action(model);
		} catch (Exception e)
		{
			e.printStackTrace();
		}
		return ret;
		
	}
	
	
	
	
	

	
}