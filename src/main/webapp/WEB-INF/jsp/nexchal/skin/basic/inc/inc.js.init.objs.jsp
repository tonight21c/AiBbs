<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<%@ page import="nexchal.com.var.UrlConstant"%>

<c:set var="approveUrl" value="<%=UrlConstant.APPROVE_USER%>" />
<c:set var="initPasswordUrl" value="<%=UrlConstant.INIT_PASSWORD %>" />

<script type="text/javascript">

	// Init Some Objs.
	var memberManager = new MemberManager({
		approveUrl : '<c:url value="${approveUrl}" />'
		, initPasswordUrl : '<c:url value="${initPasswordUrl}" />'
	},customMessages);
	var formDataSender = new FormDataSender({},customMessages);
	
	var formDataSaver = new FormDataSaver({storageObj : sessionStorage}, customMessages);

</script>