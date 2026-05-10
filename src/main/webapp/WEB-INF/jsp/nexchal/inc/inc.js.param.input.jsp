<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<%-- 일반 클래스를 활용하여 bean 객체 활용 시큐어코딩 대비 --%>
<jsp:useBean id="requestParamBuilder" class="nexchal.com.util.RequestParamMapbuilder" scope="page" />	
<jsp:setProperty property="request" name="requestParamBuilder" value="${pageContext.request}" />
<c:set var="requestParam" value="${requestParamBuilder.build()}" />

<script type="text/javascript">

	<c:forEach items="${requestParam}" var="paramMap">
		$("form *[name='${paramMap.key}']").val('${paramMap.value}');
	</c:forEach>
	
</script>