<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ include file="./init.sub.page.menu.tag.jsp" %>

<div class="title-and-menu">
	<h1 class="title-h1 mt25 font-black">
		<c:out value="${menuNm != '' ? menuNm : progrm_korean_nm}" />
	</h1>
	<div class="fRight mt25">${leftMenuStr}</div>
	<div class="clearboth"></div>
</div>
