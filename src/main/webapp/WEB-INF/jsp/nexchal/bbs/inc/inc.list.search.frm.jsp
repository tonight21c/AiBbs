<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<form action="" method="get" class="condition" onsubmit="formDataSaver.saveForm(this);">		
	<div>
		<div class="item f_text">
			<input type="text" name="searchKeyword" id="searchKeyword" value="${param.searchKeyword}" placeholder="검색어 입력" />
		</div>
	</div>

	<div>
		<div class="item f_select">
			<select name="searchTarget">
				<option value="sj_cn" ${param.searchTarget == 'sj_cn' ? 'selected' : ''}>제목+내용</option>				
				<option value="nttSj" ${param.searchTarget == 'nttSj' ? 'selected' : ''}>제목</option>
				<option value="nttCn" ${param.searchTarget == 'nttCn' ? 'selected' : ''}>내용</option>
				<option value="ntcrNm" ${param.searchTarget == 'ntcrNm' ? 'selected' : ''}>작성자</option>
			</select>

		</div>
	</div>
	
	<c:if test="${bbsInfo.bbsMasterOptnVO.categoryCodeId != null and bbsInfo.bbsMasterOptnVO.categoryCodeId != '' }">
		<div>			
			<div class="item f_select">
				<!-- 분류 정보 넣을 것 -->
				<jsp:include page="../../form/form.ctrl.jsp" flush="true">
					<jsp:param name="name" value="category"></jsp:param>
					<jsp:param name="title" value="분류"></jsp:param>
					<jsp:param name="field_typ" value="select"></jsp:param>
					<jsp:param name="req_yn" value="N"></jsp:param>
					<jsp:param name="code_id" value="${bbsInfo.bbsMasterOptnVO.categoryCodeId }"></jsp:param>
					<jsp:param name="value" value="${param.category}"></jsp:param>
				</jsp:include>
			</div>
		</div>

	</c:if>
	<div>
		<div class="f_button">
		<button type="submit" class="btn w_70 bg-blue bold">검색</button>
		</div>
	</div>
	
<%-- 	<input type="hidden" name="bbsId" value="${bbsInfo.bbsMasterVO.bbsId}" /> --%>
</form>
<%--	<div>
		<label class="item lb" for="nttSj">작성자</label>
		<div class="item f_text">
			<input class="w_100" type="text" name="nttSj" id="nttSj" value="" />
		</div>										
	</div>
	<div>
		<label for="usernm" class="item lb">부서코드</label> 
		<div class="item f_search"> 
			<input class="w_130" type="text" name="" id="usernm" title="검색어" />
			<button class="btn br100" type="button"></button>										
		</div>
	</div>
	<div>
		<label class="item lb" for="registDttm">작성일자</label>
		<div class="item f_date">											
			<input type="text" class="w_130" id="registDttm" value="2021-07-11" />
			<button type="button" class="btn btn_calendar br100"></button>  ~&nbsp;&nbsp;&nbsp;							
			<input type="text" class="w_130" value="2021-07-11" /> 
			<button type="button" class="btn btn_calendar br100"></button>
		</div>
		
	</div>
										
	<div>
		<label for="gender" class="item lb">성별</label> 
		<div class="item f_radio"> 
			<input type="radio" name="gender" id="genderM" value="M" /> <label for="genderM">남성</label>
			<input type="radio" name="gender" id="genderF" value="F" /> <label for="genderF">여성</label>											
		</div>
	</div>
	
	<div>
		<label for="nation" class="item lb">국가</label> 
		<div class="item f_checkbox"> 
			<input type="checkbox" name="nation" id="nationUS" value="US" /> <label for="nationUS">미국</label>
			<input type="checkbox" name="nation" id="nationKR" value="KR" /> <label for="nationKR">대한민국</label>											
		</div>
	</div>
	 --%>
