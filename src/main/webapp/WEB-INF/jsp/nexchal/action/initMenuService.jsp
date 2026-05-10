<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ page import="nexchal.com.menu.MenuService"%>
<%@ page import="egovframework.com.props.BizinfoPropertyService"%>
<%@ page import="nexchal.com.dao.NcAbstractDAO"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%	
	NcAbstractDAO dao =  BizinfoPropertyService.getInstance().getDao(request);
	MenuService menuService = new MenuService(request, dao);
%>
<c:set var="menuService" value="<%=menuService %>" scope="request" />
