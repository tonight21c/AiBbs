<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<c:forEach items="${dataModifyFormLst}" var="dataModifyFormInfo" varStatus="status">	
	<c:set var="dataModifyForm" value="${dataModifyFormInfo }" scope="request" />	
	<jsp:include page="${dataModifyForm.viewJspPath}"></jsp:include>
	<c:remove var="dataModifyForm"/>
</c:forEach>