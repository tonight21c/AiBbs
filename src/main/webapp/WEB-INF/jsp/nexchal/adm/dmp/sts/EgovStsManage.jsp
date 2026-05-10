<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<c:set var="excelUploadRefesh" value="excelUploadRefesh"></c:set>
<c:set var="saveExcelUploadData" value="saveExcelUploadData"></c:set>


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
					${excelUploadRefesh}(rtn);
				},
				error : function(err) {
					alert("파일형식(확장자 포함) 및 열의 개수가 맞지 않습니다.\n관리자에게 문의하시기 바랍니다.");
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
	
	function updateUploadFileName(obj, dst)
	{
		var fileName = '';
		if(obj) fileName = obj.value.split(/(\\|\/)/g).pop();
		$('#' + dst).html(fileName);
	}
</script>

<section>
	<div id="contents" class="content">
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
					<button class="btn" type="button" onclick="${saveExcelUploadData}();">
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
		
		<%--토스트 그리드 불러오기 jsp --%>
		<jsp:include page="../../../grid/toast/inc.grid.load.jsp" />		
		
		<%--그리드 업로드 마스터 개수 만큼 순환 반복한다. --%>
		<c:forEach items="${excelUploadMasterInfoLst}" var="excelUploadMasterInfoLst">		
			<jsp:include page="../../../inc/inc.excel.upload.grid.jsp">
				<jsp:param name="upload_form_title" value="${excelUploadMasterInfoLst.upload_form_title}" />
				<jsp:param name="upload_form_name" value="${excelUploadMasterInfoLst.upload_form_name}" />
				<jsp:param name="createDataUrl" value="${excelUploadMasterInfoLst.create_data_url}" />
			</jsp:include>		
		</c:forEach>	
	</div>
</section>

<script type="text/javascript">
function ${excelUploadRefesh}(data)
{
	<c:forEach items="${excelUploadMasterInfoLst}" var="excelUploadMasterInfoLst">
		${excelUploadMasterInfoLst.upload_form_name}_gridInstanceUploadRefresh(data);
	</c:forEach>
}

function ${saveExcelUploadData}()
{		
	if(confirm("저장하시겠습니까?"))
	{
		<c:forEach items="${excelUploadMasterInfoLst}" var="excelUploadMasterInfoLst">
		${excelUploadMasterInfoLst.upload_form_name}_gridInstancesaveExcelUploadData();
		</c:forEach>
	}			
}
</script>
