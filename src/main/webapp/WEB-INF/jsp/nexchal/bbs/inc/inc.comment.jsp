<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<script type="text/javascript">
$(function(){
	loadBbsComment("commentList", null);
});

/**
 * 댓글 갯수에 따라, 댓글 없다는 내용을 표출하게 한다.
 */
function updateCommentAlert(commentListBxId, msgWrapper, forced)
{
	let commentListSize = $("#" + commentListBxId + " > div.commentListEleBx").size();
	console.log("commentListSize : " + commentListSize);
	if(forced || commentListSize > 0) $("#" + commentListBxId).find("h1").hide();
	else $("#" + commentListBxId).find("h1").show();
}

/**
 * 
 */
function loadBbsComment(commentListBxId, nextAnswerNo, topAnswerNo, parentAnswerNo, btnObj)
{	
	// 버튼 객체가 넘어오면 사라지게 해야 함.
	if(btnObj) $(btnObj).remove();
	let queryString = "commentListBxId=" + commentListBxId + "&bbsId=${param.bbsId}&nttId=${param.nttId}";
	
	
	
	
	console.log("At loadBBsComment topAnswerNo : " + topAnswerNo);
	
	// 상위 댓글 번호가 유입 유무를 따져야 한다.
	if(parentAnswerNo)
		queryString += "&parentAnswerNo="+parentAnswerNo;
	// 최상위 댓글 위에 끼어 넣기
	if(topAnswerNo)
		queryString += "&topAnswerNo="+topAnswerNo;
	
	// 최하단 댓글 아래에 끼어 넣기
	if(nextAnswerNo)
		queryString += "&nextAnswerNo="+nextAnswerNo;
	
	
	$.ajax({
		url: '<c:url value="/bbs/comment/${param.bbsId}/${param.nttId}"/>',
		method : "post",
		dataType : "html",
		data : queryString,
		error: function(){
			alert("<spring:message code='fail.common.ask.admin' />");
		},
		beforeSend : function(){			
			if(topAnswerNo) { // 댓글을 등록해서 위에 쌇아야 할 경우
				$("#" + commentListBxId).addClass("afterSubmit"); 
			}
			else {								
				$("#" + commentListBxId).show();								
				$("#" + commentListBxId).addClass("beforeLoading");
				updateCommentAlert(commentListBxId, "h1", true);
			}
		},
		success : function(data)
		{
			if(topAnswerNo) $("#" + commentListBxId).prepend(data);
			else $("#" + commentListBxId).append(data);			
		},
		complete : function()
		{
			$("#" + commentListBxId).removeClass("beforeLoading");
			$("#" + commentListBxId).removeClass("afterSubmit");			
			updateCommentAlert(commentListBxId, "h1");
		}
	});
}

function deleteComment(answerNo, obj)
{
	if(!confirm("<spring:message code='common.delete.msg' />")) return;
	
	
	let queryString = "answerNo="+answerNo;
	
	
	$.ajax({
		url: '<c:url value="/bbs/comment/${param.bbsId}/${param.nttId}/delete/"/>' + answerNo ,
		method : "post",
		dataType : "html",
		data : queryString,
		error: function(){			
			alert("<spring:message code='fail.common.ask.admin' />");
			
		},		
		success : function(data)
		{
			if(data == "<spring:message code='api.simple.success' />")
			{
				alert("<spring:message code='success.common.delete' />");
				$(obj).closest("div.commentListEleBx").remove();
			}
			else
			{
				alert("타 사용자의 댓글을 삭제 할 수 없습니다.");
			}
		}
		,beforeSend : function()
		{
			if(onProcessingBlockEvent) onProcessingBlockEvent();
		}
		,complete : function()
		{
			if(afterProcessing) afterProcessing();
			updateCommentAlert("commentList", "h1");
		}
	});
}

function goToCommentToCommentBx(obj)
{
	$(obj).closest("div.commentListEleBx").find("div.commentToCommentRegistBx:eq(0)").show();
	$(obj).closest("div.commentListEleBx").find("div.commentToCommentRegistBx:eq(0)").addClass("expanded");	
}

function replaceUpdateCommentFrm(answerNo, obj)
{
	console.log("replaceUpdateCommentFrm Called");
	$(obj).closest("div.commentListEleBx").hide();
	$("div#updateCommentFrmDiv"+answerNo).show();
	$("div#updateCommentFrmDiv"+answerNo).addClass("expanded");
	
}

function recoverCommentList(commentBoxId, parentCls, obj)
{
	$(obj).closest("div." + parentCls).removeClass("expanded");
	$(obj).closest("div." + parentCls).hide();
	$("div#" + commentBoxId).show();
}

function updateReplyContent(obj)
{	
	let action = $(obj).prop("action");
	let method = $(obj).prop("method");
	let textareaObjs = $(obj).find("textarea");
	let answerContent = $(obj).find("textarea:eq(0)").val();
	let answerNo = $(obj).find("input[name='answerNo']:eq(0)").val();
	textareaObjs.addClass("loading-middle");
	textareaObjs.prop("readonly", true);
	
	$.ajax({
		url : action,
		method : method,
		dataType : "html",
		data : $(obj).serialize(),
		error : function() {			
			alert("<spring:message code='fail.common.ask.admin' />");
			textareaObjs.removeClass("loading-middle");
			textareaObjs.prop("readonly", false);
		},
		success : function(data) {
			if (data == "success") {
				alert("<spring:message code='success.common.update' />");
				// 수정이 완료되는 즉시 리스트에 있는 댓글 내용 업데이트 한다.
				$("div#commentListEleBx" + answerNo).show();				
				$("#commentListEleBx" + answerNo).find("pre.commentContent:eq(0)").html(answerContent);
				$(obj).closest("div.updateCommentFrmDiv").hide();
			}
			textareaObjs.removeClass("loading-middle");
			textareaObjs.prop("readonly", false);			
		}
	});
	
	return false;	
}


function registReply(frmObj, commentRegistBxCls, commentListBxId){	
	
	let action = $(frmObj).prop("action");
	let method = $(frmObj).prop("method");
	// 상위 댓글 번호
	let parentAnswerNo = $(frmObj).find("input[name='parentAnswerNo']:eq(0)").val();
	// 댓글 내용
	let textareaObjs = $(frmObj).find("textarea");
	// 댓글 구역에서 최상단 위치 댓글 번호
	let topAnswerNo = $("div#" + commentListBxId).find("div.commentListEleBx:eq(0) > input[name='answerNo']:eq(0)").val();
	console.log("div#" + commentListBxId);
	console.log("div.commentListEleBx:eq(0) > input[name='answerNo']:eq(0)");
	console.log("topAnswerNo : " + topAnswerNo);
	textareaObjs.addClass("loading-middle");
	textareaObjs.prop("readonly", true);
	
	$.ajax({
		url : action,
		method : method,
		dataType : "html",
		data : $(frmObj).serialize(),
		error : function() {
			alert("실패했습니다.\n관리자에게 문의 바랍니다.");
			textareaObjs.removeClass("loading-middle");
			textareaObjs.prop("readonly", false);
		},
		success : function(data) {
			if (data == "success") { // 최종 등록 및 수정이 성공할 시
				// 최 상단에 있는 댓글번호를 가져온다.				
				loadBbsComment(commentListBxId, null, topAnswerNo, parentAnswerNo,  null); 
				
				$(frmObj).closest("div."+ commentRegistBxCls).removeClass("expanded");
				// 답글을 입력하면 답글을 입력 창을 사라지게 해야 한다.
				if(parentAnswerNo) $(frmObj).closest("div."+ commentRegistBxCls).hide();
			}
			textareaObjs.removeClass("loading-middle");
			textareaObjs.prop("readonly", false);
			frmObj.reset();
		}
	});
	
	return false;
}

/**
 * 답글 리스트 표시하는 버튼 클릭 관련 핸들러 처리
 */
function toggleCommentButton(commentListBxId, nextAnswerNo, topAnswerNo, parentAnswerNo, btnObj)
{
	let clickedYn = $(btnObj).prop("clickedYn");
	let printListYn = $(btnObj).prop("printListYn");
	let btnTxt = $(btnObj).html();	
	let toPrintListYn = null;
	
	
	if(clickedYn == 'Y' && printListYn == 'N') {		
		toPrintListYn = "Y";
		btnTxt = btnTxt.replace("▽", "△");
				
		
	}
	else if(clickedYn == 'Y' && printListYn == 'Y') {			
		toPrintListYn = "N";		
		btnTxt = btnTxt.replace("△" , "▽");
	}
	else // 최초로 답글을 펼칠 때
	{
		$(btnObj).prop("clickedYn", "Y");
		loadBbsComment(commentListBxId, nextAnswerNo, topAnswerNo, parentAnswerNo, null);		
		toPrintListYn = "Y";					
		btnTxt = btnTxt.replace("▽" , "△");
		
	}
	$(btnObj).html(btnTxt);	
	$(btnObj).prop("printListYn", toPrintListYn);
	if("Y" == toPrintListYn) $("#"+commentListBxId).show();
	else $("#"+commentListBxId).hide();
	
	
}

function printTextAreaLength(obj, charCountSpanId)
{
	let textLength = $(obj).val().length;
	let maxLength = $(obj).prop("maxlength")
	$("#"+charCountSpanId).html(textLength + " / " + maxLength);
}	
</script>

<h3 style="margin-top:20px;">댓글 목록</h3>
<!-- 댓글 목록 영역 -->
<div id="commentList"></div>
<%--댓글 반응을 전송하는 Form --%>
<form id="sendReactionFrm" action="<c:url value='/bbs/comment/${param.bbsId}/${param.nttId}/reaction' />">
	<input type="hidden" name="answerNo" />
	<input type="hidden" name="voteType" />	
</form>
