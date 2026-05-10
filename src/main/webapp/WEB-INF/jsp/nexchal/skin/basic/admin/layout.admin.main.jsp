<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
<meta charset="utf-8">
<meta http-equiv="imagetoolbar" content="no" />
<meta http-equiv="X-UA-Compatible" content="IE=Edge" />
<title>${group_nm}| ${progrm_korean_nm}</title>
<jsp:include page="../vars.jsp"></jsp:include>
<%-- <link rel="stylesheet" type="text/css" href="<c:url value='${skinPath}css/base.css' />" /> --%>
<link rel="preload" href="<c:url value='${skinPath}css/font-awesome/css/font-awesome.min.css' />" as="style" type="text/css" />
<link rel="stylesheet" href="<c:url value='${skinPath}css/font-awesome/css/font-awesome.min.css' />" />
<link rel="preload" href="<c:url value='${skinPath}css/jqueryui.css' />" as="style" type="text/css" />
<link rel="stylesheet" href="<c:url value='${skinPath}css/jqueryui.css' />" />
<link rel="preload" href="<c:url value='${skinPath}css/admin.css' />" as="style" type="text/css" />
<link rel="stylesheet" href="<c:url value='${skinPath}css/admin.css' />" />

<%-- <link rel="stylesheet" type="text/css" href="<c:url value='${skinPath}css/page.css' />" /> --%>
<%-- <link rel="stylesheet" type="text/css" href="<c:url value='${skinPath}css/component.css' />" /> --%>
<%-- <link rel="stylesheet" type="text/css" href="<c:url value='${skinPath}css/layout.css' />" />  --%>


<script type="text/javascript" src="<c:url value='${skinPath}js/jquery.js' />"></script>
<script type="text/javascript" src="<c:url value='${skinPath}js/jqueryui.js' />"></script>
<script type="text/javascript" src="<c:url value='${skinPath}js/jquery.menu.js' />"></script>
<script type="text/javascript" src="<c:url value='${skinPath}js/jquery.anchorScroll.js' />"></script>
<script type="text/javascript" src="<c:url value='${skinPath}js/common_function.js' />"></script>

<script src="<c:url value='${skinPath}js/DialogToastGridInterface.js' />"></script>
<script src="<c:url value='${skinPath}js/DataManagerWithToastGrid.js' />"></script>
<script src="<c:url value='${skinPath}js/ToastGridPaginationReadData.js' />"></script>
<script src="<c:url value='${skinPath}js/ToastGridSimpleReadData.js' />"></script>
<script src="<c:url value='${skinPath}js/DialogUpdateFrmInterface.js' />"></script>
<script src="<c:url value='${skinPath}js/DataManagerWithForm.js' />"></script>
<script src="<c:url value='${skinPath}js/jquery.excel.upload.form.grid.js' />"></script>
<script src="<c:url value='${skinPath}js/jquery.deserialize.js' />"></script>
<script src="<c:url value='/'/>skin/basic/js/MemberManager.js" type="text/javascript"></script>
<script src="<c:url value='/'/>skin/basic/js/FormDataSender.js" type="text/javascript"></script>
<script src="<c:url value='/'/>skin/basic/js/FormDataSaver.js" type="text/javascript"></script>
<script src="<c:url value='/'/>plugin/editor/smarteditor2/js/service/HuskyEZCreator.js" type="text/javascript"></script>
<link rel="preload" href="<c:url value='/'/>msg/buildJsMsg.jsp" type="text/javascript" as="script" />
<script src="<c:url value='/'/>msg/buildJsMsg.jsp" type="text/javascript"></script>
<!-- <script src="/msg/buildJsMsg.jsp" type="text/javascript"></script> -->
<jsp:include page="../inc/inc.js.init.objs.jsp"></jsp:include>



<%-- <script type="text/javascript" src="<c:url value='${skinPath}js/admin.js' />"></script> --%>

<!--[if lte IE 8]>
<script src="${skinPath}js/html5.js"></script>
<![endif]-->

</head>
<body>
	<jsp:include page="./html.admin.header.jsp" />
	<div id="container" class="">

		<h1 id="container_title">${progrm_korean_nm}</h1>
		<div class="container_wr">
			<jsp:include page="${view_jsp_path}" />
		</div>
	</div>
	<jsp:include page="./html.admin.footer.jsp" />

</body>

</html>