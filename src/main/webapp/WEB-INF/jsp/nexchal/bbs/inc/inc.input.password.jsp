<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<dialog id="${param.dialogId}">
	<div class="popup POP_DUPID_CONF">
	
		<div class="pop_inner">
			<div class="pop_header">
				<div class="fLeft"><h1>비밀번호 입력</h1></div>
				<div class="fRight"><button type="button" class="close" onclick="closeDialog('${param.dialogId}'); return false;">X</button></div>
			</div>
			<form name="checkForm" id="${param.dialogId}checkForm" method="POST" action="<c:url value="${param.action }" />" onsubmit="return closeDialog('${param.dialogId}'); false;">
	
				<div class="pop_container">
					<div class="box_1">
						<label for="password">비밀번호</label> 
						<input id="${param.dialogId}password" class="f_txt2 ml15" type="password" name="password" value="" maxlength="50" required title="비밀번호를 입력하세요." /> 
						<input type="hidden" name="${param.dialogId}nttId" value="${param.nttId }" /> 
						<input type="hidden" name="${param.dialogId}bbsId" value="${param.bbsId }" />
					</div>					
	
					<div class="btn_area al_c pt20">						
						<button type="submit" class="btn bg-blue w_100">입력</button>
						<!-- 사용 -->
					</div>
				</div>
			</form>
		</div>
	</div>
</dialog>