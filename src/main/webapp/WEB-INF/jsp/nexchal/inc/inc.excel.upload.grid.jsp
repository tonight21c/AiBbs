<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:set var="dataSourceName" value="${param.upload_form_name}_dataSource" scope="page" />
<c:set var="gridInstanceName" value="${param.upload_form_name}_gridInstance" scope="page" />
<c:set var="columnsVarName" value="${param.upload_form_name}_columnsInfo" scope="page" />
<c:set var="searchFrmName" value="${param.upload_form_name}" scope="page" />
<c:set var="gridDivId" value="${param.upload_form_name}_grid" scope="page" />

<%-- 토스트 그리드 datasource 세팅 jsp --%>
<jsp:include page="../grid/toast/inc.grid.datasource.ins.jsp">
	<jsp:param name="dataSourceName" value="${dataSourceName}" />
	<jsp:param name="getDataUrl" value="${param.getDataUrl}" />	
	<jsp:param name="createDataUrl" value="${param.createDataUrl}" />
</jsp:include>

<jsp:include page="../grid/toast/inc.grid.call.jsp">
	<jsp:param name="gridDivId" value="${gridDivId}"/>
	<jsp:param name="dataSourceName" value="${dataSourceName}"/>
	<jsp:param name="gridInstanceName" value="${gridInstanceName}"/>	
	<jsp:param name="columnsVarName" value="${columnsVarName}"/>
	<jsp:param name="initMehtodName" value="init${param.upload_form_name}Grid"/>	
	<jsp:param name="initCallYn" value="Y"/>
	<jsp:param name="useCheckbox" value="true" />
	<jsp:param name="initPageIndex" value="false" />
	<jsp:param name="usePageOptions" value="false" />
	<jsp:param name="useClient" value="false" />
	<jsp:param name="excelUploadMode" value="true" />
</jsp:include>

<%-- 토스트 그리드 컬럼 설정 --%>
<jsp:include page="../grid/toast/inc.grid.upload.refresh.jsp">
	<jsp:param name="gridInstanceName" value="${gridInstanceName}"/>	
	<jsp:param name="uploadFormName" value="${param.upload_form_name}"/>	
</jsp:include>

<%--업로드 후 데이터 갱신 작업 진행 --%>
<jsp:include page="../grid/toast/inc.grid.multigrid.columns.jsp">
	<jsp:param name="columnsVarName" value="${columnsVarName}"/>	
</jsp:include>

<jsp:include page="../grid/toast/inc.grid.upload.save.jsp">
	<jsp:param name="gridInstanceName" value="${gridInstanceName}"/>	
	<jsp:param name="uploadFormName" value="${param.upload_form_name}"/>	
	<jsp:param name="createDataUrl" value="${param.createDataUrl}" />	
</jsp:include>

<h1 style="margin:1em 0;font-size:2em">${param.upload_form_title}</h1>
<div id="${gridDivId}"></div>