<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<c:choose>
	<c:when test="${param.bbsTyCode == 'BBST02'}">익명</c:when>
	<c:when test="${param.useNameYn == 'Y'}">${param.ntcrNm}</c:when>
	<c:otherwise>${param.ntcrId}</c:otherwise>
</c:choose>