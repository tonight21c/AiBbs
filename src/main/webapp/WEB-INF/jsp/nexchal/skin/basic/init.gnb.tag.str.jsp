<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="nexchal.com.menu.MenuMap"%>
<%@ page import="java.util.List"%>
<%-- 메뉴서비스 초기화 작업 --%>
<%@ include file="../../action/initMenuService.jsp"%>
<%@ include file="./class.gnb.builder.jsp"%>

<%
List<MenuMap> menuTree = menuService.getGnrheaderMenuTree();
GnbBuilder builder = new GnbBuilder(menuTree);
String gnbTagStr = builder.build();
%>