<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<dialog id="${param.dialogId}">
	<h1 style="font-size: 2em; margin-bottom: 10px">${param.dialogTitle}</h1>
	<div>
		<form id="${param.dialogFrmName}" name="${param.dialogFrmName}" action="${param.frmActionUrl}" onsubmit="${param.submitFunc}(this, '${param.dialogId}'); return false;" method="post">
			<sec:csrfInput/>
			<div class="tbl_frm01 tbl_wrap" ${(param.tblWrpDivName != '' ? ("id='" += param.tblWrpDivName += "'") : '' )}>
				<table summary="${param.dialogTitle}"  style="min-width:800px">				
					<c:forEach items="${insFrmInfo}" var="frmInfo" varStatus="staus">
						<tr>
							<th scope="row">${frmInfo.title}</th>
							<td>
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
									<jsp:param name="value" value="${searchVO[frmInfo.input_name]}"></jsp:param>
									<jsp:param name="ctrl_class" value="${frmInfo.input_class}"></jsp:param>
								</jsp:include>
								<c:out value="${searchVO }"/>
							</td>
						</tr>
					</c:forEach>
				</table>
			</div>
	
			<!-- 목록/저장버튼  -->
			<div class="board_view_bot">
				<div class="left_col btn3"></div>
	
				<div class="right_col btn1">
					<button class="btn" type="submit">
						<spring:message code="button.save" />
					</button>
					<!-- 저장 -->
					<button class="btn" type="button" onclick="closeDialog('${param.dialogId}');">
						<spring:message code="button.close" />
					</button>
					<!-- 목록 -->
				</div>
			</div>
			<!-- // 목록/저장버튼 끝  -->
	
		</form>
	</div>
</dialog>