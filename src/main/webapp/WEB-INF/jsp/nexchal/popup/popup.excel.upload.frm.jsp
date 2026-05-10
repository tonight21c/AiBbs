<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<c:set var="excelUploadRefresh" value="excelUploadRefresh"></c:set>

<h1 style="font-size: 2em; margin-bottom: 10px">엑셀업로드</h1>
<div style="width: 100%">
	


<!-- 목록/저장버튼  -->



<c:forEach items="${excelUploadMasterInfoLst}" var="excelUploadMasterInfoLst">
	<c:set var="dataSourceName" value="${excelUploadMasterInfoLst.upload_frm_name}_dataSource" scope="page" />
	<c:set var="gridInstanceName" value="${excelUploadMasterInfoLst.upload_frm_name}_gridInstance" scope="page" />
	<c:set var="columnsVarName" value="${excelUploadMasterInfoLst.upload_frm_name}_columnsInfo" scope="page" />	
	<c:set var="gridDivId" value="${excelUploadMasterInfoLst.upload_frm_name}_grid" scope="page" />
	
	<div id="${gridDivId }"></div>
	
	
	<c:set var="dataManagerName" value="${excelUploadMasterInfoLst.upload_frm_name}_dataManagerWithToastGrid"/>
	<c:set var="gridConfigName" value="${excelUploadMasterInfoLst.upload_frm_name}_gridConfig"/>
	
	
	<c:set var="readDataSourceName" value="${excelUploadMasterInfoLst.upload_frm_name}_readDataSource"/>	
	<c:set var="modifyDataSourceName" value="${excelUploadMasterInfoLst.upload_frm_name}_modifyDataSource"/>
	
	<%-- 토스트 그리드 컬럼 설정 --%>	
	<jsp:include page="../grid/toast/inc.grid.multigrid.columns.jsp">
		<jsp:param name="columnsVarName" value="${columnsVarName}"/>	
	</jsp:include>
	
	
	<jsp:include page="../grid/toast/inc.grid.data.dummy.read.jsp">
		<jsp:param name="readDataUrl" value="${excelUploadMasterInfoLst.get_data_url}" />			
		<jsp:param name="dataSourceName" value="${readDataSourceName }" />	
		<jsp:param name="copyToExcelDownloadFnc" value="null"/>			
	</jsp:include>
	
	<jsp:include page="../grid/toast/inc.grid.data.modify.jsp">	
		<jsp:param name="dataSourceName" value="${modifyDataSourceName }" />
		<jsp:param name="modifyDataUrl" value="${excelUploadMasterInfoLst.create_data_url}" />
	</jsp:include>
	
	
	
	<jsp:include page="../grid/toast/inc.init.grid.config.jsp">
		<jsp:param name="gridDivId" value="${gridDivId}"/>
		<jsp:param name="dataSourceName" value="${dataSourceName }"/>	
		<jsp:param name="gridInstanceName" value="${gridInstanceName }"/>	
		<jsp:param name="columnsVarName" value="${columnsVarName}"/>
		
		<jsp:param name="gridConfigName" value="${gridConfigName}"/>
		
		<jsp:param name="readDataName" value="${readDataSourceName}"/>
		<jsp:param name="modifyDataName" value="${modifyDataSourceName}"/>		
		
		<jsp:param name="usePageOptions" value="false" />
		<jsp:param name="useCheckbox" value="true" />	
		<jsp:param name="bodyHeight" value="500" />
		<jsp:param name="scrollY" value="true" />
		<jsp:param name="useClient" value="false" />
	</jsp:include>
	
	
	
	<jsp:include page="../grid/toast/inc.grid.upload.refresh.jsp">
		<jsp:param name="gridInstanceName" value="${gridInstanceName}"/>	
		<jsp:param name="uploadFormName" value="${excelUploadMasterInfoLst.upload_frm_name}"/>	
	</jsp:include>
	
	<script type="text/javascript">
		var ${dataManagerName} = new DataManagerWithToastGrid(${gridConfigName});
		var ${gridInstanceName} = ${dataManagerName}.getGridInstance('${gridDivId}');
	</script>
	
</c:forEach>
</div>

<div class="board_view_bot div_excel_upload">
	<div class="div_tr">
		<div class="left_col btn1 div_td">
			<form id="excelUploadForm" enctype="multipart/form-data" method="post">
				<input type="file" name="fileObject" value="첨부파일" placeholder="첨부파일" accept=".xlsx,.xls" id="fileObject" />	
				<button class="btn file-name-txt" id="txtFileName" type="button" ></button>
				<button class="btn find-file-btn" type="button">파일찾기</button>
				<button class="btn" type="submit">업로드</button>
			</form>
		</div>

		<div class="right_col btn1 div_td">
			<button class="btn" type="button" onclick="saveExcelUploadData();">
				<spring:message code="button.save" />
			</button>
			<!-- 저장 -->
			<button class="btn" type="button" onclick="closeDialog('${param.popupDialogId}');">
				<spring:message code="button.close" />
			</button>
			<!-- 목록 -->
		</div>
	</div>
</div>


<script type="text/javascript">
function ${excelUploadRefresh}(data)
{
	<c:forEach items="${excelUploadMasterInfoLst}" var="excelUploadMasterInfoLst">
	${excelUploadMasterInfoLst.upload_frm_name}UploadRefresh(data);
	</c:forEach>
}

function saveExcelUploadData()
{
	if(confirm("저장하시겠습니까?"))
	{
		<c:forEach items="${excelUploadMasterInfoLst}" var="excelUploadMasterInfoLst">
		${dataManagerName}.modifyData(true);
		</c:forEach>
	}
}



$("#excelUploadForm").excelUploadFormEvent({
	uploadUrl : "./excelUpload.do"
	, refreshFnc : ${excelUploadRefresh}
	, btnDescFileNameSelector : "button.file-name-txt"
	, findFileBtnSelector : "button.find-file-btn"
});

</script>