<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ page import="nexchal.com.context.BeanFinder"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<jsp:useBean id="strBase64Util" class="nexchal.com.security.StrBase64Util" />

<!-- 검색조건 -->
<jsp:include page="./inc/inc.list.search.frm.jsp" />
<!--// 검색조건 -->


<jsp:useBean id="nowDate" class="java.util.Date" />
<!-- 게시판 -->
<%-- 일반게시판 목록 템플릿 --%>

	<div class="board_list">
		<table summary="번호, 제목, 게시시작일, 게시종료일, 작성자, 작성일, 조회수  입니다">
			<caption>게시물 목록</caption>
			<colgroup>
				<col style="width: 80px;">
				<col style="width: auto;">
	
	
				<col style="width: 80px;">	
				<col style="width: 80px;">
				<col style="width: 80px;">
				<col style="width: 80px;">
			</colgroup>
			<thead>
				<tr>
					<th scope="col">번호</th>
					<th scope="col">주제</th>
					<th scope="col">1일차</th>
					<th scope="col">2일차</th>
					<th scope="col">3일차</th>
					<th scope="col">완료</th>
				</tr>
			</thead>
			<tbody>
				<%-- 새글 표식 용 --%>				
				<c:forEach items="${dataLst}" var="dataLst" varStatus="staus">
					<tr>
						<td>
							<c:choose>
								<c:when test="${dataLst.topYn == 'Y'}">Top</c:when>
								<c:otherwise><c:out value="${dataLst.rn}"/></c:otherwise>
							</c:choose>
						</td>
						<td><a href="<c:out value='/study/${dataLst.categoryId}/${dataLst.tbStudySubjectMSq}' />" ><c:out value="${dataLst.subjectNm}" escapeXml="true" /></a>
						(${dataLst.questionCnt })
						</td>
						<td><c:out value="${dataLst.day1StudyYn}"/></td>
						<td><c:out value="${dataLst.day2StudyYn}"/></td>
						<td><c:out value="${dataLst.day3StudyYn}"/></td>
						<td><c:out value="${dataLst.finishYn}"/></td>					
					</tr>
				</c:forEach>
	
	
			</tbody>
		</table>
	</div>

<div class="board_list_bot">
	<div class="paging" id="paging_div">
		<ul>
			<ui:pagination paginationInfo="${paginationInfo}" type="image" jsFunction="fn_egov_select_noticeList" />
		</ul>
	</div>
</div>