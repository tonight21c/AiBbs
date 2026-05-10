<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<script type="text/javascript">
var ${param.columnsVarName} = 
[
	<c:forEach items="${excelUploadFrmInfoMap[param.columnsVarName]}" var="toastGridColumnInfo" varStatus="status"> 
	{
		header : '${toastGridColumnInfo.excel_column_header}'
		, name : '${toastGridColumnInfo.var_name}'
		, ellipse : ${toastGridColumnInfo.ellipse ? true : false}
		, className : '${toastGridColumnInfo.classname}'
	}
	<c:if test="${!status.last}">
		,
	</c:if>
	</c:forEach>
];
</script>