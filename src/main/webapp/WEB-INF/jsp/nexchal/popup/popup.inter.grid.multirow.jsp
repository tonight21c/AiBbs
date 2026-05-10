<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<c:set var="uuidName" value="uuid" />

<div>
	<c:forEach var="toastGridInfo" items="${toastGridInfoLst}" varStatus="status">
	
		<c:set var="dataSourceName" value="${toastGridInfo.gridInstanceName}DataSource" />
		<c:set var="searchFrmName" value="${toastGridInfo.searchFrmName}" />
	
		<c:set var="dataManagerName" value="${toastGridInfo.gridInstanceName}DataManagerWithToastGrid" />
		<c:set var="gridConfigName" value="${toastGridInfo.gridInstanceName}GridConfig" />
	
		<c:set var="readDataSourceName" value="${toastGridInfo.gridInstanceName}ReadDataSource" />
		<c:set var="deleteDataSourceName" value="${toastGridInfo.gridInstanceName}DeleteDataSource" />
		<c:set var="modifyDataSourceName" value="${toastGridInfo.gridInstanceName}ModifyDataSource" />	
	
		<c:set var="columnsVarName" value="${toastGridInfo.gridInstanceName}ColumnName" />
		<c:set var="cellEventHandlerColumnsInfoName" value="${toastGridInfo.gridInstanceName}CellEventHandlerColumnsInfoName" />
		
		<c:set var="initMehtodName" value="${toastGridInfo.gridInstanceName}InitPopupToastGrid" />
	
	
		<%-- 컬럼정보를 업데이트 한다. --%>
		<c:import url="/toast/grid/column/list">
			<c:param name="tbMetaUrlToastGridInfoMSq">${toastGridInfo.tbMetaUrlToastGridInfoMSq}</c:param>
			<c:param name="columnsVarName">${columnsVarName}</c:param>
			<c:param name="cellEventHandlerColumnsInfoName">${cellEventHandlerColumnsInfoName}</c:param>
		</c:import>
	
		<jsp:include page="../grid/toast/inc.grid.data.read.jsp">
			<jsp:param name="readDataUrl" value="${toastGridInfo.readDataUrl}" />
			<jsp:param name="searchFrmId" value="${searchFrmName}" />			
			<jsp:param name="dataSourceName" value="${readDataSourceName}" />
			<jsp:param name="copyToExcelDownloadFnc" value="null" />
		</jsp:include>
	
		<jsp:include page="../grid/toast/inc.init.grid.config.jsp">
			<jsp:param name="gridDivId" value="${toastGridInfo.gridDivId}" />
			<jsp:param name="dataSourceName" value="${dataSourceName}" />		
			<jsp:param name="columnsVarName" value="${columnsVarName}" />
	
			<jsp:param name="gridConfigName" value="${gridConfigName}" />
	
			<jsp:param name="readDataName" value="${readDataSourceName}" />
			<jsp:param name="initialRequestYn" value="${toastGridInfo.initialRequestYn}" />
			
			<jsp:param name="treeYn" value="${toastGridInfo.treeYn}" />
			<jsp:param name="treeColumnName" value="${toastGridInfo.treeColumnName}" />
			<jsp:param name="draggable" value="${toastGridInfo.draggable}" />
			<jsp:param name="useCascadingCheckbox" value="false" />
			
	
			<jsp:param name="usePageOptions" value="${toastGridInfo.usePageOptions}" />
			<jsp:param name="useCheckbox" value="${toastGridInfo.useCheckbox}" />
			<jsp:param name="minBodyHeight" value="${toastGridInfo.minHeight}" />
			<jsp:param name="bodyHeight" value="${toastGridInfo.height}" />
			<jsp:param name="perPage" value="${toastGridInfo.perPage}" />
			<jsp:param name="useClient" value="${toastGridInfo.useClient}" />
			<jsp:param name="scrollY" value="${toastGridInfo.scrolly}" />
			<jsp:param name="scrollX" value="${toastGridInfo.scrollx}" />
		</jsp:include>
		
		<script type="text/javascript">
			var ${dataManagerName} = null;
			var ${toastGridInfo.gridInstanceName} = null;			
		</script>
	
	
		<script type="text/javascript">
			function ${initMehtodName}(){
				// 이벤트 처리 클래스
				
				let eventHandlerObj = null;
				<c:if test="${toastGridInfo.eventHndrClass != null}">
				eventHandlerObj = new ${toastGridInfo.eventHndrClass}(${cellEventHandlerColumnsInfoName});
				</c:if>			
				${dataManagerName} = new DataManagerWithToastGrid(${gridConfigName}, eventHandlerObj);
				${toastGridInfo.gridInstanceName} = ${dataManagerName}.getGridInstance('${toastGridInfo.gridDivId}');	
				${dataManagerName}.callHandlerObjsListner();//이벤트 핸들러 객체를 활용하여 이벤트 리스너 추가
			}
		</script>
	
	
		<section>
			<c:import url="/frm/search/adm/build">
				<c:param name="tbMetaUrlSearchFrmMSq">${toastGridInfo.tbMetaUrlSearchFrmMSq}</c:param>
				<c:param name="dataManagerName">${dataManagerName}</c:param>
			</c:import>
			<div id="${toastGridInfo.gridDivId}"></div>
			<div style="height: 20px"></div>
		</section>
	
	</c:forEach>
	<section style="clear:both;float:none;"></section>
	<div class="board_view_bot">
		<div class="left_col btn3"></div>

		<div class="right_col btn1">
			<%-- 체크된 행 추가 관련 수행 함수는 바로 아래 onclick 구문을 살펴봐야 함. --%>
			<button class="btn" onclick="${param.interfaceName}.addMultiRow(popupGridInstance);closeDialog('${param.popupDialogId}');">
				<spring:message code="button.add" />
			</button>
			<button class="btn" onclick="closeDialog('${param.popupDialogId}');">
				<spring:message code="button.close" />
			</button>
			<!-- 목록 -->
		</div>
	</div>
</div>

<script type="text/javascript">
<c:forEach var="toastGridInfo" items="${toastGridInfoLst}" varStatus="status">
	<c:set var="initMehtodName" value="${toastGridInfo.gridInstanceName}InitPopupToastGrid" />
	${initMehtodName}();
</c:forEach>
</script>

<!-- 엑셀다운로드 폼 영역 종료 -->