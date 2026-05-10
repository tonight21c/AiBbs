<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<%-- 그리드 및 UI 세팅 변수 시작 --%>
<c:set var="dataSourceName" value="dataSource" scope="page" />
<c:set var="gridInstanceName" value="gridInstance" scope="page" />
<c:set var="showDetailFunc" value="showDetail" scope="page" />
<c:set var="columnsVarName" value="columnsInfo" scope="page" />
<c:set var="searchFrmName" value="searchForm" scope="page" />
<c:set var="copyToExcelDownloadFnc" value="copyToExcelDownload" scope="page" />
<c:set var="saveFuncName" value="saveData" scope="page" />
<c:set var="insertDialogFrmName" value="insertDialogFrm" scope="page" />
<c:set var="updateDialogFrmName" value="updateDialogFrm" scope="page" />
<c:set var="updFrmName" value="updFrm" scope="page" />
<c:set var="insFrmName" value="insFrm" scope="page" />
<c:set var="selectDtlUrl" value="./ajaxUpdateFrm.do" scope="page" /> <%-- 상세보기 ajax url --%>
<c:set var="pageIndexName" value="pageIndexName" scope="page" />
<c:set var="tblWrpDivName" value="tblWrpDivName" scope="page" />
<c:set var="gridDivId" value="grid" scope="page" />
<c:set var="readDataUrl" value="./ajaxLst.do" scope="page" />
<c:set var="deleteDataUrl" value="./ajaxDelete.do" scope="page" />
<c:set var="updateDataUrl" value="./ajaxUpdate.do" scope="page" />
<c:set var="insertDataUrl" value="./ajaxInsert.do" scope="page" />
<c:set var="queryDataBtnFunc" value="selectListManage" scope="page" />
<c:set var="deleteDataBtnFunc" value="deleteDataGrid" scope="page" />
<c:set var="afterCellChnagedFunc" value="afterCellChnagedFunc" scope="page" />
<c:set var="appendRowFunc" value="appendRowFunc" scope="page" />

<c:set var="uuidName" value="uuid" scope="page" />
<%-- keyParamName, keyFieldName 값 제거 --%>
<c:set var="keyFieldName" value="garbage" scope="page" />
<c:set var="simpleClickHndlr" value="simpleClickHndlr" scope="page" />

<%-- 토스트 그리드 정보를 활용하여 키 컬럼 추출 keyFieldName추출 --%>
<c:forEach items="${toastGridColumnInfo}" var="toastGridColumnInfo" varStatus="status">
	<c:if test="${toastGridColumnInfo.key_field_yn == 'true'}">
		<c:set var="keyFieldName" value="${toastGridColumnInfo.name}" scope="page" />
	</c:if>
</c:forEach>
<c:set var="dataManagerName" value="dataManagerWithToastGrid" scope="page" />
<c:set var="gridConfigName" value="gridConfig" scope="page" />

<c:set var="readDataSourceName" value="readDataSource" scope="page" />
<c:set var="deleteDataSourceName" value="deleteDataSource" scope="page" />
<c:set var="modifyDataSourceName" value="modifyDataSource" scope="page" />



<%--토스트 그리드 불러오기 jsp --%>
<jsp:include page="../../../grid/toast/inc.grid.load.jsp"></jsp:include>

<!-- 엑셀다운로드 폼 영역 시작 -->
<jsp:include page="../../../ui/excelDownloadFrm.jsp">
	<jsp:param name="frmName" value="excelDownloadFrm" />
	<jsp:param name="excelDownloadUrl" value="./excelDownload.do" />
	<jsp:param name="srcSearchFrmName" value="${searchFrmName }" />
	<jsp:param name="copyToExcelDownloadFnc" value="${copyToExcelDownloadFnc }" />	
</jsp:include>


<jsp:include page="../../../grid/toast/inc.grid.after.changed.jsp">
	<jsp:param name="afterCellChnagedFunc" value="${afterCellChnagedFunc}"/>	
	<jsp:param name="gridInstanceName" value="${gridInstanceName }"/>
</jsp:include>

<jsp:include page="../../../popup/jsp.include.popup.inter.grid.old.jsp">
	<jsp:param name="gridInstanceName" value="${gridInstanceName }"/>
</jsp:include>

<%-- 토스트 그리드 datasource 세팅 jsp --%>
<jsp:include page="../../../grid/toast/inc.grid.data.read.jsp">
	<jsp:param name="readDataUrl" value="${readDataUrl}" />
	<jsp:param name="searchFrmId" value="${searchFrmName}" />	
	<jsp:param name="dataSourceName" value="${readDataSourceName }" />	
	<jsp:param name="copyToExcelDownloadFnc" value="${copyToExcelDownloadFnc}"/>
	<jsp:param name="pageIndexName" value="${pageIndexName }" />	
</jsp:include>

<jsp:include page="../../../grid/toast/inc.grid.data.delete.jsp">	
	<jsp:param name="searchFrmId" value="${searchFrmName}" />	
	<jsp:param name="uuidName" value="${uuidName}" />
	<jsp:param name="dataSourceName" value="${deleteDataSourceName }" />			
	<jsp:param name="keyFieldName" value="${keyFieldName}" />
	<jsp:param name="deleteDataUrl" value="${deleteDataUrl}" />	
</jsp:include>

<jsp:include page="../../../grid/toast/inc.grid.data.modify.jsp">	
	<jsp:param name="dataSourceName" value="${modifyDataSourceName }" />
	<jsp:param name="modifyDataUrl" value="${updateDataUrl}" />
</jsp:include>

<%-- 필요시 datasource.jsp에 아래의 값을 올려야 할 것 --%>
<%-- 	<jsp:param name="keyParamName" value="${keyParamName}" />	 --%>
<%-- 	<jsp:param name="keyFieldName" value="${keyFieldName}" /> --%>


<%-- 토스트 그리드 컬럼 설정 --%>
<jsp:include page="../../../grid/toast/inc.grid.columns.jsp">
	<jsp:param name="columnsVarName" value="${columnsVarName}"/>	
</jsp:include>

<%-- <jsp:include page="../../../grid/toast/inc.grid.call.jsp"> --%>
<jsp:include page="../../../grid/toast/inc.init.grid.config.jsp">
	<jsp:param name="gridDivId" value="${gridDivId}"/>
	<jsp:param name="dataSourceName" value="${dataSourceName }"/>	
	<jsp:param name="gridInstanceName" value="${gridInstanceName }"/>	
	<jsp:param name="columnsVarName" value="${columnsVarName}"/>
	
	<jsp:param name="gridConfigName" value="${gridConfigName}"/>
	
	<jsp:param name="readDataName" value="${readDataSourceName}"/>
	<jsp:param name="deleteDataName" value="${deleteDataSourceName}"/>
	<jsp:param name="modifyDataName" value="${modifyDataSourceName}"/>		
	
	<jsp:param name="usePageOptions" value="true" />
	<jsp:param name="useCheckbox" value="true" />	
	<jsp:param name="minBodyHeight" value="400" />
	
</jsp:include>


<script type="text/javascript">
	var ${dataManagerName} = null
	var ${gridInstanceName} = null
</script>


<script type="text/javascript">
$(document).ready(function(){
	${dataManagerName} = new DataManagerWithToastGrid(${gridConfigName});
	${gridInstanceName} = ${dataManagerName}.getGridInstance('${gridDivId}');	
	
	<jsp:include page="../../../grid/toast/inc.grid.add.event.hndlr.jsp">	
		<jsp:param name="dataManagerName" value="${dataManagerName}" />
		<jsp:param name="afterCellChnagedFunc" value="${afterCellChnagedFunc}" />
		<jsp:param name="simpleClickHndlr" value="${simpleClickHndlr}" />
		<jsp:param name="useScriptTag" value="N" />
	</jsp:include>
});

</script>




<jsp:include page="../../../grid/toast/inc.grid.cell.formatter.jsp"></jsp:include>

<jsp:include page="../../../grid/toast/inc.grid.columns.click.hndlr.jsp">	
	<jsp:param name="functionSignature" value="${simpleClickHndlr }"/>		
</jsp:include>





<noscript>자바스크립트를 지원하지 않는 브라우저에서는 일부 기능을 사용하실 수 없습니다.</noscript>
<section>
	<div id="contents" class="content">
		<!-- 조회 영역 -->
		<form name="${searchFrmName}" id="${searchFrmName}" class="local_sch03 local_sch" action="#;" method="post" onsubmit="${dataManagerName}.readData(); return false;">
			<div class="sch_last">
				<sec:csrfInput/>
				<c:forEach items="${searchFrmInfo}" var="frmInfo" varStatus="staus">
					<div style="float: left; margin-right: 20px;">
						<span style="font-weight: bold;">${frmInfo.title }</span>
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
				<button class="btn" onclick="${dataManagerName}.appendRow(); return false;">
					<spring:message code="button.add" />
				</button>
				
				<button class="btn" onclick="${dataManagerName}.modifyData(true);">
					<spring:message code="button.save" />
				</button>
				
				<button class="btn" onclick="excelDownload();">
					<spring:message code="button.excel" />
				</button>
				<!-- 삭제 -->
				<button class="btn" onclick="${dataManagerName}.deleteData(true); return false;">
					<spring:message code="button.delete" />
				</button>
			</div>
		</div>

		<!-- Grid div -->
		<div id="${gridDivId}"></div>

		
		<div style="height: 20px"></div>

	</div>
</section>



<jsp:include page="../../../ui/dialog/inc.dialog.close.jsp" />
<jsp:include page="../../../ui/dialog/inc.dialog.open.jsp" />
<!-- 엑셀다운로드 폼 영역 종료 -->