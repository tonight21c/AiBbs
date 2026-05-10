<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<c:set var="excelUploadRefesh" value="excelUploadRefesh"></c:set>

<script type="text/javascript">
	function uploadExcelFile(obj) 
	{
		try
		{//console.log($(obj).prop("id"));
			var fileObjAr = $(obj).find("input[type='file']:first");
			var fileObj = null;
		//	console.log(fileObjAr.size());
			if(fileObjAr.size() > 0) fileObj = fileObjAr[0];
			
			//console.log(fileObj);
			
			var formData = new FormData();
			
			fileObj = fileObj.files[0];
			
			if(!fileObj) 
			{
				alert("파일을 선택해야 합니다.");
				return;
			}
			
			formData.append('excelFile', fileObj);
			
			$.ajax({
				type : "POST",
				url : "./excelUpload.do",
				enctype: 'multipart/form-data',
				data : formData , 
				processData : false ,
		        contentType : false ,
		        dataType : "json" ,
				success : function(rtn) {			
// 					console.log("message: ", rtn);
					if(!rtn) {
						alert("오류가 발생했습니다.\n관리자에게 문의하시기 바랍니다.");
						return;
					}
					//console.log(rtn);				
					${excelUploadRefesh}(rtn);
				},
				error : function(err) {
					alert("업로드한 엑셀파일을 확인하시기 바랍니다.");
					console.log("err:", err);
				}
			});
		}
		catch(e)
		{ 
			alert("오류가 발생했습니다.\n관리자에게 문의하시기 바랍니다.");
			console.log(e);
		}
	}
	
	function saveExcelUploadData()
	{		
		excelUploadGrid.request("createData", {
			url : './ajaxExcelInsert.do'
			, method : "post"
			, showConfirm : true
		});
	}
	
	function updateUploadFileName(obj, dst)
	{
		var fileName = '';
		if(obj) fileName = obj.value.split(/(\\|\/)/g).pop();
		$('#' + dst).html(fileName);
	}
</script>
<dialog id="${param.dialogId}" style="width:80%">
	<h1 style="font-size: 2em; margin-bottom: 10px">${param.dialogTitle}</h1>
	<div style="width: 100%">
		<div id="excelUploadGridDiv"></div>
	</div>
	
	<!-- 목록/저장버튼  -->
	<div class="board_view_bot div_excel_upload">
		<div class="div_tr">
			<div class="left_col btn1 div_td">
				<form id="excelUploadForm" enctype="multipart/form-data" onsubmit="uploadExcelFile(this); return false;" method="post">
					<input type="file" onchange="updateUploadFileName(this, 'txtFileName')" name="fileObject" value="첨부파일" placeholder="첨부파일" accept=".xlsx,.xls" id="fileObject" />	
					<button class="btn file_name_txt" id="txtFileName" type="button" onclick="$('#fileObject').trigger('click')"></button>
					<button class="btn" type="button" onclick="$('#fileObject').trigger('click')">파일찾기</button>
					<button class="btn" type="submit">업로드</button>
				</form>
			</div>
	
			<div class="right_col btn1 div_td">
				<button class="btn" type="button" onclick="saveExcelUploadData();">
					<spring:message code="button.save" />
				</button>
				<!-- 저장 -->
				<button class="btn" type="button" onclick="closeDialog('${param.dialogId}');">
					<spring:message code="button.close" />
				</button>
				<!-- 목록 -->
			</div>
		</div>
	</div>
</dialog>

<c:forEach items="${excelUploadMasterInfoLst}" var="excelUploadMasterInfoLst">
	<c:set var="dataSourceName" value="${excelUploadMasterInfoLst.upload_form_name}_dataSource" scope="page" />
	<c:set var="gridInstanceName" value="${excelUploadMasterInfoLst.upload_form_name}_gridInstance" scope="page" />
	<c:set var="columnsVarName" value="${excelUploadMasterInfoLst.upload_form_name}_columnsInfo" scope="page" />
	<c:set var="searchFrmName" value="${excelUploadMasterInfoLst.upload_form_name}" scope="page" />
	<c:set var="gridDivId" value="${excelUploadMasterInfoLst.upload_form_name}_grid" scope="page" />
	
	<jsp:include page="../grid/toast/inc.grid.datasource.ins.jsp">
		<jsp:param name="dataSourceName" value="${dataSourceName}" />
		<jsp:param name="createDataUrl" value="./ajaxExcelInsert.do" />	
	</jsp:include>
	
	<jsp:include page="../grid/toast/inc.grid.call.jsp">
		<jsp:param name="gridInstanceName" value="excelUploadGrid" />
		<jsp:param name="columnsVarName" value="${columnsVarName}" />
		<jsp:param name="gridDivId" value="excelUploadGridDiv" />
		<jsp:param name="initMehtodName" value="excelUploadGridInit" />
		<jsp:param name="scrollY" value="true" />
		<jsp:param name="usePageOptions" value="false" />
		<jsp:param name="useClient" value="false" />
		<jsp:param name="bodyHeight" value="500" />	
		<jsp:param name="dataSourceName" value="${dataSourceName}" />	
		<jsp:param name="useCheckbox" value="true" />
		<jsp:param name="excelUploadMode" value="true" />
	</jsp:include>
	
	<%-- 토스트 그리드 컬럼 설정 --%>
	<jsp:include page="../grid/toast/inc.grid.multigrid.columns.jsp">
		<jsp:param name="columnsVarName" value="${columnsVarName}" />
	</jsp:include>
	
	<jsp:include page="../grid/toast/inc.grid.upload.refresh.jsp">
		<jsp:param name="gridInstanceName" value="excelUploadGrid"/>	
		<jsp:param name="uploadFormName" value="${excelUploadMasterInfoLst.upload_form_name}"/>	
	</jsp:include>
	
</c:forEach>


<script type="text/javascript">
function ${excelUploadRefesh}(data)
{
	<c:forEach items="${excelUploadMasterInfoLst}" var="excelUploadMasterInfoLst">
		excelUploadGridUploadRefresh(data);
	</c:forEach>
}
</script>
