<%@ page language="java" contentType="text/html; charset=UTF-8"  pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>


<c:choose>	
	<c:when test="${param.cvuMode == 'C' }">
	</c:when>
	<c:when test="${param.cvuMode == 'U' }">
	</c:when>
	<c:otherwise>
	</c:otherwise>
</c:choose>
