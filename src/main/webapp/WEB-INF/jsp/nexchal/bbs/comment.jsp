<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

 <h1 class="al_c" style="${ ((dataLst == null or fn:length(dataLst) == 0) and paginationInfo.totalRecordCount == 0 ) ? '' : 'display:none;'}">댓글이 없습니다.&#x1F61E	</h1>


<%-- 댓글들을 순환 반복하여 갯수를 가져온다. --%>
<c:forEach items="${dataLst}" var="result" varStatus="status">
	<div class="commentListEleBx" id="commentListEleBx${result.answerNo}">
		<input type="hidden" name="answerNo" value="${result.answerNo}" />
		<%-- 댓글 등록한 ID --%>
		
		<div class="commentUsersCtrl">
<%-- 		<strong>${result.wrterId} - ${result.wrterNm}</strong> --%>
			<strong>${result.wrterNm}</strong>
			<small>${result.lastUpdtPnttm}</small>
			<c:if test="${LoginVO.id == result.wrterId }"> 
				<button onclick="deleteComment('${result.answerNo}', this)">🗑</button> <!-- 휴지통 -->
				<button onclick="replaceUpdateCommentFrm('${result.answerNo}', this)">✏️</button> <!-- 연필 -->
			</c:if>					
		</div>
		
		<div><pre class="commentContent">${result.answer}</pre></div>
		<div class="replyBtnCtrl">
			<%-- 댓글 반응 버튼 - 좋아요 --%>
			<button type="button" id="reply-like-btn-${result.answerNo}" class="br100 like-btn-${result.likeYn == 'Y' ? 'on' : 'off' }" 
			onclick="sendReaction('answerNo', '${result.answerNo}', 'sendReactionFrm', 'voteType','LIKE',this, 'reply-dislike-btn-${result.answerNo}' , 'reply-like-cnt-${result.answerNo }' , 'reply-dislike-cnt-${result.answerNo }')"></button>
			<span class="reply-reaction-cnt" id="reply-like-cnt-${result.answerNo }">${result.likeCnt }</span>
			<%-- 댓글 반응 버튼 - 싫어요 --%>
			<button type="button" id="reply-dislike-btn-${result.answerNo}" class="br100 dislike-btn-${result.dislikeYn == 'Y' ? 'on' : 'off' }" 
			onclick="sendReaction('answerNo', '${result.answerNo}','sendReactionFrm', 'voteType', 'DISLIKE',this, 'reply-like-btn-${result.answerNo}' , 'reply-dislike-cnt-${result.answerNo }' , 'reply-like-cnt-${result.answerNo }')"></button>			
			<span class="reply-reaction-cnt" id="reply-dislike-cnt-${result.answerNo }">${result.dislikeCnt }</span>
			
<!-- 			<span></span> -->
<!-- 			<span>&#x1F44E;</span>  -->
			<button type="button" class="btn go-to-reply-btn" onclick="goToCommentToCommentBx(this)"><spring:message code="cop.bbs.replytoreply" /></button>
		</div>
		<%-- 답글을 다는 영역 --%>
		<div class="commentToCommentRegistBx" style="display:none; margin-bottom:20px;">
			<form action="<c:url value="/bbs/comment/${result.bbsId}/${result.nttId}/regist"/>" method="post" onsubmit="registReply(this, 'commentToCommentRegistBx', 'commentToCommentBx${result.answerNo}');return false;">
				<input type="hidden" name="parentAnswerNo" value="${result.answerNo}" />
<%-- 				<input type="hidden" name="nttId" value="${result.nttId}" /> --%>
<%-- 				<input type="hidden" name="bbsId" value="${result.bbsId}" />		 --%>
				<textarea class="comment-textarea" name="answer" maxlength="300" placeholder="답글을 입력해주세요" required></textarea>
				<div class="comment-actions">				
					<button type="submit" class="bg-skyblue bold"><spring:message code="button.create" /></button>
					<button onclick="recoverCommentList('commentListEleBx${result.answerNo}', 'commentToCommentRegistBx' ,this)" type="button" class="bg-skyblue bold"><spring:message code="button.reset" /></button>
				</div>
			</form>			
		</div>
		
		<div class="commentListEleBx" style="border:0;${result.answerCnt > 0 ? '' : 'display:none;'}" onclick="">			
			<button type="button" class="viewCommentToComment" onclick="toggleCommentButton('commentToCommentBx${result.answerNo}', null, null, '${result.answerNo}', this);">▽ &nbsp;&nbsp;답글 ${result.answerCnt}개</button>			
		</div>
		
		<div id="commentToCommentBx${result.answerNo}" style="border:0;display:none;"></div>
	</div>
	<%-- 댓글을 수정하는 form 영역 --%>
	<div id="updateCommentFrmDiv${result.answerNo}" class="updateCommentFrmDiv" style="display:none; margin-bottom:20px;">
		<form action="<c:url value='/bbs/comment/${result.bbsId}/${result.nttId}/modify/${result.answerNo}'/>" method="post" onsubmit="updateReplyContent(this);return false;">
			<input type="hidden" name="answerNo" value="${result.answerNo}" />
			<textarea class="comment-textarea" maxlength="300" name="answer" placeholder="댓글을 입력해주세요" required>${result.answer}</textarea>
			<div class="comment-actions">				
				<button type="submit" class="bg-skyblue"><spring:message code="button.update" /></button>
				<button onclick="recoverCommentList('commentListEleBx${result.answerNo}' , 'updateCommentFrmDiv' ,this)" type="button" class="bg-skyblue bold"><spring:message code="button.reset" /></button>
			</div>
		</form>
	</div>
	<%-- 마지막 행에 올 경우 더보기 버튼을 표출한다. --%>
	<c:if test="${status.last and (param.topAnswerNo == null or param.topAnswerNo == '')}">
		<%-- 마지막 페이지일 경우 더보기 버튼을 표출하지 않는다.--%>
		<c:if test="${fn:length(dataLst) < paginationInfo.totalRecordCount}">
			<div class="moreBtnDiv" onclick="loadBbsComment('${param.commentListBxId}' ,'${result.answerNo}', null, '${result.parentAnswerNo}',  this)">
				<p>더보기</p>
			</div>
		</c:if>
	</c:if>
</c:forEach>
