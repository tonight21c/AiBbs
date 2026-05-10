<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
 
<form name="${dataModifyForm.modifyFrmName}" id="${dataModifyForm.modifyFrmName}" 
onsubmit="${dataModifyForm.submitEventHndlr}(this,null); return false"
action="${dataModifyForm.action}" method="${dataModifyForm.method}">
	<c:set var="formDetailData" value="${requestScope[dataModifyForm.modelAttribute] }" />
	<div class="tbl_head01 tbl_wrap">
		<table>		
			<thead>
				<tr>
					<c:forEach items="${dataModifyForm.modifyInputLst }" var="modifyInput" varStatus="innerStatus">
						<c:if test="${modifyInput.inputType != 'hidden' }">
							<th>${modifyInput.title}${modifyInput.reqYn == 'Y' ? '<span class="req">*</span>' : '' }</th>					
						</c:if>
					</c:forEach>
				</tr>
			</thead>	
			<tbody>				
				<tr>
					<c:forEach items="${dataModifyForm.modifyInputLst }" var="modifyInput" varStatus="innerStatus">
						<c:if test="${modifyInput.inputType != 'hidden' }">
							<td>								
								<jsp:include page="../form.ctrl.jsp" flush="true">
									<jsp:param name="name" value="${modifyInput.inputName }"></jsp:param>
									<jsp:param name="title" value="${modifyInput.title }"></jsp:param>
									<jsp:param name="field_typ" value="${modifyInput.inputType }"></jsp:param>
									<jsp:param name="req_yn" value="${modifyInput.reqYn }"></jsp:param>
									<jsp:param name="code_id" value="${modifyInput.codeId }"></jsp:param>									
									<jsp:param name="pattern" value="${modifyInput.pattern }"></jsp:param>
									<jsp:param name="upper_column_name" value="${modifyInput.upperInputName }"></jsp:param>
									<jsp:param name="default_value" value="${modifyInput.defaultValue }"></jsp:param>
									<jsp:param name="upper_column_value" value="${modifyInput.upperInputValue }"></jsp:param>
									<jsp:param name="value" value="${formDetailData[modifyInput.inputName]}"></jsp:param>
									<jsp:param name="ctrl_class" value="${modifyInput.inputClass}"></jsp:param>
									<jsp:param name="key_field_yn" value="${modifyInput.keyFieldYn}"></jsp:param>
								</jsp:include>					
							</td>							
						</c:if>
					</c:forEach>
				</tr>
			</tbody>
		</table>
	</div>
	<div class="mt10">
		<div class="fRight">
			<input type="submit" class="btn_03 btn" value="저장"/>
			<input type="reset" class="btn_02 btn" value="초기화"/>	
		</div>
	</div>
	<c:forEach items="${dataModifyForm.modifyInputLst }" var="modifyInput" varStatus="innerStatus">
		<c:if test="${modifyInput.inputType == 'hidden' }">
			<td>
				
				<jsp:include page="../form.ctrl.jsp" flush="true">
					<jsp:param name="name" value="${modifyInput.inputName }"></jsp:param>
					<jsp:param name="title" value="${modifyInput.title }"></jsp:param>
					<jsp:param name="field_typ" value="${modifyInput.inputType }"></jsp:param>
					<jsp:param name="req_yn" value="${modifyInput.reqYn }"></jsp:param>
					<jsp:param name="code_id" value="${modifyInput.codeId }"></jsp:param>									
					<jsp:param name="pattern" value="${modifyInput.pattern }"></jsp:param>
					<jsp:param name="upper_column_name" value="${modifyInput.upperInputName }"></jsp:param>
					<jsp:param name="default_value" value="${modifyInput.defaultValue }"></jsp:param>
					<jsp:param name="upper_column_value" value="${modifyInput.upperInputValue }"></jsp:param>
					<jsp:param name="value" value="${formDetailData[modifyInput.inputName]}"></jsp:param>
					<jsp:param name="ctrl_class" value="${modifyInput.inputClass}"></jsp:param>
					<jsp:param name="key_field_yn" value="${modifyInput.keyFieldYn}"></jsp:param>
				</jsp:include>					
			</td>							
		</c:if>
	</c:forEach>
</form>

<script type="text/javascript">
var ${dataModifyForm.modifyFrmName}DataManagerWithForm = new DataManagerWithForm('${dataModifyForm.modifyFrmName}');
${dataModifyForm.modifyFrmName}DataManagerWithForm.updateExcelUploadResultKey('${dataModifyForm.uploadFrmName}');
</script>
