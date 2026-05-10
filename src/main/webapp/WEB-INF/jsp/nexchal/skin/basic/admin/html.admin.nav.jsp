<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ page import="nexchal.com.menu.MenuService"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<jsp:include page="../../../action/initMenuService.jsp" />
<%-- 메뉴목록 가져오기 시작 ( USRCNFRM_00000000002 인 값을 넣어야 함) --%>
<%-- initMenuService.jsp 에서 menuService 변수명 지정되어 있음 --%>

<%--관리자 최상단 메뉴의 코드가 9000000 --%>
<c:set var="menuList" value='${menuService.menuList( "9000000", "Y" )}'></c:set>
<%-- 메뉴목록 가져오기 종료 --%>
<nav id="gnb" class="gnb_large">
	<h2>관리자 주메뉴</h2>
	<ul class="gnb_ul">
		<c:forEach items="${menuList}"  var="menuItem" varStatus="menuListStatus">	
			
			<c:choose>
				<c:when test="${menuItem.upperMenuNo == 9000000 and menuListStatus.index == 0}">
						<li class="gnb_li">
						<button type="button" class="btn_op menu-${menuItem.menuNo } menu-order-${menuItem.menuOrdr }" title="${menuItem.menuNm}">${menuItem.menuNm}</button>
						<div class="gnb_oparea_wr">
							<div class="gnb_oparea">
								<h3>${menuItem.menuNm}</h3>
								<ul>
				</c:when>
				<c:when test="${menuItem.upperMenuNo == 9000000}">
								</ul>
							</div>
						</div>
					</li>
					<li class="gnb_li">
						<button type="button" class="btn_op menu-${menuItem.menuNo } menu-order-${menuItem.menuOrdr }" title="${menuItem.menuNm}">${menuItem.menuNm}</button>
						<div class="gnb_oparea_wr">
							<div class="gnb_oparea">
								<h3>${menuItem.menuNm}</h3>
								<ul>
						
				</c:when>
				<c:otherwise>
					<li data-menu="${menuItem.menuNo }"><a href="${menuItem.url }" class="gnb_2da">${menuItem.menuNm}</a></li>
				</c:otherwise>
			</c:choose>
			
		</c:forEach>
					
		</ul>
		</div>
	</div>
</li>
</nav>