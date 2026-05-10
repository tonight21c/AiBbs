<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<script type="text/javascript">

var ${param.dataSourceName} = {
	api : {}
};

<c:set var="initialRequestYn" value="${param.initialRequestYn}"/>
<c:if test="${param.initialRequestYn == null or param.initialRequestYn == ''}">
<c:set var="initialRequestYn" value="true"/>
</c:if>

${param.dataSourceName}.initialRequest = ${initialRequestYn}; 

${param.dataSourceName}.api.readData = ${param.readDataName}.createReadDataApiObj();
<c:if test="${param.deleteDataName  != null}">
${param.dataSourceName}.api.deleteData = ${param.deleteDataName};
</c:if>
<c:if test="${param.modifyDataName  != null}">
${param.dataSourceName}.api.modifyData = ${param.modifyDataName};
</c:if>


var ${param.gridConfigName} = {};


<%-- 그리드 마운트할 div tag 객체 --%>
${param.gridConfigName}.el = document.getElementById('${param.gridDivId}');

<%-- scrollx 여부와 scrolly 여부 값 --%>
${param.gridConfigName}.scrollX = ${param.scrollX != '' && param.scrollX != null ? param.scrollX : 'false'};
${param.gridConfigName}.scrollY = ${param.scrollY != '' && param.scrollY != null ? param.scrollY : 'false'};


<c:if test="${param.minBodyHeight != null}">
${param.gridConfigName}.minBodyHeight = ${param.minBodyHeight};
</c:if>

<c:if test="${param.bodyHeight != null && param.bodyHeight != ''}">
${param.gridConfigName}.bodyHeight = ${param.bodyHeight};
</c:if>

<c:if test="${param.usePageOptions == 'true'}">
${param.gridConfigName}.pageOptions = {
	useClient : ${param.useClient != '' && param.useClient != null ? param.useClient : 'false'},
	perPage : ${param.perPage != '' && param.perPage != null ? param.perPage : 10}
};
</c:if>

<c:if test="${param.useCheckbox == 'true'}">
${param.gridConfigName}.rowHeaders = [			
	{
		type : 'checkbox'
		, header : ''
	}			
];
</c:if>

<c:if test="${param.draggable == 'true'}">
${param.gridConfigName}.draggable = true;
</c:if>		      


<c:if test="${param.treeYn == 'true'}">
${param.gridConfigName}.draggable = ${param.draggable != null ? param.draggable : false};
${param.gridConfigName}.treeColumnOptions = {
    name: '${param.treeColumnName}'
    , useCascadingCheckbox: ${param.useCascadingCheckbox != null ? param.useCascadingCheckbox : true}
};
</c:if>

<c:if test="${param.dataSourceName != null && param.dataSourceName != ''}">
${param.gridConfigName}.data = ${param.dataSourceName};
</c:if>

${param.gridConfigName}.columns = ${param.columnsVarName};

</script>
