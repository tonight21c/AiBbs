<%@ page contentType="text/html; charset=utf-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ page import="nexchal.com.var.UrlConstant" %>


<c:set var="idDplctCnfirmUrl" value="<%=UrlConstant.ID_DPLCT_CNFIRM %>" />

<%-- 한번 열었으면 다시 열 필요는 없다.  --%>
<c:if test="${hasOpened != 'Y' }">

	<c:set var="hasOpened" value="Y" />
	
	<dialog id="idCheckDialog">
		<div class="popup POP_DUPID_CONF">
		
			<div class="pop_inner">
				<div class="pop_header">
					<div class="fLeft"><h1>아이디 확인</h1></div>
					<div class="fRight"><button type="button" class="close" onclick="closeDialog('idCheckDialog'); return false;">X</button></div>
				</div>
				<form name="checkForm" id="checkForm" method="POST" action="${idDplctCnfirmUrl}" onsubmit="return memberManager.fnCheckId(this); false;">
		
					<div class="pop_container">
						<div class="box_1">
							<label for="mid">아이디</label> 
							<input id="mid" class="f_txt2 ml15" type="text" name="checkId" value="" pattern="[A-Za-z0-9]+" maxlength="20" required title="아이디를 입력하세요." />
							<input type="hidden" name="resultId" id="resultId" value="" /> 
							<input type="hidden" name="usedCnt" id="usedCnt" value="-1" />
						</div>
		
						<div><p class="result al_c">아이디 조회를 수행해야 합니다.</p></div>
						
		
						<div class="btn_area al_c pt20">
							<button type="submit" class="btn bg-blue w_100">조회</button>
							<button type="button" class="btn bg-blue w_100" onclick="memberManager.fnReturnId('checkForm'); return false;">사용</button>						
							<!-- 사용 -->
						</div>
					</div>
				</form>
			</div>
		</div>
	</dialog>
</c:if>