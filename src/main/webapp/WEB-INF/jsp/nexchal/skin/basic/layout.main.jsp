<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<html>
<head>
	<meta http-equiv="X-UA-Compatible" content="IE=Edge" />
	<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
	<meta name="viewport" content="width=device-width,initial-scale=1.0,minimum-scale=1.0,maximum-scale=2.0,user-scalable=yes,target-densitydpi=device-dpi" />	
	<meta name="format-detection" content="telephone=no,email=no,address=no" />
	<jsp:include page="./vars.jsp"></jsp:include>
	<jsp:include page="./css.main.jsp"></jsp:include>
	<script src="${skinPath}js/jquery-1.11.2.min.js" type="text/javascript"></script>
	<script src="${skinPath}js/ui.js" type="text/javascript"></script>
	<script src="${skinPath}js/jquery.gnb.js" type="text/javascript"></script>
	<script src="${skinPath}js/jquery.slide.map.js" type="text/javascript"></script>
	<script src="<c:url value='/'/>skin/basic/js/MemberManager.js" type="text/javascript"></script>
	<script src="<c:url value='/'/>skin/basic/js/FormDataSender.js" type="text/javascript"></script>
	<script src="<c:url value='/'/>skin/basic/js/FormDataSaver.js" type="text/javascript"></script>
	<script src="<c:url value='/'/>plugin/editor/smarteditor2/js/service/HuskyEZCreator.js" type="text/javascript"></script>
	<script src="<c:url value='/'/>skin/basic/js/jquery.deserialize.js" type="text/javascript"></script>
<link rel="preload" href="<c:url value='/'/>msg/buildJsMsg.jsp" type="text/javascript" as="script" />
<script src="<c:url value='/'/>msg/buildJsMsg.jsp" type="text/javascript"></script>
	
	<title>${progrm_korean_nm }</title>
</head>
<body class="${OLD_VERSION == 'Y' ? '' : 'color_scheme_dark' }">
    <!-- skip navigation -->
    <a href="#contents" class="skip_navi">본문 바로가기</a>

    <div class="wrap">
        <!-- header start -->
	    <jsp:include page="./html.header.jsp" />
	    <!-- //header end -->    

        <div class="container">            
            <jsp:include page="${view_jsp_path}" />
            <jsp:include page="./html.footer.jsp"></jsp:include>
        </div>	
    </div>
    
</body>
</html>