<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<%--excelUpdloadFrmLst --%>

<c:forEach items="${excelUpdloadFrmLst }" var="excelUpdloadFrmInfo" varStatus="status">
	<div class="div_excel_upload">	
		<form id="${excelUpdloadFrmInfo.uploadFrmName}" enctype="multipart/form-data" method="post" action="#;">
							
			<input type="file" name="fileObject" value="첨부파일" placeholder="첨부파일" accept=".xlsx,.xls" />	
			<button class="btn file-name-txt" type="button"></button>				
			<button class="btn find-file-btn" type="button">파일찾기</button>
			<button class="btn" type="submit">업로드</button>			
		</form>
	</div>
	
	<script type="text/javascript">

	$("document").ready(function(){
		
		${excelUpdloadFrmInfo.interfacingObj}.updateExcelUploadResultKey("${excelUpdloadFrmInfo.uploadFrmName}");
		
		$("#${excelUpdloadFrmInfo.uploadFrmName}").excelUploadFormEvent({
			uploadUrl : "${excelUpdloadFrmInfo.url}"
			, refreshFnc : ${excelUpdloadFrmInfo.successCallback}
			, interfacingObj : [${excelUpdloadFrmInfo.interfacingObj}]
			, btnDescFileNameSelector : "button.file-name-txt"
			, findFileBtnSelector : "button.find-file-btn"
		});	
	});
	
	
	</script>

</c:forEach>


