<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<%-- 그리드 및 UI 세팅 변수 시작 --%>
<c:set var="dataSourceName" value="dataSource" />
<c:set var="gridInstanceName" value="gridInstance" />
<c:set var="showDetailFunc" value="showDetail" />
<c:set var="columnsVarName" value="columnsInfo" />
<c:set var="searchFrmName" value="progrmManageForm" />
<c:set var="copyToExcelDownloadFnc" value="copyToExcelDownload" />
<c:set var="saveFuncName" value="saveProgram" />
<c:set var="insertDialogFrmName" value="insertDialogFrm" />
<c:set var="updateDialogFrmName" value="updateDialogFrm" />
<c:set var="excelUploadDialogFrmName" value="excelUploadDialogFrm" />
<c:set var="updFrmName" value="certUpdFrm" />
<c:set var="selectDtlUrl" value="./ajaxUpdateFrm.do" /> <%-- 상세보기 ajax url --%>
<c:set var="pageIndexName" value="pageIndexName" />
<c:set var="tblWrpDivName" value="tblWrpDivName" />

<jsp:include page="../../../ui/dialog/inc.dialog.close.jsp" />

<%--토스트 그리드 불러오기 jsp --%>
<jsp:include page="../../../grid/toast/inc.grid.load.jsp">
	<jsp:param name="gridInstanceName" value="${gridInstanceName }" />
	<jsp:param name="pageIndexName" value="${pageIndexName }" />
	<jsp:param name="initPageIndex" value="true" />
</jsp:include>

<jsp:include page="../../../grid/toast/inc.grid.call.jsp">
	<jsp:param name="gridDivId" value="grid"/>	
	<jsp:param name="gridInstanceName" value="${gridInstanceName }"/>	
	<jsp:param name="columnsVarName" value="${columnsVarName}"/>	
	<jsp:param name="initMehtodName" value="initToastGrid"/>	
	<jsp:param name="initCallYn" value="Y"/>	
	<jsp:param name="usePageOptions" value="true" />
	<jsp:param name="useCheckbox" value="true" />
	<jsp:param name="minBodyHeight" value="350" />	
</jsp:include>

<%-- 토스트 그리드 컬럼 설정 --%>
<jsp:include page="../../../grid/toast/inc.grid.columns.jsp">
	<jsp:param name="columnsVarName" value="${columnsVarName}"/>	
</jsp:include>

<script type="text/javascript">
function openDialog(id) {

    var dialog = document.getElementById(id);
    dialog.showModal();
}
</script>

<section>
	<div id="contents" class="content">
		<!-- 조회 영역 -->
		<form name="${searchFrmName}" id="${searchFrmName}" class="local_sch03 local_sch" action="#;" method="post" onsubmit="selectProgramListManage(this); return false;">
			<div class="sch_last">
				<c:forEach items="${searchFrmInfo}" var="frmInfo" varStatus="staus">
					<div style="float: left; margin-right: 20px;">
						<span style="font-weight: bold;">${frmInfo.title } : </span>						
						<jsp:include page="../../../form/form.ctrl.jsp" flush="true">
							<jsp:param name="name" value="${frmInfo.input_name }"></jsp:param>
							<jsp:param name="title" value="${frmInfo.title }"></jsp:param>
							<jsp:param name="field_typ" value="${frmInfo.input_type }"></jsp:param>
							<jsp:param name="req_yn" value="${frmInfo.req_yn }"></jsp:param>
							<jsp:param name="code_id" value="${frmInfo.code_id }"></jsp:param>
							<jsp:param name="data_type" value="${frmInfo.data_type }"></jsp:param>
							<jsp:param name="pattern" value="${frmInfo.pattern }"></jsp:param>
							<jsp:param name="upper_column_name" value="${frmInfo.upper_column_name }"></jsp:param>
							<jsp:param name="default_value" value="${frmInfo.default_value }"></jsp:param>
							<jsp:param name="upper_column_value" value="${frmInfo.upper_column_value }"></jsp:param>
							<jsp:param name="ctrl_class" value="${frmInfo.input_class}"></jsp:param>
						</jsp:include>
					</div>
				</c:forEach>
				<div style="float: left">
					<button class="btn" type="submit">
						<spring:message code="button.inquire" />
					</button>
				</div>
			</div>
		</form>
		<!--// 검색조건 -->

		<!-- 버튼 영역 -->
		<div class="board_list_top mb10">
			<div class="left_col"></div>

			<div class="right_col">
				<button class="btn" onclick="openInsertFrmDialog('${insertDialogFrmName}'); return false;">
					<spring:message code="cop.sms.addRecptn" />
				</button>
				
				<button class="btn" onclick="excelDownload();">
					<spring:message code="button.excel" />
				</button>
				<!-- 등록 -->
				<button class="btn" onclick="deleteDataGrid(); return false;">
					<spring:message code="button.delete" />
				</button>
				<!-- 삭제 -->
			</div>
		</div>

		<!-- Grid div -->
		<div id="grid"></div>

		
		<div style="height: 20px"></div>
		<div class="board_list_top mb10">
			<div class="left_col">
				<button class="btn" onclick="openDialog('${excelUploadDialogFrmName}'); excelUploadGridInit(); return false;">엑셀업로드</button>
			</div>			
		</div>
	</div>
</section>

<jsp:include page="../../../inc/inc.dialog.excel.upload.jsp">
	<jsp:param name="dialogId" value="${excelUploadDialogFrmName}" />	
	<jsp:param name="dialogTitle" value="엑셀업로드" />
	<jsp:param name="dialogFrmName" value="excelUploadFrm" />
	<jsp:param name="frmActionUrl" value="./ajaxExcelUpload.do" />
	<jsp:param name="submitFunc" value="${saveFuncName}" />	
</jsp:include>


<!-- 엑셀다운로드 폼 영역 시작 -->
<jsp:include page="../../../ui/excelDownloadFrm.jsp">
	<jsp:param name="frmName" value="excelDownloadFrm" />
	<jsp:param name="excelDownloadUrl" value="./excelDownload.do" />
	<jsp:param name="srcSearchFrmName" value="${searchFrmName }" />
	<jsp:param name="copyToExcelDownloadFnc" value="${copyToExcelDownloadFnc }" />	
</jsp:include>
<!-- 엑셀다운로드 폼 영역 종료 -->