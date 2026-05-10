<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<c:set var="frmName" value="boardFrm" />
<c:set var="checkStudy" value="check-study" />



<script type="text/javascript">

// 모범 답안 확인  
function showCorrectAnswer(obj, txt1, txt2, correctAnswerId)
{
	let linkTxt = $(obj).text();
	ilinkTxt = ( linkTxt == txt1 ? txt2 : txt1 ) ;
	$(obj).text(ilinkTxt);
	
	$("#"+correctAnswerId).find("div").toggle();
}

function updateQuestionCheck(obj, frmId, updateHiddenInputName)
{
	let ynValue = $(obj).hasClass("<c:out value='${checkStudy}' />") ? "N" : "Y";
	console.log("ynValue: " + ynValue);
	$("#"+frmId + " input[type='hidden'][name='" + updateHiddenInputName + "']").val(ynValue);
	
	$.ajax({
		type : "POST",
		url : $("#"+frmId).prop("action"),
		data : $("#"+frmId).serialize(),		
        dataType : "html" ,
		success : function(rtn) {			
			$(obj).toggleClass("<c:out value='${checkStudy}' />");
			setTimeout(1000);
		},
		error : function(err) {
			alert(customMessages.fail_common_msg);
			console.log("err:", err);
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

function updateSubjectCheck(obj, frmId, updateHiddenInputName)
{
	let ynValue = $(obj).hasClass("<c:out value='${checkStudy}' />") ? "N" : "Y";	
	$("#"+frmId + " input[type='hidden'][name='" + updateHiddenInputName + "']").val(ynValue);
	
	$.ajax({
		type : "POST",
		url : $("#"+frmId).prop("action"),
		data : $("#"+frmId).serialize(),		
        dataType : "html" ,
		success : function(rtn) {			
			$(obj).toggleClass("<c:out value='${checkStudy}' />");
		},
		error : function(err) {
			alert(customMessages.fail_common_msg);
			console.log("err:", err);
		}
		,beforeSend : function()
		{			
			onProcessingBlockEvent();
		}
		,complete : function()
		{			
			afterProcessing();
		}
	});
}

function oneMinuteTimer(obj, txt1, txt2, hideCls, questionTxtId)
{
	let checkCls = $("#"+ questionTxtId).hasClass(hideCls);
	
	if(!checkCls) {
		$("#"+ questionTxtId).addClass(hideCls);
		//$("#"+ questionTxtId).addClass("questionTxtProgress");
		$(obj).text(txt2);
	}
	else
	{
		$("#"+ questionTxtId).removeClass(hideCls);
		//$("#"+ questionTxtId).removeClass("questionTxtProgress");
		$(obj).text(txt1);
	}
}

</script>

<form >
</form>

<div class="board_view" style="border: 0">
	<div class="board_view_top">
		<div class="info">
			<dl>
				<dt>주제</dt>
				<dd><c:out value="${result.subjectNm}" escapeXml="true" /></dd>
			</dl>
			<dl>
				<dt><a href="#;" class="${result.day1StudyYn == 'Y' ? checkStudy :''}" onclick="updateSubjectCheck(this, 'subjectUpdFrm' , 'day1StudyYn')">1일</a></dt>				
			</dl>
			<dl>
				<dt><a href="#;" class="${result.day2StudyYn == 'Y' ? checkStudy :''}" onclick="updateSubjectCheck(this, 'subjectUpdFrm' , 'day2StudyYn')">2일</a></dt>
			</dl>
			<dl>
				<dt><a href="#;" class="${result.day3StudyYn == 'Y' ? checkStudy :''}" onclick="updateSubjectCheck(this, 'subjectUpdFrm' , 'day3StudyYn')">3일</a></dt>				
			</dl>
			<dl>
				<dt><a href="#;" class="${result.finishYn == 'Y' ? checkStudy :''}" onclick="updateSubjectCheck(this, 'subjectUpdFrm' , 'finishYn')">완료</a></dt>				
			</dl>

		</div>
	</div>
	<form id="subjectUpdFrm" method="POST" action="/ajax/modify/study/subject" style="display:none;">
		<input type="hidden" name="tbStudySubjectMSq" value="<c:out value="${result.tbStudySubjectMSq}" />" />
		<input type="hidden" name="day1StudyYn" value="<c:out value="${result.day1StudyYn}" />" />
		<input type="hidden" name="day2StudyYn" value="<c:out value="${result.day2StudyYn}" />" />
		<input type="hidden" name="day3StudyYn" value="<c:out value="${result.day3StudyYn}" />" />
		<input type="hidden" name="finishYn" value="<c:out value="${result.finishYn}" />" />
	</form>
	
	<div class="board_view_bot">
		<div class="left_col btn3">
			
							
			
			<!-- 수정 -->				
			<button type="button" class="btn ${param.unknownYn == 'Y' ? 'bg-red' : 'bg-blue'} bold w_70" onclick="location.replace('?unknownYn=Y')">모름</button>
			<button type="button" class="btn ${param.day1StudyYn == 'Y' ? 'bg-red' : 'bg-blue'} bold w_70" onclick="location.replace('?day1StudyYn=Y')">1일</button>
			<button type="button" class="btn ${param.day2StudyYn == 'Y' ? 'bg-red' : 'bg-blue'} bold w_70" onclick="location.replace('?day2StudyYn=Y')">2일</button>
			<button type="button" class="btn ${param.day3StudyYn == 'Y' ? 'bg-red' : 'bg-blue'} bold w_70" onclick="location.replace('?day3StudyYn=Y')">3일</button>
			<button type="button" class="btn ${param.finishYn == 'Y' ? 'bg-red' : 'bg-blue'} bold w_70" onclick="location.replace('?finishYn=Y')">완료</button>
			<button type="button" class="btn bg-blue bold w_70" onclick="location.replace('/study/${result.categoryId}/${result.tbStudySubjectMSq}')">초기화</button>
				
			
		</div>

		<div class="right_col btn1">			
			<button onclick="location.href='/study/<c:out value="${result.categoryId}"/>';" type="button" class="btn bg-blue bold w_100"><spring:message code="button.list" /></button>			
			<!-- 목록 -->
		</div>
		<div class="clearboth"></div>
	</div>

	
	<div class="question-wrap">
		<c:forEach items="${questionLst}" var="question" varStatus="staus">
			<form name="question<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />Frm" 
			id="question<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />Frm" method="POST" action="/ajax/modify/study/question">
				<input type="hidden" name="tbStudyQuestionMSq" value="<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />" />
				<input type="hidden" name="day1StudyYn" value="<c:out value="${question.day1StudyYn}" escapeXml="true" />" />
				<input type="hidden" name="day2StudyYn" value="<c:out value="${question.day2StudyYn}" escapeXml="true" />" />
				<input type="hidden" name="day3StudyYn" value="<c:out value="${question.day3StudyYn}" escapeXml="true" />" />
				<input type="hidden" name="finishYn" value="<c:out value="${question.finishYn}" escapeXml="true" />" />
				<input type="hidden" name="unknownYn" value="<c:out value="${question.unknownYn}" escapeXml="true" />" />
				<div>
					<div class="question-txt-div" id='questionTxt<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />'><c:out value="${question.questionTxt}" escapeXml="false" /></div>
					<div><p class="al_r" style="padding:10px 0px;">
					<a onclick="oneMinuteTimer(this, '문제1분안에사라지기', '다시표시하기' ,'hide-after-1min', 'questionTxt<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />')">문제1분안에사라지기</a>
					<a onclick="showCorrectAnswer(this, '모범답안확인', '숨기기', 'correctAnswer<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />')">모범답안확인</a>
					<a class="${question.unknownYn == 'Y' ? checkStudy : '' }" onclick="updateQuestionCheck(this, 'question<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />Frm', 'unknownYn')">모름</a>
					<a class="${question.day1StudyYn == 'Y' ? checkStudy :''}" onclick="updateQuestionCheck(this, 'question<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />Frm', 'day1StudyYn')">1일</a>
					<a class="${question.day2StudyYn == 'Y' ? checkStudy :''}" onclick="updateQuestionCheck(this, 'question<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />Frm', 'day2StudyYn')">2일</a>
					<a class="${question.day3StudyYn == 'Y' ? checkStudy :''}" onclick="updateQuestionCheck(this, 'question<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />Frm', 'day3StudyYn')">3일</a>
					<a class="${question.finishYn == 'Y' ? checkStudy :''}" onclick="updateQuestionCheck(this, 'question<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />Frm', 'finishYn')">완료</a></p></div>
					<div><textarea name="userAnswer" id="userAnswer<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />"><c:out value="${question.userAnswer}" escapeXml="false" /></textarea></div>
					<div class="correct-answer" id="correctAnswer<c:out value="${question.tbStudyQuestionMSq}" escapeXml="true" />">
						<div class="correct-answer-wrap" >
							<h3>모범답안 : </h3><c:out value="${question.correctAnswer}" escapeXml="false" />
						</div>
					</div>
				</div>
			</form>		
		</c:forEach>
	</div>
		
	
</div>
