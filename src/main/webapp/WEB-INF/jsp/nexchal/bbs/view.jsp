<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<c:set var="frmName" value="boardFrm" />
<c:set var="inputPasswordAndDeleteBbsDialogId" value="inputPasswordAndDeleteBbsDialogId" />
<c:set var="inputPasswordAndUpdateBbsDialogId" value="inputPasswordAndUpdateBbsDialogId" />


<div class="board_view" style="border:0">
	<div class="board_view_top">
<!-- 		<div class="tit"> -->
<%-- 			<c:out value="${result.nttSj}" escapeXml="false" /> --%>
<!-- 		</div> -->
		<div class="info">
			<dl>
				<dt>작성자</dt>
				<dd>
					<%-- 익명형 게시판일 경우 따짐. --%>
					<jsp:include page="./inc/inc.ntcr.nm.jsp">
						<jsp:param name="bbsTyCode" value="${bbsInfo.bbsMasterVO.bbsTyCode }" />
						<jsp:param name="useNameYn" value="${bbsInfo.bbsMasterOptnVO.useNameYn }" />
						<jsp:param name="ntcrId" value="${result.ntcrId }" />
						<jsp:param name="ntcrNm" value="${result.ntcrNm }" />
					</jsp:include>
				</dd>
			</dl>
			<dl>
				<dt>작성일</dt>
				<dd>
					<c:out value="${result.frstRegistPnttm}" escapeXml="false" />
				</dd>
			</dl>
			<dl>
				<dt>조회수</dt>
				<dd>
					<c:out value="${result.rdcnt}" escapeXml="false" />
				</dd>
			</dl>
			<c:if test="${bbsInfo.bbsMasterOptnVO.useLikeYn == 'Y' or bbsInfo.bbsMasterOptnVO.useDislikeYn == 'Y' }">
				<dl>			
										
					<c:if test="${bbsInfo.bbsMasterOptnVO.useLikeYn == 'Y' }">
						<dd><button type="button" id="bbs-like-btn-${result.nttId}" class="br100 like-btn-${result.likeYn == 'Y' ? 'on' : 'off' }" 
						onclick="sendReaction('nttId', '${result.nttId}', '${frmName}ReactionFrm', 'voteType', 'LIKE',this, 'bbs-dislike-btn-${result.nttId}' , 'bbs-like-cnt-${result.nttId }' , 'bbs-dislike-cnt-${result.nttId }')"></button></dd>
						<dd><span class="bbs-reaction-cnt" id="bbs-like-cnt-${result.nttId }">${result.likeCnt }</span>&nbsp;&nbsp;<dd>
					</c:if>
					<%-- 댓글 반응 버튼 - 싫어요 --%>
					<c:if test="${bbsInfo.bbsMasterOptnVO.useDislikeYn == 'Y' }">
						<dd><button type="button" id="bbs-dislike-btn-${result.nttId}" class="br100 dislike-btn-${result.dislikeYn == 'Y' ? 'on' : 'off' }" 
						onclick="sendReaction('nttId', '${result.nttId}','${frmName}ReactionFrm', 'voteType', 'DISLIKE',this, 'bbs-like-btn-${result.nttId}' , 'bbs-dislike-cnt-${result.nttId }' , 'bbs-like-cnt-${result.nttId }')"></button></dd>
						<dd><span class="bbs-reaction-cnt" id="bbs-dislike-cnt-${result.nttId }">${result.dislikeCnt }</span></dd>
					</c:if>					
					
				</dl>
			</c:if>
			<c:if test="${bbsInfo.bbsMasterOptnVO.stsfdgAt == 'Y' }">	
				<dl>						
					<dd>					
						<div class="stars" data-rating="${result.stsfdgPt}" id="stars-pic">
						  ★★★★★
						</div>			
					</dd>
				</dl>	
			</c:if>
			
			<c:if test="${bbsInfo.bbsMasterOptnVO.useIpViewYn == 'Y' }">	
				<dl>		
					<dt>IP주소</dt>				
					<dd>					
						${result.clientIp }	
					</dd>
				</dl>	
			</c:if>
			
			
		</div>
	</div>

	<div class="board_article">

		<c:out value="${result.nttCn}" escapeXml="false" />
	</div>

	<c:if test="${not empty result.atchFileId}">
		<c:choose>
<%-- 			<c:when test="${result.bbsAttrbCode == 'BBSA02'}"> --%>
			<c:when test="${bbsInfo.bbsMasterVO.tmplatId == 'TMPLAT_GALLERY_DEFAULT' }">
				<div class="gallery-slider">
					<div class="bxslider-inner">
						<c:import url="/cmm/fms/selectImageFileInfs.do" charEncoding="utf-8">
							<c:param name="atchFileId" value="${result.atchFileId}" />
							<c:param name="wraperClass" value="gs-list" />
							<c:param name="imgWrapClass" value="list" />
						</c:import>						
					</div>
				</div>
				<script type="text/javascript">
					$(".gallery-slider").imgSliderBuilder({
						innerBxSlider : '.bxslider-inner'
						, bxPagerId : 'bx-pager'
						, curSlideIdxId : 'curSlideIdx'
						, wrapClsForZoom : '.gs-list .list div'
					});
				</script>
			</c:when>
			<c:otherwise>
				<div class="board_attach">
					<dl>
						<dt>첨부파일</dt>
						<dd>
							<c:import url="/cmm/fms/selectFileInfs.do" charEncoding="utf-8">
								<c:param name="param_atchFileId" value="${result.atchFileId}" />
							</c:import>
						</dd>
					</dl>
				</div>	
			</c:otherwise>
		</c:choose>		
	</c:if>
	
	<c:if test="${anonymous == 'true'}">
		<div class="board_attach">
			<dl>
				<dt>
					<label for="password"><spring:message code="cop.password" /></label>
				</dt>
				<dd>
					<input name="password" title="암호" type="password" size="20" value="" maxlength="20" required />
				</dd>
			</dl>
		</div>
	</c:if>

	<%--만족도 조사--%>
	<c:if test="${bbsInfo.bbsMasterOptnVO.stsfdgAt == 'Y' }">	
		<jsp:include page="./inc/inc.stsfdg.jsp">
			<jsp:param name="userStsfdgPt" value="${result.userStsfdgPt }" /> 
			<jsp:param name="bbsId" value="${bbsInfo.bbsMasterVO.bbsId }"/>
			<jsp:param name="nttId" value="${result.nttId}"/>
		</jsp:include>
		<jsp:include page="../inc/inc.js.func.sendStsfdgPt.jsp" />		
	</c:if>
			
	<!-- 목록/저장버튼  -->
	<div class="board_view_bot">
		<div class="left_col btn3">
			<%-- 세션에 저장되어 있는 아이디와 등록자 정보를 비교 한다.
			다만 비밀번호를 입력하면 무조건 수정 삭제 버튼이 표시된다. --%>
			<c:if test="${result.frstRegisterId == sessionScope.LoginVO.uniqId or (result.password != null and result.password != '')}">				
				<button type="button" class="btn bg-blue bold w_100" onclick="submitBoardFrm('/bbs/${bbsInfo.bbsMasterVO.bbsId}/modify/form/${result.nttId}', null, '${result.password != null and result.password != '' ? 'Y' : '' }', '${inputPasswordAndUpdateBbsDialogId}'); return false;">수정</button>
				<!-- 수정 -->				
				<button type="button" class="btn bg-blue bold w_100" onclick="submitBoardFrm('/bbs/${bbsInfo.bbsMasterVO.bbsId}/delete/${result.nttId}', '<spring:message code="common.delete.msg"/>', '${result.password != null and result.password != '' ? 'Y' : ''}', '${inputPasswordAndDeleteBbsDialogId}'); return false;">삭제</button>
				<!-- 삭제 -->
			</c:if>
			<c:if test="${result.replyPosblAt == 'Y'}">
				<a href="#LINK" class="btn bg-blue bold w_100" onclick="javascript:fn_egov_addReply(); return false;">답글작성</a>				
			</c:if>
		</div>

		<div class="right_col btn1">			
			<button onclick="location.href='<c:url value="/bbs/${bbsInfo.bbsMasterVO.bbsId }" />';" type="button" class="btn bg-blue bold w_100"><spring:message code="button.list" /></button>			
			<!-- 목록 -->
		</div>
		<div class="clearboth"></div>
	</div>
	<!-- // 목록/저장버튼 끝  -->
	
	<%--댓글 --%>
	<c:if test="${bbsInfo.bbsMasterOptnVO.answerAt == 'Y' }">
		<c:set var="replyTextLength" value="300" scope="request" />
	
		<jsp:include page="./inc/inc.board.reply.jsp">
			<jsp:param name="bbsId" value="${bbsInfo.bbsMasterVO.bbsId }"/>
			<jsp:param name="nttId" value="${result.nttId}"/>
		</jsp:include>
		
		<jsp:include page="./inc/inc.comment.jsp">
			<jsp:param name="bbsId" value="${bbsInfo.bbsMasterVO.bbsId }"/>
			<jsp:param name="nttId" value="${result.nttId}"/>
		</jsp:include>
	</c:if>	
</div>




<jsp:include page="./inc/inc.board.search.frm.jsp">
	<jsp:param name="frmName" value="${frmName}"/>
	<jsp:param name="bbsId" value="${bbsInfo.bbsMasterVO.bbsId }" />
	<jsp:param name="nttId" value="${result.nttId}" /> 
</jsp:include>

<jsp:include page="./inc/inc.js.boaard.jsp">
	<jsp:param name="frmName" value="${frmName}"/>
</jsp:include>

<%-- 파일 업로드 기능을 담는 함수 --%>
<jsp:include page="../inc/inc.js.file.jsp" />
<%-- 글 반응 보내는 자바스크립트 함수 --%>
<jsp:include page="../inc/inc.js.func.sendReaction.jsp" />
<%-- 비밀번호 입력 대화상자 --%>
<jsp:include page="./inc/inc.input.password.jsp">
	<jsp:param value="${result.bbsId}" name="bbsId"/>
	<jsp:param value="${result.nttId}" name="nttId"/>
	<jsp:param value="${inputPasswordAndDeleteBbsDialogId}" name="dialogId"/>
	<jsp:param value="/bbs/delete.do" name="action"/>	
</jsp:include>

<jsp:include page="./inc/inc.input.password.jsp">
	<jsp:param value="${result.bbsId}" name="bbsId"/>
	<jsp:param value="${result.nttId}" name="nttId"/>
	<jsp:param value="${inputPasswordAndUpdateBbsDialogId}" name="dialogId"/>
	<jsp:param value="/bbs/updateFrm.do" name="action"/>
</jsp:include>

<%-- 대화상자 열기/닫기 js 모듈 --%>




