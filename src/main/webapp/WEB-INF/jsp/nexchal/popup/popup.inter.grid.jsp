<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<%-- 그리드 및 UI 세팅 변수 시작 --%>
<c:set var="dataSourceName" value="${progrm_file_nm}popupDataSource" />
<c:set var="gridInstanceName" value="${progrm_file_nm}popupGridInstance" />
<c:set var="showDetailFunc" value="${progrm_file_nm}popShowDetail" />
<c:set var="columnsVarName" value="${progrm_file_nm}popupColumnsInfo" />
<c:set var="searchFrmName" value="${progrm_file_nm}popupSearchForm" />

<c:set var="pageIndexName" value="${progrm_file_nm}popupPageIndexName" />

<c:set var="gridDivId" value="${progrm_file_nm}popupGrid" />

<c:set var="selectItemAndSendData" value="${progrm_file_nm}selectItemAndSendData" />



<%-- controller메소드에서 지정하면 됨 --%>
<%-- <c:set var="readDataUrl" value="./ajaxLst.do" /> --%>
<c:set var="initMehtodName" value="${progrm_file_nm}initPopupToastGrid" />
<%-- keyParamName, keyFieldName 값 제거 --%>
<c:set var="keyFieldName" value="garbage" />
<c:set var="simpleClickHndlr" value="popupListItemClicked"/>

<%-- 토스트 그리드 정보를 활용하여 키 컬럼 추출 keyFieldName추출 --%>
<c:forEach items="${toastGridColumnInfo}" var="toastGridColumnInfo" varStatus="status">
	<c:if test="${toastGridColumnInfo.key_field_yn == 'true'}">
		<c:set var="keyFieldName" value="${toastGridColumnInfo.name}" />
	</c:if>
</c:forEach>

<c:set var="dataManagerName" value="popupDataManagerWithToastGrid"/>
<c:set var="gridConfigName" value="popupGridConfig"/>

<c:set var="readDataSourceName" value="popupReadDataSource"/>

<jsp:include page="../grid/toast/inc.grid.columns.click.hndlr.jsp">	
	<jsp:param name="functionSignature" value="${simpleClickHndlr }"/>		
</jsp:include>

<%-- 토스트 그리드 datasource 세팅 jsp --%>
<jsp:include page="../grid/toast/inc.grid.data.read.jsp">
	<jsp:param name="readDataUrl" value="${readDataUrl}" />
	<jsp:param name="searchFrmId" value="${searchFrmName}" />	
	<jsp:param name="dataSourceName" value="${readDataSourceName }" />	
	<jsp:param name="copyToExcelDownloadFnc" value="${copyToExcelDownloadFnc}"/>
	<jsp:param name="pageIndexName" value="${pageIndexName }" />	
</jsp:include>

<%-- 토스트 그리드 컬럼 설정 --%>
<jsp:include page="../grid/toast/inc.grid.columns.jsp">
	<jsp:param name="columnsVarName" value="${columnsVarName}"/>	
</jsp:include>

<%-- 필요시 datasource.jsp에 아래의 값을 올려야 할 것 --%>
<%-- 	<jsp:param name="keyParamName" value="${keyParamName}" />	 --%>
<%-- 	<jsp:param name="keyFieldName" value="${keyFieldName}" /> --%>



<jsp:include page="../grid/toast/inc.init.grid.config.jsp">
	<jsp:param name="gridDivId" value="${gridDivId}"/>
	<jsp:param name="dataSourceName" value="${dataSourceName }"/>	
	<jsp:param name="gridInstanceName" value="${gridInstanceName }"/>	
	<jsp:param name="columnsVarName" value="${columnsVarName}"/>
	
	<jsp:param name="gridConfigName" value="${gridConfigName}"/>
	
	<jsp:param name="readDataName" value="${readDataSourceName}"/>		
	
	<jsp:param name="usePageOptions" value="true" />
	<jsp:param name="useCheckbox" value="false" />	
	<jsp:param name="minBodyHeight" value="400" />
	
</jsp:include>

<script type="text/javascript">
	var ${dataManagerName} = null
	var ${gridInstanceName} = null
</script>


<script type="text/javascript">
function ${initMehtodName}()
{
	${dataManagerName} = new DataManagerWithToastGrid(${gridConfigName});
	${gridInstanceName} = ${dataManagerName}.getGridInstance('${gridDivId}');	
	
	<jsp:include page="../grid/toast/inc.grid.add.event.hndlr.jsp">	
		<jsp:param name="dataManagerName" value="${dataManagerName}" />		
		<jsp:param name="simpleClickHndlr" value="${simpleClickHndlr}" />
		<jsp:param name="useScriptTag" value="N" />
	</jsp:include>
}

</script>

<script type="text/javascript">
/**
 * 선택된 아이템으로 grid에 전달
 */ 
function ${selectItemAndSendData}(event)
{	
	// 그리드 interface 이름이 넘어와야 상호 작용할 수 있음.
	if(!${param.interfaceName}) return;
	if(!${param.interfaceName}.dialogListItemClicked) return;
	
	// setColumnNames - controller 메소드에서 이름 지정함
	${param.interfaceName}.dialogListItemClicked(event);

	
	closeDialog('${param.popupDialogId}');	
	
}
</script>


<noscript>자바스크립트를 지원하지 않는 브라우저에서는 일부 기능을 사용하실 수 없습니다.</noscript>
<section>
	<div id="popupContents" class="content">
		<!-- 조회 영역 -->
		<form name="${searchFrmName}" id="${searchFrmName}" class="local_sch03 local_sch" action="#;" method="post" onsubmit="${dataManagerName}.readData();; return false;" autocomplete="off">
			<div class="sch_last">
				<sec:csrfInput/>
				<c:forEach items="${searchFrmInfo}" var="frmInfo" varStatus="staus">
					<div style="float: left; margin-right: 20px;">
						<span style="font-weight: bold;">${frmInfo.title }</span>
						<jsp:include page="../form/form.ctrl.jsp" flush="true">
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

	

		<!-- Grid div -->
		<div id="${gridDivId}"></div>

		
		<div class="board_view_bot">
				<div class="left_col btn3"></div>
	
				<div class="right_col btn1">
					<button class="btn" type="button" onclick="closeDialog('${param.popupDialogId}');">
						<spring:message code="button.close" />
					</button>
					
					
					<!-- 목록 -->
				</div>
			</div>

	</div>
</section>
<script type="text/javascript">
${initMehtodName}();
</script>

<!-- 엑셀다운로드 폼 영역 종료 -->