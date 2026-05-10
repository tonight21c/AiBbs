<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<c:forEach items="${dataModifyFormLst }" var="dataModifyForm" varStatus="status">

	<form:form name="${dataModifyForm.modifyFrmName}" id="${dataModifyForm.modifyFrmName}" modelAttribute="${dataModifyForm.modelAttribute}" action="${dataModifyForm.action}"
		method="${dataModifyForm.method}">
		<div class="board_view">
			<table>
				<tbody>

					<c:forEach items="${dataModifyForm.modifyInputLst }" var="modifyInput" varStatus="innerStatus">
						<c:if test="${modifyInput.inputType != 'hidden' }">
							<tr>
								<td class="lb">${modifyInput.title}${modifyInput.reqYn == 'Y' ? '<span class="req">필수</span>' : '' }</td>
								<td>
									<div class="f_${modifyInput.inputType }">
										<c:set var="upperColumnNameIsNull" value="${modifyInput.upperInputName == null || modifyInput.upperInputName == '' }" /> 
										<c:set var="ctrlName" value="${modifyInput.inputName }" /> 
										<c:set var="upperInputName" value="${modifyInput.upperInputName}" /> 
										<c:set var="required" value="${modifyInput.reqYn == 'Y' ? ' required ' : '' }" />
										<c:set var="placeholder" value="${modifyInput.title} 입력" />
										<c:set var="upperInputValue" value="${modifyInput.upperInputValue} 입력" />
										
										<c:choose>
											<%-- textarea --%>
											<c:when test="${modifyInput.inputType == 'textarea' }">
												<%-- textarea 일 경우 --%>
												<form:textarea path="${ctrlName}" class="${modifyInput.inputClass}" 
												title="${modifyInput.title}" required="${required}" 
												style="height:300px;width:100%;" placeholder="${placeholder}" 
												upperInputName="${upperInputName}" upperInputValue="${upperInputValue}" />
											</c:when>
	
											<%-- 에디터 --%>
											<c:when test="${modifyInput.inputType == 'editor' }">
												<%-- textarea 일 경우 --%>
												<form:textarea path="${ctrlName}" class="${modifyInput.inputClass}" 
												title="${modifyInput.title}" style="height:300px;width:100%;" placeholder="${placeholder}" />
											</c:when>
	
											<c:when test="${modifyInput.inputType == 'view'}">
												<form:input type="text" path="${ctrlName}" disabled="true" 
												class="${modifyInput.inputClass}" placeholder="${placeholder}" />
											</c:when>
	
											<%-- 이외의 유형 제시 --%>
											<c:otherwise>
												<form:input path="${ctrlName}" type="${modifyInput.inputType }" 
												title="${modifyInput.title}" class="${modifyInput.inputClass}" 
												placeholder="${placeholder}" required="${required}"
												upperInputName="${upperInputName}" upperInputValue="${upperInputValue}" />
											</c:otherwise>
	
										</c:choose>
									</div>
								</td>
							</tr>
						</c:if>
					</c:forEach>
				</tbody>
			</table>
		</div>
		
		<div class="board_view_bot mb30 al_r">
			<button type="submit" class="btn bg-blue w_100 bold">수정</button>			
			<button type="reset" class="btn bg-blue w_100 bold">초기화</button>
		</div>
		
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

	</form:form>
</c:forEach>