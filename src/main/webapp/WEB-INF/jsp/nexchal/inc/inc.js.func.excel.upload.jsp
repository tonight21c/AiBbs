<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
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
					<%--${excelUploadRefesh}(rtn); --%>
					console.log(rtn);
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