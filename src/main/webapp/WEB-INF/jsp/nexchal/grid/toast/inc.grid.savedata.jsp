<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<script type="text/javascript">
function ${param.saveFuncName}(obj, dialogId)
{
	if(!obj) return;
	
	if(confirm('<spring:message code="common.regist.msg" />'))
	{
		$.ajax({
			url: $(obj).prop("action"),
			method : "post",
			dataType : "html",
			data : $(obj).serialize(),
			error: function(){
				alert("실패했습니다.\n관리자에게 문의 바랍니다.");
			},
			success : function(data)
			{
				alert('<spring:message code="success.common.insert" />');				
				${param.gridInstanceName}.reloadData();
				closeDialog(dialogId);
			}
		});
	}
}
</script>
