<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<script type="text/javascript" src="<c:url value='/skin/basic/js/admin/toastgrid/SubjectGridEventHandler.js'/>"></script>
<script type="text/javascript" src="<c:url value='/skin/basic/js/admin/toastgrid/DialogItemEventHandler.js'/>"></script>
<script type="text/javascript" src="<c:url value='/skin/basic/js/admin/toastgrid/SingleGridEventHandler.js'/>"></script>
<script type="text/javascript" src="<c:url value='/skin/basic/js/admin/toastgrid/SingleGridTreeEventHandler.js'/>"></script>
<script type="text/javascript" src="<c:url value='/skin/basic/js/admin/toastgrid/TreeGridCheckEventHandler.js'/>"></script>
<script type="text/javascript" src="<c:url value='/skin/basic/js/BrowserObjFactory.js'/>"></script>

<%-- 브라우져 객체를 담는 팩토리 --%>
<script type="text/javascript">
var objFactory = new BrowserObjFactory();
</script>

 

<c:set var="uuidName" value="uuid" />
<c:set var="afterCellChnagedFunc" value="afterCellChnagedFunc" />

<%-- <jsp:include page="../../../grid/toast/inc.grid.columns.click.hndlr.jsp">	 --%>
<%-- 	<jsp:param name="functionSignature" value="${simpleClickHndlr }"/>		 --%>
<%-- </jsp:include> --%>



<%--토스트 그리드 불러오기 jsp --%>
<jsp:include page="../../../grid/toast/inc.grid.load.jsp"></jsp:include>
<%-- 포메터 --%>
<jsp:include page="../../../grid/toast/inc.grid.cell.formatter.jsp"></jsp:include>

<jsp:include page="../../../inc/inc.js.func.build.grid.interface.jsp"></jsp:include>

<%-- cell값 변경 이후 수행하는 함수 - 그리드에서 값을 수정 및 저장ㅎ는 페이지에서 주로 쓰인다. --%>
<jsp:include page="../../../grid/toast/inc.grid.after.changed.jsp">
	<jsp:param name="afterCellChnagedFunc" value="${afterCellChnagedFunc}" />
</jsp:include>



<style type="text/css">

#multiGridDiv{position:relative;}
#multiGridDiv section{ width: 49.5%;}

#multiGridDiv > section.gridSection0 { float:left; }
#multiGridDiv > section.gridSection1 { float:right; }


</style>

<c:forEach var="btnMaster" items="${btnMaster}" varStatus="status">
	<div class="${btnMaster.area_css_class}">
		<c:import url="/btn/place/simply">
			<c:param name="tbMetaUrlBtnMSq">${btnMaster.tb_meta_url_btn_m_sq}</c:param>
		</c:import>
	</div>
</c:forEach>


<div id="multiGridDiv">
	<%--/WEB-INF/jsp/nexchal/grid/toast/inc.grid.info.lst.jsp 에서 확인할 것 --%>
	<c:import url="/toast/grid/info/list" />
	<section style="clear:both;float:none;"></section>
</div>

<jsp:include page="../../../inc/inc.js.func.object.frm.data.update.jsp" />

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



<jsp:include page="../../../ui/dialog/inc.dialog.close.jsp" />
<jsp:include page="../../../ui/dialog/inc.dialog.open.jsp" />