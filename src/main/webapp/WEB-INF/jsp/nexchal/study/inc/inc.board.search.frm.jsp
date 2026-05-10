<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<form method="get" name="${param.frmName}" id="${param.frmName}" style="display:none;">
	<c:forEach items="${param}" var="paramObj" varStatus="paramStatus">
		<input type="hidden" name="${paramObj.key}" value="${paramObj.value}"/>
	</c:forEach>	
</form>