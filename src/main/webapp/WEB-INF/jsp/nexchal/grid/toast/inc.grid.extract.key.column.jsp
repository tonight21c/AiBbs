<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<c:forEach items="${toastGridColumnInfo}" var="toastGridColumnInfo" varStatus="status">
	<c:if test="${toastGridColumnInfo.key_field_yn == 'true'}">
		<c:set var="keyFieldName" value="${toastGridColumnInfo.name}" scope="request" />
	</c:if>
</c:forEach>