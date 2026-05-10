<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="nexchal.com.menu.MenuMap"%>
<%@ page import="java.util.List"%>
<%!/**
		* 상단에 Gnb 생성하는 클래스이다.
		Composite 패턴을 사용한다. MenuMap은 컴포지트 패턴을 활용하므로,
		재귀 호출하여 
		*/
	public class GnbBuilder
	{
		private List<MenuMap> menuTree;

		public GnbBuilder(List<MenuMap> menuTree)
		{
			this.menuTree = menuTree;
		}

		/**
		* gnb 메뉴 태그를 만든다.
		*/
		public String build()
		{
			GnbListTagBuilder tagBuilder = new GnbListTagBuilder();
			return build(menuTree, "root", "0", tagBuilder);
		}

		
		/**
		* 재귀메소드를 호출하여 자식 노드에 있는 메뉴는 ul 과 a 태그를 활용
		*/
		private String build(List<MenuMap> menuTree, Object lvl, Object id, GnbListTagBuilder tagBuilder)
		{
			if (menuTree == null || menuTree.size() == 0)
				return "";

			String ret = tagBuilder.buildUlTagStart(lvl, id);

			for (MenuMap menu : menuTree)
			{
				Object innerLvl = menu.get("lvl"); // 레벨
				String innerId = menu.getId(); // ID
				Object menuNm = menu.get("menuNm"); // 메뉴명
				
				Object url = menu.get("url"); // URL
				Object firstChildUrl = menu.get("firstChildUrl");

				ret += tagBuilder.buildLiTagStart(innerLvl, innerId); // li 태그 시작 아래에 있는 메소드 확인
				
				if("/".equals(url) && !"/".equals(firstChildUrl) ) // 하위 첫번째 urㅣ 이 루트만 아니면 메뉴에 링크 달아준다.
					url = "href='" + firstChildUrl +"'";
				else if(!"/".equals(url))
					url = "href='" + url +"'";
				
				ret += "<a " + url + "><span>" + menuNm + "</span></a>";
				

				ret += build(menu.getChildren(), innerLvl, innerId, tagBuilder);

				ret += tagBuilder.buildLiTagEnd();
			}
			ret += tagBuilder.buildUlTagEnd();
			return ret;
		}
	}%>

<%!

	private class GnbListTagBuilder
	{
		private final static String UL_TAG_ID_PREFIX = "gnb-ul-";
		private final static String UL_TAG_CLASS_PREFIX = "gnb-ul-";

		private final static String LI_TAG_ID_PREFIX = "gnb-ul-li-";
		private final static String LI_TAG_CLASS_PREFIX = "gnb-ul-li-";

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