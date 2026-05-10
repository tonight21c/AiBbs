<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<c:set var="saveFuncName" value="saveFrmData" />

<script type="text/javascript">
/**
 * 선택된 아이템으로 grid에 전달
 */ 
function ${saveFuncName}(obj, dialogId)
{	
	// 그리드 interface 이름이 넘어와야 상호 작용할 수 있음.
	if(!${param.interfaceName}) return;
	if(!${param.interfaceName}.saveAndUpdateGrid) return;
	
	// setColumnNames - controller 메소드에서 이름 지정함
	${param.interfaceName}.saveAndUpdateGrid(obj, dialogId);
}
</script>
<div>
	<h1 style="font-size: 2em; margin-bottom: 10px">수정</h1>
	<form id="${param.popupDialogId}FrmId" name="${param.popupDialogId}FrmName" action="./ajaxUpdate.do" onsubmit="${saveFuncName}(this, '${param.popupDialogId}'); return false;" method="post">
		<sec:csrfInput/>
		<div class="tbl_frm01 tbl_wrap">
			<table summary="" style="width:100%">
				<c:forEach items="${updFrmInfo}" var="frmInfo" varStatus="staus">
					<c:choose>
						<c:when test="${frmInfo.input_type != 'hidden' }"><tr>
							<th scope="row">${frmInfo.title} ${frmInfo.req_yn == 'Y' ? '<span class="exist_menu_link">*</span>' : '' }</th>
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
		</div>

		<!-- 목록/저장버튼  -->
		<div class="board_view_bot">
			<div class="left_col btn3"></div>

			<div class="right_col btn1">
				<button class="btn" type="submit">
					<spring:message code="button.save" />
				</button>
				<!-- 저장 -->
				<button class="btn" type="button" onclick="closeDialog('${param.popupDialogId}');">
					<spring:message code="button.close" />
				</button>
				<!-- 목록 -->
			</div>
		</div>
		<!-- // 목록/저장버튼 끝  -->

	</form>
</div>