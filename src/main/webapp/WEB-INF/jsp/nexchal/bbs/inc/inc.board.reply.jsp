<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ page import="org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper"%>
<%@ page import="nexchal.com.var.UrlConstant"%>

<script src="<c:url value='/'/>skin/basic/js/BbsReplyFormExpanded.js" type="text/javascript"></script>

<c:set var="loginFormUrl" value="<%=UrlConstant.MEMBER_LOGIN_FORM %>" />
<%
	boolean authenticated = EgovUserDetailsHelper.isAuthenticated();
	request.setAttribute("authenticated" , authenticated);
%>

<c:set var="commentPlaceHolder" value="" />
<c:choose>
	<c:when test="${authenticated }">		
		<spring:message code="common.input.comment.msg" var="commentPlaceHolder" />
	</c:when>
	<c:otherwise>		
		<spring:message code="info.bbs.not.login" var="commentPlaceHolder" />
	</c:otherwise>
</c:choose>

<div style="height: 30px;"></div>
<section id="bo_vc">

	<div id="commentBox" class="comment-box" tabindex="20000">
		<div class="comment-header">
			<span class="user">${LoginVO.name }</span> 
			<span class="notice"> 다양한 의견이 서로 존중될 수 있도록 타인을 비방하는 표현은 삼가 주세요. 
				<strong>작성한 의견에 대해 법적 책임이 있다는 점</strong>도 유의해 주세요.
			</span>
		</div>
		<form action="<c:url value="/bbs/comment/${param.bbsId}/${param.nttId}/regist"/>" method="post" onsubmit="registReply(this, 'comment-box', 'commentList'); return false;">
			<textarea id="commentTextarea" class="comment-textarea" onkeyup="printTextAreaLength(this, 'charCount');" name="answer" maxlength="${replyTextLength}" placeholder="${commentPlaceHolder}" required></textarea>
			<input type="hidden" name="nttId" value="${param.nttId}" />
			<input type="hidden" name="bbsId" value="${param.bbsId}" />		
			<div class="comment-actions">
				<span id="charCount">0 / ${replyTextLength}</span>
				<button id="submitBtn" class="bg-blue bold" type="submit">등록</button>
			</div>
		</form>
	</div>
</section>

<script type="text/javascript">
	$(document).ready(function() {
		new BbsReplyFormExpanded("commentBox", "expanded", customMessages, ${authenticated}, '${loginFormUrl}');
	});
</script>




