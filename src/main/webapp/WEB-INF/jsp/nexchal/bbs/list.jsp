<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ page import="nexchal.com.context.BeanFinder"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<jsp:useBean id="strBase64Util" class="nexchal.com.security.StrBase64Util" />

<!-- 검색조건 -->
<jsp:include page="./inc/inc.list.search.frm.jsp" />
<!--// 검색조건 -->

<div class="btn_area al_r">
	<button type="button" onclick="location.href='<c:url value="/bbs/${bbsInfo.bbsMasterVO.bbsId}/regist/form"/>';" class="btn w_100 bg-blue bold">등록</button>
</div>
<jsp:useBean id="nowDate" class="java.util.Date" />
<!-- 게시판 -->
<%-- 일반게시판 목록 템플릿 --%>
<c:if test="${bbsInfo.bbsMasterVO.tmplatId != 'TMPLAT_GALLERY_DEFAULT' }">
	<div class="board_list">
		<table summary="번호, 제목, 게시시작일, 게시종료일, 작성자, 작성일, 조회수  입니다">
			<caption>게시물 목록</caption>
			<colgroup>
				<col style="width: 80px;">
				<col style="width: auto;">
	
	
				<col style="width: 100px;">
	
				<col style="width: 120px;">
				<col style="width: 100px;">
			</colgroup>
			<thead>
				<tr>
					<th scope="col">번호</th>
					<th scope="col">제목</th>
					<th scope="col">작성자</th>
					<th scope="col">작성일</th>
					<th scope="col">조회수</th>
				</tr>
			</thead>
			<tbody>
				<%-- 새글 표식 용 --%>				
				<c:forEach items="${bbsLst}" var="bbsLst" varStatus="staus">
					<tr>
						<td>
							<c:choose>
								<c:when test="${bbsLst.topYn == 'Y'}">Top</c:when>
								<c:otherwise><c:out value="${bbsLst.rn}"/></c:otherwise>
							</c:choose>
						</td>
						<td><a href="<c:out value='/bbs/${bbsLst.bbsId }/${bbsLst.nttId}' />" ><c:out value="${bbsLst.nttSj}" escapeXml="false" />
						
							<%-- 새글 사용여부를 따져서  --%>
							<c:if test="${bbsInfo.bbsMasterOptnVO.useNewYn == 'Y'}">								
								<fmt:parseDate value="${bbsLst.frstRegistPnttm}" pattern="yyyy-MM-dd" var="frstRegistPnttm" />								
								<c:set var="diffMillis" value="${nowDate.time - frstRegistPnttm.time}" />								
								<c:if test="${diffMillis < (60 * 60 * 24 * 1000 * 3)}">
									 <span class="new-icon">새글</span>
								</c:if>
								
							</c:if>
						
						</a></td>
						<td><jsp:include page="./inc/inc.ntcr.nm.jsp">
								<jsp:param name="bbsTyCode" value="${bbsInfo.bbsMasterVO.bbsTyCode }" />
								<jsp:param name="useNameYn" value="${bbsInfo.bbsMasterOptnVO.useNameYn }" />
								<jsp:param name="ntcrId" value="${bbsLst.ntcrId }" />
								<jsp:param name="ntcrNm" value="${bbsLst.ntcrNm }" />
							</jsp:include></td>						
						<td><c:out value="${bbsLst.frstRegistPnttm}"/></td>
						<td><c:out value="${bbsLst.rdcnt}"/></td>					
					</tr>
				</c:forEach>
	
	
			</tbody>
		</table>
	</div>
</c:if>


<%-- 갤러리형 게시판 목록 템플릿 --%>
<c:if test="${bbsInfo.bbsMasterVO.tmplatId == 'TMPLAT_GALLERY_DEFAULT' }">
	<%-- 섬네일 파일 수집 --%>
	<jsp:include page="./inc/inc.select.thumb.img.jsp" />
<%-- 	${thumbImgList } --%>
	<div class="galleryWrap">
		<div class="mwGallery">		
			<c:forEach items="${bbsLst}" var="bbsLst" varStatus="staus">
				<div class="mwList">
					<a href="<c:out value='/bbs/${bbsLst.bbsId }/${bbsLst.nttId}' />" >
						<c:forEach items="${thumbImgList}" var="thumbImg" varStatus="thumbImgStaus">
							<c:if test="${thumbImg.atchFileId == bbsLst.atchFileId }">
								<img src="/image/${strBase64Util.encodeToBase64(thumbImg.fileStreCours)}/${strBase64Util.encodeToBase64(thumbImg.streFileNm)}/${thumbImg.fileExtsn}" alt="1.jpg" />
							</c:if>							
						</c:forEach> 
						 
						<span class="galleryTitle"><c:out value="${bbsLst.nttSj }"/></span> 
						<span class="galleryDate"><c:out value="${bbsLst.frstRegistPnttm }"/></span> 
						<span class="galleryWriter"><c:out value="${bbsLst.ntcrNm }"/></span>
					</a>
				</div>
			</c:forEach>
		</div>
	</div>
</c:if>
<div class="board_list_bot">
	<div class="paging" id="paging_div">
		<ul>
			<ui:pagination paginationInfo="${paginationInfo}" type="image" jsFunction="fn_egov_select_noticeList" />
		</ul>
	</div>
</div>