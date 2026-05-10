<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<%@ page import="org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper"%>
<%@ page import="nexchal.com.var.UrlConstant"%>

<c:set var="loginFormUrl" value="<%=UrlConstant.MEMBER_LOGIN_FORM %>" />

<script type="text/javascript">

<%
	boolean authenticated = EgovUserDetailsHelper.isAuthenticated();
	request.setAttribute("authenticated" , authenticated);
%>
/**
 * 댓글 반응(좋아여/싫어요) 버튼을 클릭 시 전송한다.
 */
function sendReaction(keyFieldName, keyValue, reactionFrmNm, voteTypeFieldName, voteType, obj, otherBtnId  , cntSpanId, otherCntSpanId)
{	
	if(!${authenticated}) {		
		if(confirm('<spring:message code="info.bbs.not.login"/>')) location.href = '${loginFormUrl}';
		return;
	}
	$("#" + reactionFrmNm + " > input[name='" + keyFieldName+ "']").val(keyValue);
	let ynVar = "Y";
	
	
	let cnt = $("#"+cntSpanId).html();	
	let otherCnt = $("#" + otherBtnId).html();
	
	let clsStr = $(obj).prop("class");
	let otherClsStr = $("#" + otherBtnId).prop("class");
	
	if(clsStr.includes("on")) // 현재 on 일 경우
	{  
		ynVar = "N";
		clsStr = clsStr.replace("on", "off");		
		cnt--;
	}
	else // off 일 경우
	{ 
		ynVar = "Y";
		clsStr = clsStr.replace("off", "on");
		if(otherClsStr) otherClsStr = otherClsStr.replace("on", "off");
		cnt++;
		otherCnt = (otherCnt > 0 ? otherCnt-- : '0');
		$("#" + otherCntSpanId).html(otherCnt);
	}
	
	$("#" + cntSpanId).html(cnt);	
	
	// 좋아요 or 싫어요 유무
	$("#" + reactionFrmNm + " > input[name='"+ voteTypeFieldName + "']").val(voteType);
	
	$(obj).prop("class", clsStr);
	$("#" + otherBtnId).prop("class", otherClsStr);
	
	
	
	$.ajax({
		url : $("#" + reactionFrmNm ).prop("action")
		, method : "post"
		, data : $("#" + reactionFrmNm ).serialize()
		, dataType : 'json'
		
		,error: function(xhr, status, error){
			alert("실패했습니다.\n관리자에게 문의 바랍니다.");
			
		}
		,success : function(data)
		{
			
			let likeCntSpan =  ( voteType == 'LIKE' ? cntSpanId : otherCntSpanId ) ;
			let dislikeCntSpan = ( voteType == 'DISLIKE' ? cntSpanId : otherCntSpanId ) ;
			
			// 성공하면 모든 데이터를 업데이트 한다.
			if(data.result == true)
			{
				$("#" + likeCntSpan).html(data.data.likeCnt);
				$("#" + dislikeCntSpan).html(data.data.dislikeCnt);				
			}
		}
		,beforeSend : function()
		{
			if(onProcessingBlockEvent) onProcessingBlockEvent();
		}
		,complete : function()
		{
			if(afterProcessing) afterProcessing();
		}
	});
}
	
</script>