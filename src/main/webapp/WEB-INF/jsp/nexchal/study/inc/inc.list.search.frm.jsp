<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<form action="" method="get" class="condition" onsubmit="formDataSaver.saveForm(this);">		
	<div>
		<div class="item f_text">
			<input type="text" name=subjectNm id="subjectNm" value="${param.subjectNm}" placeholder="주제 입력" />
		</div>
	</div>
	
	<div>		 
		<div class="item f_checkbox"> 
			<input type="checkbox" name="day1StudyYn" id="day1StudyYn" value="Y" /> <label for="day1StudyYn">1일</label>
			<input type="checkbox" name="day2StudyYn" id="day2StudyYn" value="Y" /> <label for="day2StudyYn">2일</label>
			<input type="checkbox" name="day3StudyYn" id="day3StudyYn" value="Y" /> <label for="day3StudyYn">3일</label>
			<input type="checkbox" name="finishYn" id="finishYn" value="Y" /> <label for="finishYn">완료</label>											
		</div>
	</div>

	
	<div>
		<div class="f_button">
		<button type="submit" class="btn w_70 bg-blue bold">검색</button>
		</div>
	</div>
</form>

