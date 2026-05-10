<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="nexchal.com.menu.MenuMap"%>
<%@ page import="java.util.List"%>
<%!/**
		* 상단에 Gnb 생성하는 클래스이다.
		Composite 패턴을 사용한다. MenuMap은 컴포지트 패턴을 활용하므로,
		재귀 호출하여 
		*/
	public class LeftMenuBuilder
	{
		private static final String LINK_ON_CLASS_NAME = "cur";
	
		private List<MenuMap> menuTree;
		private List<MenuMap> locationMenuLst;
		private String menuNo;
		
		public List<MenuMap> getMenuTree()
		{
			return menuTree;
		}
		public List<MenuMap> getLocationMenuLst()
		{
			return locationMenuLst;
		}
		public String getMenuNo()
		{
			return menuNo;
		}
		
		public void setMenuTree(List<MenuMap> menuTree)
		{
			this.menuTree = menuTree;
		}
		public void setLocationMenuLst(List<MenuMap> locationMenuLst)
		{
			this.locationMenuLst = locationMenuLst;
		}
		
		public void setMenuNo(String menuNo)
		{
			this.menuNo = menuNo;
		}
		

// 		public LeftMenuBuilder(List<MenuMap> menuTree, List<MenuMap> locationMenuLst, String menuNo)
// 		{
// 			this.menuTree = menuTree;
// 			this.menuNo = menuNo;
// 			this.locationMenuLst = locationMenuLst;
// 		}

		/**
		* gnb 메뉴 태그를 만든다.
		*/
		public String build()
		{
			LeftMenuLiTagBuilder tagBuilder = new LeftMenuLiTagBuilder();
			return build(menuTree, "1", menuNo, tagBuilder);
		}
		
		private boolean containsLocationMenuNo(Object id)
		{
			for(MenuMap locationMenu : locationMenuLst)
			{
				String menuId = locationMenu.getId();
				if(id.equals(menuId)) return true;
			}
			
			return false;
		}

		
		/**
		* 재귀메소드를 호출하여 자식 노드에 있는 메뉴는 ul 과 a 태그를 활용
		* 여기서 locationMenuLst 를 활용하여, 왼쪽 메
		*/
		private String build(List<MenuMap> menuTree, Object lvl, Object id, LeftMenuLiTagBuilder tagBuilder)
		{
			if (menuTree == null || menuTree.size() == 0)
				return "";	
			

			String ret = tagBuilder.buildUlTagStart(lvl, id);
			if("1".equals(lvl)) ret = "";
			
			System.out.println("lvl Print in LeftMenuBuilder : " + lvl);
			System.out.println("id Print in LeftMenuBuilder : " + id);
			
			
			for (MenuMap menu : menuTree)
			{
				Object innerLvl = menu.get("lvl"); // 레벨			
				int iInnerLevel = 0;
				if(innerLvl != null)
				{
					iInnerLevel = Integer.parseInt(innerLvl.toString());
				}
				else continue;
				
				String innerId = menu.getId(); // ID
				
				
				// 1레벨 메뉴가 locationMenuLst에 포함되어 있지 않을 경우 그냥 넘어간다.
				if( iInnerLevel == 1 && !containsLocationMenuNo(innerId) ) continue;				
				
				Object menuNm = menu.get("menuNm"); // 메뉴명
				int isLeaf = menu.isLeaf();
				
				Object url = menu.get("url"); // URL

				// 최고의 레벨일 경우 h2 태그안으로 싼다.
				if("1".equals(lvl)) ret += "<h2>"; 
				else ret += tagBuilder.buildLiTagStart(innerLvl, innerId); // li 태그 시작 아래에 있는 메소드 확인
				
				System.out.println("isLeaf : " + isLeaf);
				
				// 최하위 레벨의 메뉴일 경우 링크를 달아 준다.
				if( isLeaf == 1) 
					url = "href='" + url +"'";
				else
					url ="";
				
				ret += "<a "+ url +
				 (containsLocationMenuNo(innerId) ? " class='" + LINK_ON_CLASS_NAME + "'" : "" ) +				
				"><span>" + menuNm + "</span></a>";
				
				// 최고의 레벨일 경우 h2 태그안으로 싼다.
				if("1".equals(lvl)) ret += "</h2>";

				iInnerLevel++;
				// 재귀함수 호출한다.
				ret += build(menu.getChildren(), iInnerLevel + "", innerId, tagBuilder);
			
				if(!"1".equals(lvl)) ret += tagBuilder.buildLiTagEnd();
			}
			if(!"1".equals(lvl)) ret += tagBuilder.buildUlTagEnd();
			return ret;
		}
	}%> 

<%!

	private class LeftMenuLiTagBuilder
	{
		private final static String UL_TAG_ID_PREFIX = "left-ul-";
		private final static String UL_TAG_CLASS_PREFIX = "left-ul-";

		private final static String LI_TAG_ID_PREFIX = "left-ul-li-";
		private final static String LI_TAG_CLASS_PREFIX = "left-ul-li-";

		public String buildUlTagStart(Object lvl, Object id)
		{				
			return "<ul id='" + UL_TAG_ID_PREFIX + lvl + "-" + id + "' class='" + UL_TAG_CLASS_PREFIX + lvl + "'>\n";
		}

		public String buildUlTagEnd()
		{
			return "</ul>\n";
		}

		public String buildLiTagStart(Object lvl, Object id)
		{
			return "<li id='" + LI_TAG_ID_PREFIX + lvl + "-" + id + "' class='" + LI_TAG_CLASS_PREFIX + lvl + "'>";
		}

		public String buildLiTagEnd()
		{
			return "</li>\n";
		}
	}%>