<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<form id="mberManageVO" name="mberManageVO" action="<c:url value='/uss/umt/cmm/regist.do' />" onsubmit="return registMember(this);" method="post">
	<div class="board_view">
		<table summary="가입정보">
			<colgroup>
				<col style="width: 190px;">
				<col style="width: auto;">
			</colgroup>
			<tbody>
				<c:forEach items="${insFrmInfo}" var="frmInfo" varStatus="staus">
					<c:if test="${frmInfo.input_type != 'hidden' }">
						<tr>
							<td class="lb">${frmInfo.title} ${frmInfo.req_yn == 'Y' ? '<span class="req">필수</span>' : '' }</td>
							<td><jsp:include page="../form.ctrl.jsp" flush="true">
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
									<jsp:param name="tb_meta_url_btn_m_sq" value="${frmInfo.tb_meta_url_btn_m_sq}"></jsp:param>
								</jsp:include></td>
						</tr>
					</c:if>
				</c:forEach>
			</tbody>
		</table>
	</div>

	<!-- 목록/저장버튼  시작-->
	<div class="board_view_bot mb30 al_r">
		<input type="submit" class="btn bg-blue_46 w_100 bold" value="회원가입" />
		<!-- 가입신청 -->
		<input type="reset" class="btn bg-blue_46 w_100 bold" value="초기화" />
	</div>
	<!-- // 목록/저장버튼  끝-->

	<!--// 게시판 -->

	<c:forEach items="${insFrmInfo}" var="frmInfo" varStatus="staus">
		<c:if test="${frmInfo.input_type == 'hidden' }">
			<input type="hidden" name="${frmInfo.input_name }" id="${frmInfo.input_name}" value="${dtlData[frmInfo.input_name]}" />			
		</c:if>
	</c:forEach>

</form>
