<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<script type="text/javascript">

function submitBoardFrm(action, msg, password, dialogId)
{
	if(password && dialogId){
		openDialog(dialogId);
		return;
	}
	if(msg && !confirm(msg)) return;
	
	$("#${param.frmName}").prop("action", action);
	$("#${param.frmName}").submit();	
}

</script>