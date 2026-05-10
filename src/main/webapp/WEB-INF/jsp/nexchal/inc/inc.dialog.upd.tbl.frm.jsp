<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<sec:csrfInput/>

<table summary="" style="width: 600px">
	<c:forEach items="${updFrmInfo}" var="frmInfo" varStatus="staus">
		<c:choose>
			<c:when test="${frmInfo.input_type != 'hidden' }"><tr>
				<th scope="row">${frmInfo.title}</th>
				<td></c:when>
			<c:otherwise><div></c:otherwise>
		</c:choose>			
		<jsp:include page="../form/form.ctrl.jsp" flush="true">
			<jsp:param name="name" value="${frmInfo.input_name }"></jsp:param>
			<jsp:param name="title" value="${frmInfo.title }"></jsp:param>
			<jsp:param name="field_typ" value="${frmInfo.input_type }"></jsp:param>
			<jsp:param name="req_yn" value="${frmInfo.req_yn }"></jsp:param>
			<jsp:param name="code_id" value="${frmInfo.code_id }"></jsp:param>
			<jsp:param name="data_type" value="${frmInfo.data_type }"></jsp:param>
			<jsp:param name="pattern" value="${frmInfo.pattern }"></jsp:param>
			<jsp:param name="upper_column_name" value="${frmInfo.upper_column_name }"></jsp:param>
			<jsp:param name="default_value" value="${frmInfo.default_value }"></jsp:param>
			<jsp:param name="upper_column_value" value="${frmInfo.upper_column_value }"></jsp:param>
			<jsp:param name="value" value="${dtlData[frmInfo.input_name]}"></jsp:param>
			<jsp:param name="ctrl_class" value="${frmInfo.input_class}"></jsp:param>
			<jsp:param name="key_field_yn" value="${frmInfo.key_field_yn}"></jsp:param>
		</jsp:include>
		<c:choose>
			<c:when test="${frmInfo.field_typ != 'hidden' }"></td>
			</tr></c:when>
			<c:otherwise></div></c:otherwise>
		</c:choose>	
	</c:forEach>
</table>
