<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<%@ page import="org.egovframe.rte.fdl.security.userdetails.util.EgovUserDetailsHelper"%>

<%@ page import="nexchal.com.var.UrlConstant"%>
<c:set var="loginFormUrl" value="<%=UrlConstant.MEMBER_LOGIN_FORM %>" />

<script type="text/javascript">

function stsfdgBtnOver(obj, selector, onClsStr, offClsStr)
{
	let btnIndex = $(selector).index(obj);	
	$(obj).addClass(onClsStr);
	$(obj).removeClass(offClsStr);
	
	$(selector + ":lt(" + btnIndex +")").addClass(onClsStr);
	$(selector + ":lt(" + btnIndex +")").removeClass(offClsStr);
	$(selector + ":gt(" + btnIndex +")").addClass(offClsStr);
	$(selector + ":gt(" + btnIndex +")").removeClass(onClsStr);
}

/**
 * 별점을 선택하는 란에서 떠날 시
 */
function stsfdgBtnLeave(selector, onClsStr, offClsStr)
{	
	$(selector).removeClass(onClsStr);
	$(selector).removeClass(offClsStr);
}


/**
 * 
 */ 
function stsfdgSelected(obj, selector, onClsStr, ptInputName, pt)
{
	let btnIndex = $(selector).index(obj);
	$("input[name='"+ptInputName+"']").val(pt);
	$(obj).addClass(onClsStr);
	$(selector + ":lt(" + btnIndex +")").addClass(onClsStr);
	$(selector + ":gt(" + btnIndex +")").removeClass(onClsStr);
}

<%
boolean authenticated = EgovUserDetailsHelper.isAuthenticated();
request.setAttribute("authenticated" , authenticated);
%>

/**
 * 만족도 전송
 */
function sendStsfdgPt(obj, ratingCls, ratingProp ,updateStarFunc)
{		
	if(!${authenticated}) {		
		if(confirm('<spring:message code="info.bbs.not.login"/>')) location.href = '${loginFormUrl}';
		return;
	}
	$.ajax({
		url : $(obj).prop("action")
		, method : "post"
		, data : $(obj).serialize()
		, dataType : 'json'
		,error: function(){
			alert("실패했습니다.\n관리자에게 문의 바랍니다.");
		}
		,success : function(data)
		{
			
			// 성공하면 모든 데이터를 업데이트 한다.
			if(data.result == true)
			{
				console.log(data.data.stsfdgPt);
// 				$("." + ratingCls).prop(ratingProp, ""+);
				if(updateStarFunc) updateStarFunc(ratingCls, data.data.stsfdgPt);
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


<script type="text/javascript">
function updateRating(clsStr, starValue)
{
	document.querySelectorAll('.' + clsStr).forEach(star => {
	  let rating = parseFloat(star.dataset.rating) || 0;
	  
	  if(starValue) rating = starValue;
	  
	  const percent = (rating / 5) * 100;
	  star.style.setProperty('--percent', percent + '%');
	});
}

updateRating('stars', null);
</script>