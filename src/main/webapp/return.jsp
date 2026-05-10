<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="nexchal.com.var.UrlConstant"%>
<c:set var="OLD_VERSION" value="N" scope="session" />
<c:set var="mainPageUrl" value="<%=UrlConstant.MAIN_PAGE %>" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script>
	location.replace('${mainPageUrl}');
</script>
</head>
<body>

</body>
</html>