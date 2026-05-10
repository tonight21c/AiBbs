<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true"%>
<%@ page import="nexchal.com.var.UrlConstant"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<c:set var="loginFormUrl" value="<%=UrlConstant.MEMBER_LOGIN_FORM%>" />



<c:choose>
	<c:when test="${userInfoLst == null or fn:length(userInfoLst) <= 0}">
		<script>
			alert('사용자이름과 이메일주소를 확인바랍니다.');
			history.back(-1);
		</script>
	</c:when>
	<c:otherwise>
		<div class="P_LOGIN">
			<div class="loginbox">
				<h2 class="al_c">검색한 아이디는
				<c:forEach var="userInfo" items="${userInfoLst}" varStatus="status">
					${userInfo.userId}
				</c:forEach>
				입니다.</h2>
				
				<div class="al_c mt40">
					<button type="button" onclick="location.replace('<c:url value='${loginFormUrl }' />')" class="bg-blue bold">로그인 하러 가기</button>
				</div>
				
			</div>
			<div style="height: 100px;"></div>
		</div>
	</c:otherwise>
</c:choose>


