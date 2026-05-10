<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>


<h3 style="margin-top:40px;text-align:center;">이 글에 대해 어떻게 생각하시나요?</h3>

<div>
	<form id="sendStsfdgFrm" action="<c:url value='/bbs/${param.bbsId}/send/reaction/${param.nttId}' />" method="post" onsubmit="sendStsfdgPt(this, 'stars', 'data-rating', updateRating); return false;">
		<!-- 댓글 목록 영역 -->
		<div class="board-stsfdg">
			<div>
				<div class="starSelectCtrl" onmouseleave="stsfdgBtnLeave('div.board-stsfdg button', 'rating-mouseover', 'rating-mouseleave')" >
					<c:forEach begin="1" end="5" step="1" varStatus="varStatus">
						<button type="button" class="${varStatus.index <= param.userStsfdgPt ? 'rating-selected' : '' }" onmouseover="stsfdgBtnOver(this, 'div.board-stsfdg button', 'rating-mouseover', 'rating-mouseleave')" onclick="stsfdgSelected(this, 'div.board-stsfdg button', 'rating-selected', 'stsfdgPt', '${varStatus.index}')"></button>
					</c:forEach>
				</div>
			</div>		
		</div>
		
		<div>
			<div class="mt20 mb20 al_c"><button type="submit" class="btn bg-blue bold w_100">보내기</button>	</div>
		</div>
		
		<%--댓글 반응을 전송하는 Form --%>
	
		<c:forEach items="${param}" var="paramObj" varStatus="paramStatus">
			<input type="hidden" name="${paramObj.key}" value="${paramObj.value}"/>
		</c:forEach>	
		<input type="hidden" name="stsfdgPt"/>		
	</form>
</div>
