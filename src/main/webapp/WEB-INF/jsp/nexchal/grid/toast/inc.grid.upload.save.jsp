<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<script type="text/javascript">

function ${param.gridInstanceName}saveExcelUploadData()
{
	//console.log(${param.gridInstanceName}.getCheckedRows());
	console.log(${param.gridInstanceName}.getModifiedRows({checkedOnly:true}));
	
	${param.gridInstanceName}.request("modifyData", {
		method : "post"
		, showConfirm : false
	});	
}
</script>
