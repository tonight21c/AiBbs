<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<script type="text/javascript">
function ${param.funcName}(event){
	
	if(!event.columnName
	<c:forEach var="keyField" items="${fn:split(param.keyFieldName,',')}" varStatus="idx">
	 && event.columnName != '${keyField}'
	</c:forEach>
	){
		return;
	}
	if(event.columnName == '_checked') return;
		
	if(event.instance)
	{
		var keyFieldVal = event.instance.getValue(event.rowKey, event.columnName);
		var updateProgramDialog = document.getElementById("${param.dialogName}");
		updateProgramDialog.showModal();

		var _csrf = $("input[name='_csrf']:eq(0)").val();
				
		if(keyFieldVal)
		{
			var urlParameger = "";
			<c:forEach var="keyField" items="${fn:split(param.keyFieldName,',')}" varStatus="idx">
				urlParameger += "&${keyField}=" + event.instance.getValue(event.rowKey, "${keyField}");
			</c:forEach>
			
			console.log("urlParameger :" + urlParameger );
			
			$.ajax({
				url: "${param.selectDtlUrl}",
			method : "post",
			dataType : "html",
			data : "_csrf=" + _csrf + urlParameger ,
			error: function()
			{
				alert("실패했습니다.\n관리자에게 문의 바랍니다.");
				updateProgramDialog.close();
			},
			success : function(data)
			{
				$("#" + "${param.tblWrpDivName}").html(data);
			}
			});
		}
	}			 	

}
</script>