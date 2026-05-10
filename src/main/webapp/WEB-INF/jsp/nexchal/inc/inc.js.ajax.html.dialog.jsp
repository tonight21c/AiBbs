<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<script type="text/javascript">
	/**
	* 자
	*/	
	
	var ${param.interfaceName} = null;
	
	function ${param.functionSignature}(obj)
	{
		if(!${param.interfaceName}) // null 일 경우 초기화 한다. 
			${param.interfaceName} = new DialogUpdateFrmInterface(${param.interfacingGridInstanceName}, '${param.searchFrmName}');
		
		openDialog('${param.popupDialogId}');// 대화상자 일단 오픈		
		
		console.log(obj);
		
		var keyValue = obj.instance.getValue(obj.rowKey, '${param.keyFieldName}');
		console.log(keyValue);
		
		$.ajax({
			url: "<c:url value='${param.pageUrl}'/>",
			method : "post",
			dataType : "html",
			data : "popupDialogId=${param.popupDialogId}&interfaceName=${param.interfaceName}&${param.keyFieldName}=" + keyValue ,
			error: function()
			{
				alert("실패했습니다.\n관리자에게 문의 바랍니다.");				
			},
			success : function(data)
			{								
				$("#" + "${param.popupDialogId}").html(data);
			}
		});
	}

</script>

<dialog id="${param.popupDialogId}" style="min-width:800px">
	<div style="width:400px;height:500px;" >
		<div style="margin: 200px auto;" class="tui-grid-layer-state-loading"></div>
	</div>
</dialog>