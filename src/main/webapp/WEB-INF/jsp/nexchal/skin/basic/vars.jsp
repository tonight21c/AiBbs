<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set scope="session" var="basePath" value="/" />
<c:set scope="session" var="logoutUrl" value="${basePath}uat/uia/logout" />
<c:set scope="session" var="adminPath" value="${basePath}adm/" />

<c:choose>
	<c:when test="${OLD_VERSION == 'Y' }"><c:set scope="session" var="skinPath" value="${basePath}skin/basic_old/" /></c:when>
	<c:otherwise><c:set scope="session" var="skinPath" value="${basePath}skin/basic/" /></c:otherwise>
</c:choose>


