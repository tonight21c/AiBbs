<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div id="contents" class="content">
	<div class="error-page-info">
		<div class="al_c">
			<c:choose>
				<c:when test="${fn:startsWith(statusCode , '1')}"><img src="<c:url value='${skinPath}images/1xx_error.svg' />" alt="1xx_error" /></c:when>
				<c:when test="${fn:startsWith(statusCode , '2')}"><img src="<c:url value='${skinPath}images/2xx_error.svg' />" alt="2xx_error" /></c:when>
				<c:when test="${fn:startsWith(statusCode , '3')}"><img src="<c:url value='${skinPath}images/3xx_error.svg' />" alt="3xx_error" /></c:when>
				<c:when test="${fn:startsWith(statusCode , '4')}"><img src="<c:url value='${skinPath}images/4xx_error.svg' />" alt="4xx_error" /></c:when>
				<c:when test="${fn:startsWith(statusCode , '5')}"><img src="<c:url value='${skinPath}images/5xx_error.svg' />" alt="5xx_error" /></c:when>
			</c:choose>
		</div>		
		<h1 class="mt30 al_c">
			<c:if test="${statusCode != null and statusCode != '' }">
				<spring:message code="error.code.http.${statusCode}" />
			</c:if>			
		</h1>		
		<div class="mt30 btn_area al_c">
			<button type="button" onclick="history.back(-2);" class="btn w_100 bg-blue bold">뒤로</button>
			<button type="button" onclick="location.href='<c:url value="/" />';" class="btn w_100 bg-blue bold">홈으로</button>
			<button type="button" onclick="location.reload();" class="btn w_100 bg-blue bold">새로고침</button>
		</div>
	</div>
</div>



