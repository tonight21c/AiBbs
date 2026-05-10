<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<script type="text/javascript">
var ${param.columnsVarName} = 
[
	<c:forEach items="${excelUpdloadFrmInfo}" var="excelUpdloadFrmInfo" varStatus="status"> 
	{
		header : '${excelUpdloadFrmInfo.excel_column_name}',
		name : '${excelUpdloadFrmInfo.tbl_column_name}',
		ellipse : ${excelUpdloadFrmInfo.ellipse ? true : false},
		className : '${excelUpdloadFrmInfo.classname}',
		editor : {type : 'text'} 
	}
	<c:if test="${!status.last}">
		,
	</c:if>
	</c:forEach>
];
	
	
</script>