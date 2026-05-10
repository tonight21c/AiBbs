<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<c:forEach items="${dataModifyFormLst }" var="dataModifyForm" varStatus="status">
	<dialog id="${dataModifyForm.modifyFrmName}Dialog">
		<form name="${dataModifyForm.modifyFrmName}" id="${dataModifyForm.modifyFrmName}"  action="${dataModifyForm.action}" method="${dataModifyForm.method}">
			<div class="board_view">
				<table>
					<colgroup>
						<col style="width: 190px;">
						<col style="width: auto;">
					</colgroup>
					<tbody>
	
	
	
						<c:forEach items="${dataModifyForm.modifyInputLst }" var="modifyInput" varStatus="innerStatus">
							<c:if test="${modifyInput.inputType != 'hidden' }">
								<tr>
									<td class="lb">${modifyInput.title}${modifyInput.reqYn == 'Y' ? '<span class="req">필수</span>' : '' }</td>
									<td>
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
												
											</c:when>
	
											<%-- 에디터 --%>
											<c:when test="${modifyInput.inputType == 'editor' }">
												<%-- textarea 일 경우 --%>
												
											</c:when>
	
											<c:when test="${modifyInput.inputType == 'view'}">
												
											</c:when>
	
											<%-- 이외의 유형 제시 --%>
											<c:otherwise>
												<input type="${modifyInput.inputType }" name="${ctrlName}" id="${ctrlName}"
												title="${modifyInput.title}" class="${modifyInput.inputClass}" 
												placeholder="${placeholder}" required="${required}"
												upperInputName="${upperInputName}" upperInputValue="${upperInputValue}" />
											</c:otherwise>
	
										</c:choose>
									</td>
								</tr>
							</c:if>
						</c:forEach>
					</tbody>
				</table>
			</div>
	
		</form>
	</dialog>
</c:forEach>