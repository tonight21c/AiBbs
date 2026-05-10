<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<script type="text/javascript" src="<c:url value='/skin/basic/js/admin/toastgrid/SingleGridEventHandler.js'/>"></script>

<%--토스트 그리드 불러오기 jsp --%>
<jsp:include page="../../grid/toast/inc.grid.load.jsp"></jsp:include>
<%-- 포메터 --%>
<jsp:include page="../../grid/toast/inc.grid.cell.formatter.jsp"></jsp:include>
<%-- 그리드 인터페이스 생성 함수 jsp --%>
<jsp:include page="../../inc/inc.js.func.build.grid.interface.jsp"></jsp:include>
<jsp:include page="../../inc/inc.js.ajax.submit.jsp"></jsp:include>

<%-- 데이터 폼 목록을 돌면서 section 태그 안에 개별적인 양식을 담는다 --%>
<c:forEach items="${dataModifyFormLst}" var="frmInfo" varStatus="staus">

	<section id="${frmInfo.section_ordr}" class="${frmInfo.css_class}">
		<h1>${frmInfo.title}</h1>
		<c:choose>
			<c:when test="${frmInfo.data_modify_section_type == 'MainExcelUpload'}">
				<%--main.excel.upload.jsp 파일 찾아볼 것 --%>	
				<c:import url="/form/excel/upload/place/simply">
					<c:param name="uploadUrl">./excelUpload.do</c:param>
				</c:import>
			</c:when>
			<c:when test="${frmInfo.data_modify_section_type == 'ToastGrid'}">
				<%--/WEB-INF/jsp/nexchal/grid/toast/inc.grid.info.lst.jsp 에서 확인할 것 --%>					
				<c:import url="/toast/grid/info/list">
					<c:param name="tbMetaUrlToastGridInfoMSq">${frmInfo.tb_meta_url_toast_grid_info_m_sq}</c:param>
				</c:import>			
			</c:when>
			<c:when test="${frmInfo.data_modify_section_type == 'FormTable'}">				
				<c:import url="${frmInfo.modify_frm_url }" charEncoding="utf-8">					
				</c:import>				
			</c:when>
		</c:choose>
	
	</section>

</c:forEach>

<jsp:include page="../../inc/inc.js.param.input.jsp" />

<script type="text/javascript">

<c:forEach var="frmInfo" items="${dataModifyFormLst}" varStatus="status">
	<c:if test="${frmInfo.data_modify_section_type == 'ToastGrid'}">
		<c:set var="initMehtodName" value="init${frmInfo.grid_instance_name}" />		
		${initMehtodName}();
	</c:if>
</c:forEach>

</script>
<%-- 메인 엑셀업로드폼 세팅 --%>
<script type="text/javascript">

$(document).ready(function(){
	let interfacingObjAr = [];
	<c:forEach var="frmInfo" items="${dataModifyFormLst}" varStatus="status">
		<%-- 토스트 그리드 데이터 메니저 밀어 넣기 --%>
		<c:if test="${frmInfo.data_modify_section_type == 'ToastGrid' }">
			<c:set var="dataManagerName" value="${frmInfo.grid_instance_name}DataManagerWithToastGrid" />
			interfacingObjAr.push(${dataManagerName});
		</c:if>
		
		<%-- 폼 데이터 매니저 밀어 넣기 --%>
		<c:if test="${frmInfo.data_modify_section_type == 'FormTable'}">
			<c:set var="dataManagerName" value="${frmInfo.modify_frm_name}DataManagerWithForm" />			
			interfacingObjAr.push(${dataManagerName});
		</c:if>
	
	</c:forEach>

	$("#mainExcelUploadForm").excelUploadFormEvent({
		uploadUrl : "./excelUpload.do"
		, btnDescFileNameSelector : "button.file-name-txt"
		, interfacingObj : interfacingObjAr
		, findFileBtnSelector : "button.find-file-btn"
	});
});



</script>
