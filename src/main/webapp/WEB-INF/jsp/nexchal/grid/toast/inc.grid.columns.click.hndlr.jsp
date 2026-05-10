<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<script type="text/javascript">

function ${param.functionSignature}(event)
{
	console.log(event);
	
	var rowKey = event.rowKey;
	
	if(!(rowKey == 0 || rowKey)) return;
	
	var columnName = event.columnName;
	<c:forEach items="${toastGridColumnInfo}" var="toastGridColumnInfo" varStatus="status">				
		<c:if test="${toastGridColumnInfo.click_hndlr_method != null && toastGridColumnInfo.click_hndlr_method != '' }">
			//${toastGridColumnInfo.click_hndlr_method}(event);
			
			if(columnName == '${toastGridColumnInfo.name}')
			{
				${toastGridColumnInfo.click_hndlr_method}(event);
			}
			
		</c:if>		
	</c:forEach>
}
	
	
</script>