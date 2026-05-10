<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<script type="text/javascript">
function objectFrmDataUpdate(event, sendDataTo)
{
// 	console.log(sendDataTo);
	let rowObj = event.instance.getRow(event.rowKey);
// 	console.log(rowObj);
	
	Object.keys(rowObj).forEach(function(key){
		
		// 속성명을 활용하여 값 가져오기		
		let rowProp = eval("rowObj." + key);		
		
// 		console.log("rowObj." + (typeof rowProp === "string" || typeof rowProp === "number"));		
		if( typeof rowProp === "string" || typeof rowProp === "number" ) // 타입이 string 일 경우 
		{
			//console.log("form#" + sendDataTo+ " #" + key);
// 			console.log(rowProp);
			
			$("form#" + sendDataTo+ " #" + key).val(rowProp);
		}
	});
	
	<%-- 행에 포커스 처리 --%>
	try
	{
		var record = {
			start: [event.rowKey, 0]
			, end: [event.rowKey, event.instance.getColumns().length]
		 };
		
		event.instance.setSelectionRange(record);
	}
	catch(selectionException){}
	
	 $("form#" + sendDataTo).submit();
}
</script>