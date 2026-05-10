<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>



<c:forEach var="toastGridInfo" items="${toastGridInfoLst}" varStatus="status">

	<c:set var="dataSourceName" value="${toastGridInfo.gridInstanceName}DataSource" />
	<c:set var="searchFrmName" value="${toastGridInfo.searchFrmName}" />

	<c:set var="dataManagerName" value="${toastGridInfo.gridInstanceName}DataManagerWithToastGrid" />
	<c:set var="gridConfigName" value="${toastGridInfo.gridInstanceName}GridConfig" />

	<c:set var="readDataSourceName" value="${toastGridInfo.gridInstanceName}ReadDataSource" />
	<c:set var="deleteDataSourceName" value="${toastGridInfo.gridInstanceName}DeleteDataSource" />
	<c:set var="modifyDataSourceName" value="${toastGridInfo.gridInstanceName}ModifyDataSource" />

	<c:set var="copyToExcelDownloadFnc" value="${toastGridInfo.gridInstanceName}CopyToExcelDownload" />
	<c:set var="excelDownloadFrm" value="${toastGridInfo.gridInstanceName}ExcelDownloadFrm" />

	<c:set var="columnsVarName" value="${toastGridInfo.gridInstanceName}ColumnName" />
	<c:set var="cellEventHandlerColumnsInfoName" value="${toastGridInfo.gridInstanceName}CellEventHandlerColumnsInfoName" />
	
	<c:set var="initMehtodName" value="init${toastGridInfo.gridInstanceName}" />


	<%-- 컬럼정보를 업데이트 한다. --%>
	<c:import url="/toast/grid/column/list">
		<c:param name="tbMetaUrlToastGridInfoMSq">${toastGridInfo.tbMetaUrlToastGridInfoMSq}</c:param>
		<c:param name="columnsVarName">${columnsVarName}</c:param>
		<c:param name="cellEventHandlerColumnsInfoName">${cellEventHandlerColumnsInfoName}</c:param>
	</c:import>

	<jsp:include page="../../ui/excelDownloadFrm.jsp">
		<jsp:param name="frmName" value="${excelDownloadFrm}" />
		<jsp:param name="excelDownloadUrl" value="${toastGridInfo.excelDownloadUrl}" />
		<jsp:param name="srcSearchFrmName" value="${searchFrmName }" />
		<jsp:param name="copyToExcelDownloadFnc" value="${copyToExcelDownloadFnc }" />
	</jsp:include>

	<jsp:include page="./inc.grid.data.read.jsp">
		<jsp:param name="readDataUrl" value="${toastGridInfo.readDataUrl}" />
		<jsp:param name="searchFrmId" value="${searchFrmName}" />				
		<jsp:param name="dataSourceName" value="${readDataSourceName}" />
		<jsp:param name="copyToExcelDownloadFnc" value="${copyToExcelDownloadFnc}" />
	</jsp:include>

	<jsp:include page="./inc.grid.data.delete.jsp">
		<jsp:param name="searchFrmId" value="${searchFrmName}" />
		<jsp:param name="uuidName" value="${toastGridInfo.uuid}" />
		<jsp:param name="dataSourceName" value="${deleteDataSourceName}" />
		<jsp:param name="keyFieldName" value="${toastGridInfo.keyFieldName}" />
		<jsp:param name="deleteDataUrl" value="${toastGridInfo.deleteDataUrl}" />
	</jsp:include>

	<jsp:include page="./inc.grid.data.modify.jsp">
		<jsp:param name="dataSourceName" value="${modifyDataSourceName}" />
		<jsp:param name="modifyDataUrl" value="${toastGridInfo.updateDataUrl}" />
	</jsp:include>

	<jsp:include page="./inc.init.grid.config.jsp">
		<jsp:param name="gridDivId" value="${toastGridInfo.gridDivId}" />
		<jsp:param name="dataSourceName" value="${dataSourceName}" />		
		<jsp:param name="columnsVarName" value="${columnsVarName}" />
		<jsp:param name="initialRequestYn" value="${toastGridInfo.initialRequestYn}" />
		<jsp:param name="gridConfigName" value="${gridConfigName}" />

		<jsp:param name="readDataName" value="${readDataSourceName}" />
		<jsp:param name="deleteDataName" value="${deleteDataSourceName}" />
		<jsp:param name="modifyDataName" value="${modifyDataSourceName}" />
		<jsp:param name="treeYn" value="${toastGridInfo.treeYn}" />
		<jsp:param name="treeColumnName" value="${toastGridInfo.treeColumnName}" />
		<jsp:param name="draggable" value="${toastGridInfo.draggable}" />
		<jsp:param name="useCascadingCheckbox" value="${toastGridInfo.useCascadingCheckbox}" />
	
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
			<c:if test="${toastGridInfo.eventHndrClass != null and toastGridInfo.eventHndrClass != ''}">
			eventHandlerObj = new ${toastGridInfo.eventHndrClass}(${cellEventHandlerColumnsInfoName});
			</c:if>			
			${dataManagerName} = new DataManagerWithToastGrid(${gridConfigName}, eventHandlerObj, '${toastGridInfo.keyFieldName}');
			${toastGridInfo.gridInstanceName} = ${dataManagerName}.getGridInstance('${toastGridInfo.gridDivId}');	
			${dataManagerName}.callHandlerObjsListner();//이벤트 핸들러 객체를 활용하여 이벤트 리스너 추가			
		}	
	</script>


	<section class="gridSection${status.index % 2 }">
		<c:import url="/frm/search/adm/build">
			<c:param name="tbMetaUrlSearchFrmMSq">${toastGridInfo.tbMetaUrlSearchFrmMSq}</c:param>
			<c:param name="dataManagerName">${dataManagerName}</c:param>
		</c:import>
		<div id="${toastGridInfo.gridDivId}"></div>		
		<div class="board_list_top mt10">
			<div class="fLeft">	
				<c:if test="${toastGridInfo.tbMetaUrlExcelUploadMSq != null}">
					<c:import url="/form/excel/upload/place/grid">
						<c:param name="tbMetaUrlExcelUploadMSq">${toastGridInfo.tbMetaUrlExcelUploadMSq}</c:param>
					</c:import>
				</c:if>
			</div>
		
			<div class="fRight">	
				<c:if test="${toastGridInfo.tbMetaUrlBtnMSq != null}">
					<c:import url="/btn/place/simply">
						<c:param name="tbMetaUrlBtnMSq">${toastGridInfo.tbMetaUrlBtnMSq}</c:param>
					</c:import>
				</c:if>
			</div>
			<div style="clear:both;float:none;"></div>
		</div>
		<div style="height: 20px"></div>
	</section>

</c:forEach>