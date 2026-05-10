<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<c:if test="${param.useScriptTag == 'Y'}">
<script type="text/javascript">
</c:if>
	<c:if test="${param.dataManagerName != null && param.dataManagerName != ''}">
		if(${param.dataManagerName})
		{
			<c:if test="${param.showDetailFuncNm != null && param.showDetailFuncNm != ''}">			
				${param.dataManagerName}.addEventListener("click", ${param.showDetailFuncNm});			
			</c:if>
			
			<c:if test="${param.simpleClickHndlr != null && param.simpleClickHndlr != ''}">					
				${param.dataManagerName}.addEventListener("click", ${param.simpleClickHndlr});
			</c:if>
			
			<c:choose>
				<c:when test="${param.saveCallbackFunc != null && param.saveCallbackFunc != ''}">		
					${param.dataManagerName}.addSuccessResponseListener("successResponse", ${param.saveCallbackFunc});		
				</c:when>
				<c:otherwise>
					${param.dataManagerName}.addSuccessResponseListener("successResponse", null);
				</c:otherwise>
			</c:choose>
				
			<c:if test="${param.dndHandlerFunc != null && param.dndHandlerFunc != ''}">
				${param.dataManagerName}.addEventListener("drop", ${param.dndHandlerFunc});
			</c:if>
			
			<%-- --%>
			<c:if test="${param.gridDblClickHandler != '' and param.gridDblClickHandler != null}">
				${param.dataManagerName}.addEventListener("dblclick", ${param.gridDblClickHandler});
			</c:if>
			
			<c:if test="${param.afterCellChnagedFunc != '' and param.afterCellChnagedFunc != null}">
				${param.dataManagerName}.addEventListener("afterChange", ${param.afterCellChnagedFunc});			
			</c:if>
		}		
	</c:if>
<c:if test="${param.useScriptTag == 'Y'}">
</script>
</c:if>
	