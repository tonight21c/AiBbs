<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<script type="text/javascript" src="<c:url value='/skin/basic/js/admin/toastgrid/SingleGridEventHandler.js'/>"></script>
<script type="text/javascript" src="<c:url value='/skin/basic/js/admin/toastgrid/DialogItemEventHandler.js'/>"></script>
<script type="text/javascript" src="<c:url value='/skin/basic/js/admin/toastgrid/SingleGridTreeEventHandler.js'/>"></script>
<script type="text/javascript" src="<c:url value='/skin/basic/js/BrowserObjFactory.js'/>"></script>

<%--팩토리 --%>
<script type="text/javascript">
var objFactory = new BrowserObjFactory();
</script>

<%--토스트 그리드 불러오기 jsp --%>
<jsp:include page="../../../grid/toast/inc.grid.load.jsp"></jsp:include>
<%-- 포메터 --%>
<jsp:include page="../../../grid/toast/inc.grid.cell.formatter.jsp"></jsp:include>
<%-- 그리드 인터페이스 생성 함수 jsp --%>
<jsp:include page="../../../inc/inc.js.func.build.grid.interface.jsp"></jsp:include>

<%-- 버튼 배치 --%>
<c:forEach var="btnMaster" items="${btnMaster}" varStatus="status">
	<div class="${btnMaster.area_css_class}">
		<c:import url="/btn/place/simply">
			<c:param name="tbMetaUrlBtnMSq">${btnMaster.tb_meta_url_btn_m_sq}</c:param>
		</c:import>
	</div>
</c:forEach>

<div id="multiGridDiv">

	<c:import url="/toast/grid/info/list" />
	
	<section style="clear:both;float:none;"></section>
</div>

<jsp:include page="../../../inc/inc.js.func.object.frm.data.update.jsp" />
<jsp:include page="../../../inc/inc.js.func.goto.frm.jsp" />


<%--그리드 탑재 및 호출 하는 함수 --%>
<script type="text/javascript">
<c:forEach var="toastGridInfo" items="${toastGridInfoLst}" varStatus="status">
	<c:set var="initMehtodName" value="init${toastGridInfo.gridInstanceName}" />
	${initMehtodName}();
</c:forEach>
</script>

<c:forEach var="toastGridInfo" items="${toastGridInfoLst}" varStatus="status">	
	<jsp:include page="../../../popup/jsp.include.popup.inter.grid.jsp">
		<jsp:param name="gridInstanceName" value="${toastGridInfo.gridInstanceName}"/>
	</jsp:include>
</c:forEach>

<c:import url="/form/place/dialog/" charEncoding="utf-8">
	<c:param name="progrmFileNm">${progrm_file_nm }</c:param>
</c:import>

<jsp:include page="../../../ui/dialog/inc.dialog.close.jsp" />
<jsp:include page="../../../ui/dialog/inc.dialog.open.jsp" />


