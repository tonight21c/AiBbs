<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<script type="text/javascript">
var ${param.columnsVarName} = 
[
	<c:forEach items="${toastGridColumnInfo}" var="toastGridColumnInfo" varStatus="status"> 
	{
		header : '${toastGridColumnInfo.header}'
		, name : '${toastGridColumnInfo.name}'
		, ellipse : ${toastGridColumnInfo.ellipse ? true : false}
		, className : '${toastGridColumnInfo.classname}'
		, hidden : ${toastGridColumnInfo.hidden}
		, resizable : ${toastGridColumnInfo.resizable}
		, align : 	'${toastGridColumnInfo.align}'
		<c:if test="${toastGridColumnInfo.columnWidth != '' and toastGridColumnInfo.columnWidth != null}">
		, width : ${toastGridColumnInfo.columnWidth}
		</c:if>
		<c:if test="${toastGridColumnInfo.editorType != '' and toastGridColumnInfo.editorType != null}">
		, editor : {type : '${toastGridColumnInfo.editorType}'}
		</c:if>		
		<c:if test="${toastGridColumnInfo.keyFieldYn == 'true'}">
		, validation : {
			unique : ${toastGridColumnInfo.keyFieldYn}
			, dataType : '${toastGridColumnInfo.dataType}'
			, required : ${toastGridColumnInfo.required}
				
		}
		</c:if>			
		<c:if test="${toastGridColumnInfo.formatter != null && toastGridColumnInfo.formatter != '' }">
		, formatter: function(value) {
            return ${toastGridColumnInfo.formatter}(value);
        }
		</c:if>
		<c:if test="${toastGridColumnInfo.filterType != null && toastGridColumnInfo.filterType != '' }">
		, filter: {
	        type: '${toastGridColumnInfo.filterType}',
	        showApplyBtn: true,
	        showClearBtn: true
	      }
		</c:if>
		
	}
	<c:if test="${!status.last}">
		,
	</c:if>
	</c:forEach>
];
	
	
</script>

<c:if test="${param.cellEventHandlerColumnsInfoName != null and param.cellEventHandlerColumnsInfoName != '' }">
<script type="text/javascript">
var ${param.cellEventHandlerColumnsInfoName} = 
[
	<c:forEach items="${toastGridColumnInfo}" var="toastGridColumnInfo" varStatus="status"> 
	{
		name : '${toastGridColumnInfo.name}'
		<c:if test="${toastGridColumnInfo.clickHndlrMethod != null && toastGridColumnInfo.clickHndlrMethod != '' }">
		, clickHndlrMethod:'${toastGridColumnInfo.clickHndlrMethod}'
		</c:if>
		<c:if test="${toastGridColumnInfo.sendDataTo != null && toastGridColumnInfo.sendDataTo != '' }">
		, sendDataTo:'${toastGridColumnInfo.sendDataTo}'
		</c:if>
	}
	<c:if test="${!status.last}">
		,
	</c:if>
	</c:forEach>
];
	
	
</script>
</c:if>