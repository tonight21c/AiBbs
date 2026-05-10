<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<script type="text/javascript">

function ${param.afterCellChnagedFunc}(event)
{
	var changes = event.changes;
	var gridInstance = event.instance;
// 	console.log("changes.length  :" + changes.length);
	for(var i = 0 ; i < changes.length; i++)
	{		
		var rowObj = changes[i];
		var rowKey = rowObj.rowKey;
// 		console.log("rowKey : " + rowKey);
		gridInstance.check(rowKey);
	}

}
</script>
