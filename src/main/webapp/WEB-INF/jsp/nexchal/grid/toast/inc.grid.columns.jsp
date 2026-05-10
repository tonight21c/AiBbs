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
		, resizable : true
		, align : 	'${toastGridColumnInfo.align}'
		<c:if test="${toastGridColumnInfo.column_width != '' and toastGridColumnInfo.column_width != null}">
		, width : ${toastGridColumnInfo.column_width}
		</c:if>
		<c:if test="${toastGridColumnInfo.editor_type != '' and toastGridColumnInfo.editor_type != null}">
		, editor : {type : '${toastGridColumnInfo.editor_type}'}
		</c:if>		
		<c:if test="${toastGridColumnInfo.key_field_yn == 'true'}">
		, validation : {
			unique : ${toastGridColumnInfo.key_field_yn}
			, dataType : '${toastGridColumnInfo.data_type}'
			, required : ${toastGridColumnInfo.required}
				
		}
		</c:if>			
		<c:if test="${toastGridColumnInfo.formatter != null && toastGridColumnInfo.formatter != '' }">
		, formatter: function(value) {
            return ${toastGridColumnInfo.formatter}(value);
        }
		</c:if>
		<c:if test="${toastGridColumnInfo.filter_type != null && toastGridColumnInfo.filter_type != '' }">
		, filter: {
	        type: '${toastGridColumnInfo.filter_type}',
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