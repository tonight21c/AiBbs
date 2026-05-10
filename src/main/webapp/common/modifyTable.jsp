<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" session="true" %>
<%@ page import="java.util.Enumeration" %>
<%@ page import="egovframework.com.cmm.LoginVO" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%
LoginVO loginVO = (LoginVO)session.getAttribute("LoginVO");

%>
<%if("admin".equals(loginVO.getId())){ %>

<html>
	<head>
		<meta charset="utf-8">
	</head>
	<body>
		<form action="/adm/modifyTable.do" method="post">
			<sec:csrfInput/>
			변경 전 테이블명 : <input type="text" name="prevTblNm" value="TB_" /><br/>
			
			변경 테이블명 : <input type="text" name="nextTblNm" value="_TB" /><br/>
			
			
			
			<input type="submit" value="등록"/>			
		</form>
		
	</body>
</html>
<% } %>