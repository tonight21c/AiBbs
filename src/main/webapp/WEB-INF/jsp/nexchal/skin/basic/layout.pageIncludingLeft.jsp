<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<html>
<head>
<meta http-equiv="X-UA-Compatible" content="IE=Edge" />
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
<meta name="viewport" content="width=device-width,initial-scale=1.0,minimum-scale=1.0,maximum-scale=2.0,user-scalable=yes,target-densitydpi=device-dpi" />
<meta name="format-detection" content="telephone=no,email=no,address=no" />
<jsp:include page="./vars.jsp"></jsp:include>
<jsp:include page="./css.main.jsp"></jsp:include>
<script src="<c:url value='/'/>skin/basic/js/jquery-1.11.2.min.js" type="text/javascript"></script>
<script src="<c:url value='/'/>skin/basic/js/ui.js" type="text/javascript"></script>
<script src="<c:url value='/'/>skin/basic/js/jquery.gnb.js" type="text/javascript"></script>
<script src="<c:url value='/'/>skin/basic/js/jquery.slide.map.js" type="text/javascript"></script>
<script src="<c:url value='/'/>skin/basic/js/jquery.left.menu.js" type="text/javascript"></script>
<script src="<c:url value='/'/>skin/basic/js/jquery.deserialize.js" type="text/javascript"></script>
<script src="<c:url value='/'/>skin/basic/js/MemberManager.js" type="text/javascript"></script>
<script src="<c:url value='/'/>skin/basic/js/FormDataSender.js" type="text/javascript"></script>
<script src="<c:url value='/'/>skin/basic/js/FormDataSaver.js" type="text/javascript"></script>
<script src="<c:url value='/'/>plugin/editor/smarteditor2/js/service/HuskyEZCreator.js" type="text/javascript"></script>

<script src="<c:url value='/'/>skin/basic/js/jquery.bxslider.js" type="text/javascript"></script>
<script type="text/javascript" src="<c:url value='/'/>skin/basic/js/slick.js"></script>
<script type="text/javascript" src="<c:url value='/'/>skin/basic/js/jquery.zoom.min.js"></script>
<script type="text/javascript" src="<c:url value='/'/>skin/basic/js/jquery.img.slider.builder.js"></script>

<link rel="preload" href="<c:url value='/'/>msg/buildJsMsg.jsp" type="text/javascript" as="script" />
<script src="<c:url value='/'/>msg/buildJsMsg.jsp" type="text/javascript"></script>
<jsp:include page="./inc/inc.js.init.objs.jsp"></jsp:include>

<c:set var="titleStr" value="" scope="request" />
<%-- 게시물 제목이거나 공개되어야 컨텐츠일 경우 제목을 title에 밀어 넣는다. --%>
<c:choose>
	<c:when test="${progrm_file_nm == 'BbsView' }">
		<c:set var="titleStr" value="${result.nttSj}" scope="request" />
	</c:when>
	<c:when test="${progrm_file_nm == 'StudySecurityDetail' }">
		<c:set var="titleStr" value="${dtlData.subjectNm}" scope="request" />
	</c:when>
	<c:otherwise>
		<c:set var="titleStr" value="${menuNm != '' ? menuNm : progrm_korean_nm}" scope="request" />
	</c:otherwise>
</c:choose>

<title><c:out value="${titleStr}" escapeXml="false" /></title>
</head>
<body onload="formDataSaver.loadForm()" class="${OLD_VERSION == 'Y' ? '' : 'color_scheme_dark' }">
	<!-- skip navigation -->
	<a href="#contents" class="skip_navi">본문 바로가기</a>

	<div class="wrap">
		<!-- header start -->
		<jsp:include page="./html.header.jsp" />
		<!-- //header end -->

		<div class="container">
			<div class="sub_layout">
				<div class="sub_in">
					<div class="layout">
						<!-- Left menu -->
						<jsp:include page="./html.leftMenu.jsp"></jsp:include>
						<!--// Left menu -->

						<div class="content_wrap">
							<div class="location">
								<jsp:include page="./html.location.jsp" />
								<h1 class="title-h1">
									<c:out value="${titleStr}" escapeXml="false" />
								</h1>
							</div>
							<div id="contents" class="content">
								<jsp:include page="${view_jsp_path}"></jsp:include>
							</div>
						</div>
					</div>
				</div>
			</div>
			<jsp:include page="./html.footer.jsp"></jsp:include>
		</div>
	</div>

</body>
</html>