<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="nexchal.com.menu.MenuMap"%>
<%@ page import="java.util.List"%>
<%-- 메뉴서비스 초기화 작업 --%>
<%@ include file="../../action/initMenuService.jsp"%>
<%@ include file="./class.left.menu.builder.jsp"%>

<c:set var="topMenu" value="1000000" />

<%-- CtrlrVwGroupFac.java 에서 locationMenuLst 생성 --%>
<c:if test="${locationMenuLst != null }">
	<c:forEach items="${locationMenuLst}" var="locationMenu" varStatus="staus">
		<c:if test="${locationMenu.upperMenuNo == '0' }">
			<c:set var="topMenu" value="${locationMenu.id}" />
		</c:if>
	</c:forEach>  
</c:if>

<c:set var="menuTree" value="${menuService.getLeftMenuLst(topMenu)}" />


<%
LeftMenuBuilder builder = new LeftMenuBuilder();
%>
<c:set var="leftMenuBuilder" value="<%=builder %>"/>
<%-- 상위 메뉴를 활용하여 구성된 왼쪽 메뉴 세팅 --%>
${leftMenuBuilder.setMenuTree(menuTree)}
<%-- 메뉴No 세팅 --%>
${leftMenuBuilder.setMenuNo(topMenu)}
<%-- 메뉴 위치 설정 --%> 
${leftMenuBuilder.setLocationMenuLst(locationMenuLst)}
<%-- 생성된 좌측 메뉴 --%>
<c:set var="leftMenuStr" value="${leftMenuBuilder.build() }" scope="request" />
