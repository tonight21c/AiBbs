<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ page import="egovframework.com.cmm.LoginVO"%>
<%@ page import="nexchal.com.var.UrlConstant"%>
<%@ page import="nexchal.com.var.MetaDataConf"%>
<%@ page import="org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<%@ include file="./init.gnb.tag.str.jsp"%>

<!--slide_map 영역 -->
<div id="slide_map">
	<div class="inner"><div class="binds"><%=gnbTagStr%></div>
	<div class="toputil_control"><a href="#" class="allmenu_btn_open">전체메뉴<span>닫기</span></a></div></div>		
</div>
<%-- 로그인 url --%>
<c:set var="loginFormUrl" value="<%=UrlConstant.MEMBER_LOGIN_FORM %>" />
<c:set var="memberRegistFrmUrl" value="<%=UrlConstant.MEMBER_REGIST_FORM %>" />
<c:set var="logOutUrl" value="<%=UrlConstant.MEMBER_LOGOUT %>" />
<c:set var="searchUserFormUrl" value="<%=UrlConstant.CHECK_USER_PASSWORD %>" />

<%
// 관리자 페이지 주소 세팅
request.setAttribute("adminIndexUrl", UrlConstant.ADMIN_INDEX);

%>


<script type="text/javascript">
$("#slide_map").slideMap(
{
	closeSildeMapBtnSelector : "a.allmenu_btn_open"
	, topMenuSelector : "li > a:not(href)"
});
</script>

<header id="header"><!-- 상단 헤더구역을 명시 -->

	<div class="top_menu">
		<div class="top_menu_wrap">
			<div>
			<%		
			Object loginObj = EgovUserDetailsHelper.getAuthenticatedUser();
	
			 
			if( loginObj != null && (loginObj instanceof LoginVO))
			{
				LoginVO loginVO = (LoginVO)loginObj;
				// 관리자 권한 여부 체크한다.
				List<String> authorities = EgovUserDetailsHelper.getAuthorities();
				request.setAttribute("authorities", authorities);
			
			%>
			<c:set var="loginName" value="<%=loginVO.getName()%>" />
			<span class="t"><span onclick="document.userModifyFrm.submit();" style="cursor: pointer;">${loginName}님</span>, 로그인하셨습니다.</span>			
<!-- 			<button type="button" onclick="document.logoutForm.submit()" class="btn top-btn bold w_90">로그아웃</button> -->
			<a href="<c:url value='${logOutUrl }' /> " class="h_underline top-btn bold w_90 ml20">로그아웃</a>
			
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

			
			<%
			}
			else 
			{
			%>
<!-- 			<button type="button" onclick="document.goToLoginFrm.submit()" class="h_underline top-btn bold w_90">로그인</button> -->
<!-- 			<button type="button" onclick="document.goToRegistFrm.submit()" class="h_underline top-btn bold w_90">회원가입</button>			 -->
			<a href="<c:url value='${loginFormUrl }' /> " class="h_underline top-btn bold w_90 ">로그인</a>
			<a href="<c:url value='${memberRegistFrmUrl }' /> " class="h_underline top-btn bold w_90 ml20">회원가입</a>						
			<%
			}
			%>
			
			</div>
		</div>
	</div>
	
	<div class="inner">
		<div class="inner-wrap">			
			<div class="left_col">
				<h1 class="logo"><!-- 로고 logo -->
					<a href="<c:url value='/'/>main">
						BB AI
<%-- 						<img src="<c:url value='/skin/basic/images/logo.jpg'/>" alt="지능형 게시판"> --%>
					</a> 
				</h1>				
			</div>
	
			<!-- 전체검색 -->
			<div id="TopSearch" class="total_search">
				<div class="search_box">
					<form method="get" name="TopSearchForm" id="TopSearchForm" action="/search">
						<fieldset>
							<legend>전체검색</legend>
							<input type="text" name="query" id="query" placeholder="검색어를 입력하세요." value="${param.query }" />
							<button type="submit" class="btn">검색</button>
							<input type="hidden" name="<%=MetaDataConf.PAGE_INDEX%>" id="TopSearchFormPageIndex" value="1" />
							<input type="hidden" name="<%=MetaDataConf.PAGE_UNIT%>" id="TopSearchFormPageUnit" value="5" />
						</fieldset>
					</form>
				</div>
			</div>
			<!--// 전체검색 -->		
			
			<div class="util_menu">
				<ul>
					<li><a class="allmenu pointer" title="전체메뉴">전체메뉴</a></li>				
				</ul>
			</div>
		</div>
		
		


	</div>
	<!--// Header -->
<%--	
	<form action="<c:url value='${loginFormUrl }' />" id="goToLoginFrm" name="goToLoginFrm" method="get">
		<sec:csrfInput />
	</form>
	
	<form action="/uss/umt/cmm/EgovMberSbscrbView.do" id="goToRegistFrm" name="goToRegistFrm" method="get">
 		<sec:csrfInput /> 
	</form>	
 --%><form action="<c:url value='${searchUserFormUrl}' />" id="userModifyFrm" name="userModifyFrm" method="get"></form>	
	<!-- gnb -->
	<jsp:include page="./html.gnb.jsp"></jsp:include>
	<!-- gnb -->
</header>