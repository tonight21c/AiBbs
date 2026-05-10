<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>




<form name="${dataModifyForm.modifyFrmName}" id="${dataModifyForm.modifyFrmName}" action="${dataModifyForm.action}" method="${dataModifyForm.method}" onsubmit="${dataModifyForm.submitEventHndlr}">
	<div class="board_view">
		<table>
			<tbody>
				<c:forEach items="${dataModifyForm.modifyInputLst}" var="frmInfo" varStatus="staus">
					<c:if test="${frmInfo.inputType != 'hidden' }">
						<tr>
							<th class="lb">${frmInfo.title}${frmInfo.reqYn == 'Y' ? '<span class="req">*</span>' : '' }</th>
							<td><jsp:include page="./form.ctrl.jsp" flush="true">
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
									<jsp:param name="value" value="${dtlData[frmInfo.inputName]}"></jsp:param>
									<jsp:param name="ctrl_class" value="${frmInfo.inputClass}"></jsp:param>
									<jsp:param name="key_field_yn" value="${frmInfo.keyFieldYn}"></jsp:param>
									<jsp:param name="div_wrap_yn" value="Y"></jsp:param>
									<jsp:param name="tb_meta_url_btn_m_sq" value="${frmInfo.tbMetaUrlBtnMSq}"></jsp:param>
								</jsp:include></td>
						</tr>
					</c:if>
				</c:forEach>
			</tbody>
		</table>
	</div>

	<c:import url="/btn/place/div">
		<c:param name="tbMetaUrlBtnMSq">${dataModifyForm.tbMetaUrlBtnMSq}</c:param>
	</c:import>

	<%-- 키값용 hidden --%>
	<c:forEach items="${dataModifyForm.modifyInputLst}" var="frmInfo" varStatus="staus">
		<c:if test="${frmInfo.inputType == 'hidden' }">
			<jsp:include page="../form/form.ctrl.jsp" flush="true">
				<jsp:param name="name" value="${frmInfo.inputName }"></jsp:param>
				<jsp:param name="title" value="${frmInfo.title }"></jsp:param>
				<jsp:param name="field_typ" value="${frmInfo.inputType }"></jsp:param>
				<jsp:param name="req_yn" value="${frmInfo.reqYn }"></jsp:param>
				<jsp:param name="code_id" value="${frmInfo.codeId }"></jsp:param>
				<jsp:param name="data_type" value="${frmInfo.dataType }"></jsp:param>
				<jsp:param name="default_value" value="${frmInfo.defaultValue }"></jsp:param>
				<jsp:param name="value" value="${dtlData[frmInfo.inputName]}"></jsp:param>
				<jsp:param name="ctrl_class" value="${frmInfo.inputClass}"></jsp:param>
				<jsp:param name="key_field_yn" value="${frmInfo.keyFieldYn}"></jsp:param>
				<jsp:param name="tb_meta_url_btn_m_sq" value="${frmInfo.tbMetaUrlBtnMSq}"></jsp:param>
			</jsp:include>
		</c:if>
	</c:forEach>

</form>