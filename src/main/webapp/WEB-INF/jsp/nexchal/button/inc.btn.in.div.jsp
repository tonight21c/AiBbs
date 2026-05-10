<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<c:forEach items="${btnLst}" var="btnInfo" varStatus="status">
	<c:if test="${status.first }">
		<div class="${btnInfo.areaCssClass}" style="${btnInfo.areaStylesheet}">
	</c:if>
	<button type="${btnInfo.btnType}" onclick='${btnInfo.clickHndlrMethod}' class="${btnInfo.btnCssClass }">${btnInfo.btnTxt }</button>
	
	<c:if test="${status.last }">
		</div> 
	</c:if>
</c:forEach>