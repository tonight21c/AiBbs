<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<c:set var="onSubmitHndlr"  />
<c:choose>
	<c:when test="${searchFrm.onSubmitExeType == 'toastGridReadData'}">
		<c:set var="onSubmitHndlr" value="${param.dataManagerName}.readData();" />
	</c:when>
	<c:when test="${searchFrm.onSubmitExeType == 'filterContains'}">
		<c:set var="onSubmitHndlr" value="${param.dataManagerName}.filter('contain', this);" />
	</c:when>
</c:choose>

<form name="${searchFrm.searchFrmName}" id="${searchFrm.searchFrmName}" class="${searchFrm.cssClass}" 
action="${searchFrm.action}" method="${searchFrm.method}" onsubmit="${onSubmitHndlr} return false;">
	<div class="sch_last">
		<c:forEach items="${searchFrmInput}" var="frmInfo" varStatus="staus">
			<c:choose>
				<c:when test="${frmInfo.inputType != 'hidden' }">
					<div style="float: left; margin-right: 20px;">
					<span style="font-weight: bold;">${frmInfo.title }</span>
				</c:when>
			</c:choose>
				<jsp:include page="../form.ctrl.jsp" flush="true">
					<jsp:param name="name" value="${frmInfo.inputName }"></jsp:param>
					<jsp:param name="title" value="${frmInfo.title }"></jsp:param>
					<jsp:param name="field_typ" value="${frmInfo.inputType }"></jsp:param>
					<jsp:param name="req_yn" value="${frmInfo.reqYn }"></jsp:param>
					<jsp:param name="code_id" value="${frmInfo.codeId }"></jsp:param>
					<jsp:param name="data_type" value="${frmInfo.dataType }"></jsp:param>
					<jsp:param name="pattern" value="${frmInfo.pattern }"></jsp:param>
					<jsp:param name="upper_column_name" value="${frmInfo.upperColumnName }"></jsp:param>
					<jsp:param name="default_value" value="${frmInfo.defaultValue }"></jsp:param>
					<jsp:param name="upper_column_value" value="${frmInfo.upperColumnValue }"></jsp:param>
					<jsp:param name="ctrl_class" value="${frmInfo.inputClass}"></jsp:param>
				</jsp:include>
			<c:choose>
				<c:when test="${frmInfo.inputType != 'hidden' }">
					</div>
				</c:when>
			</c:choose>
		</c:forEach>
		<div style="float: left">
			<button class="btn" type="submit">
				<spring:message code="button.inquire" />
			</button>
		</div>
	</div>
</form>