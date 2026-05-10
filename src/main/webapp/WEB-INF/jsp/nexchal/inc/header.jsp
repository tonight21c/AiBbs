<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="egovframework.com.cmm.LoginVO"%>
<%@ page import="org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper"%>
<%@ page import="nexchal.com.var.UrlConstant"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<%
// 관리자 페이지 주소 세팅
request.setAttribute("adminIndexUrl", UrlConstant.ADMIN_INDEX);

%>

<div class="header">
	<div class="inner">
		<div class="left_col">
			<h1 class="logo">
				<a href="<c:url value='/'/>main"><img src="<c:url value='/images/logo.png'/>" alt="메인페이지"></a>
			</h1>
			<a class="go" href="#LINK" onclick="fn_egov_modal_create(); return false;"><img src="<c:url value='/images/ico_question.png'/>" alt="메뉴구성 설명"></a>
		</div>

		<!-- 전체검색 -->
		<div id="TopSearch" class="total_search">
			<div class="search_box">
				<form method="post" action="#LINK" name="TopSearchForm" id="TopSearchForm">
					<fieldset>
						<legend>전체검색</legend>
						<input type="text" name="search" id="search" placeholder="검색어를 입력하세요." />
						<button type="submit">검색</button>
					</fieldset>
				</form>
			</div>
		</div>
		<!--// 전체검색 -->
		<%
		LoginVO loginVO = (LoginVO) session.getAttribute("LoginVO"); 
// 		LoginVO loginVO = null;		

		if (loginVO == null)
		{
		%>
		<c:set var="loginName" value="" />
		<%
		} 
		else
		{
			// 관리자 권한 여부 체크한다.
			List<String> authorities = EgovUserDetailsHelper.getAuthorities();
			request.setAttribute("authorities", authorities);
		%>
		<c:set var="loginName" value="<%=loginVO.getName()%>" />
		<div class="top_menu">
			<span class="t"><span onclick="alert('개인정보 확인 등의 링크 제공'); return false;" style="cursor: pointer;">${loginName}님</span>, 로그인하셨습니다.</span> 
			
			${authorities }
			<c:set var="isAdminUser" value="false"/>
			<%-- 사용자가 가지고 있는 권한을 최대한 활용하여 따져본다. --%>
			<c:forEach var="authority" items="${authorities }">
				<c:if test="${authority == 'ROLE_MANAGER' or authority == 'ROLE_ADMIN' }">
					<c:set var="isAdminUser" value="true"/>
				</c:if>				
			</c:forEach>
			
			<%-- 권한들을 따져보고 결론 지은 --%>
			<c:if test="${isAdminUser }">
				<a href="<c:url value='${adminIndexUrl }'/>" class="fa fa-cog fa-spin fa-fw"></a>					
			</c:if>			
			<!--             <span id="currentDate" class="d"></span> -->
		</div>
		<%
		}
		%>
		<!-- gnb -->
		<div class="gnb">
			<ul>
				<c:forEach var="result" items="${list_headmenu}" varStatus="status">
					<li><a href="#LINK" onclick="javascript:goMenuPage('<c:out value="${result.menuNo}"/>')" class='<c:if test="${result.menuOrdr >= 5}">manager</c:if>'><c:out value="${result.menuNm}" /></a></li>
				</c:forEach>
			</ul>
		</div>
		<!-- gnb -->

		<!-- util menu -->
		<div class="util_menu">
			<ul>
				<c:if test="${loginName == ''}">
					<!-- case: 로그아웃했을경우 -->
					<li><a href="<c:url value='/'/>uat/uia/egovLoginUsr.do" class="login" title="로그인">로그인</a></li>
				</c:if>
				<c:if test="${loginName != ''}">
					<!-- case: 로그인했을경우 -->
					<li><a href="javascript:logoutFormSubmit()" class="logout" title="로그아웃">로그아웃</a></li>
					<li><a href="" class="mail" title="메일">메일<span>3</span>건</a></li>
					<li><a href="" class="allmenu" title="전체메뉴">전체메뉴</a></li>
				</c:if>
			</ul>
		</div>


	</div>
</div>
<!--// Header -->

<form action="/uat/uia/actionLogout.do" id="logoutForm" method="POST">
	<sec:csrfInput />
</form>
