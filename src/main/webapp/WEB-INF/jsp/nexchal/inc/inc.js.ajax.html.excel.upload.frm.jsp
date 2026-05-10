<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<script type="text/javascript">
	/**
	* 자
	*/		
	
	var ${param.functionSignature}Called = false;
	
	function ${param.functionSignature}(obj)
	{		
		openDialog('${param.popupDialogId}');// 대화상자 일단 오픈
		
		if(${param.functionSignature}Called) return;
		
		$.ajax({
			url: "<c:url value='${param.pageUrl}'/>",
			method : "post",
			dataType : "html",
			data : "popupDialogId=${param.popupDialogId}" ,
			error: function()
			{
				alert("실패했습니다.\n관리자에게 문의 바랍니다.");				
			},
			success : function(data)
			{
				${param.functionSignature}Called = true;
				$("#" + "${param.popupDialogId}").html(data);
			}
		});
	}

</script>

<dialog id="${param.popupDialogId}" style="min-width:80%">
	<div style="width:400px;height:500px;" >
		<div style="margin: 200px auto;" class="tui-grid-layer-state-loading"></div>
	</div>
</dialog>