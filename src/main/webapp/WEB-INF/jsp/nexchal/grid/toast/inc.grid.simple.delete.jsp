<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<script type="text/javascript">
/* ********************************************************
 * 조회 처리 함수
 ******************************************************** */
function ${param.deleteDataBtnFunc}() 
{	
	if(!${param.gridInstanceName}.getCheckedRows() || ${param.gridInstanceName}.getCheckedRows().length == 0)
	{
		alert("삭제할 데이터를 체크하여 주시기 바랍니디."); 
	}
	if(${param.gridInstanceName}.removeCheckedRows(true))
	{
		try{
			${param.gridInstanceName}.request("deleteData", {method : "POST" ,checkedOnly : true, showConfirm : false});
		}
		catch(e)
		{
			console.log(e);
		}
	}
}
</script>