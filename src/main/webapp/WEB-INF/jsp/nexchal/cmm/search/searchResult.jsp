<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%@ page import="nexchal.com.var.MetaDataConf"%>

<%-- <%@ include file="./inc.board.info.jsp"%> --%>

<%-- <c:set var="TEST_MODE" value="Y" scope="request" /> --%>

<link rel="preload" href="${skinPath}css/search.css" as="style" type="text/css" />
<link rel="stylesheet" href="${skinPath}css/search.css" media="all" />

<script type="text/javascript">

function goToSearchAll()
{
	$("#mainFormPageUnit").val('5');
	goToSearchBoardLst('');
}


function goToSearchBoardLst(boardId)
{
	$("input[name='bbsId']").val(boardId);
	$("#mainFormPageIndex").val('1');
	$("#mainForm").submit();	
}

function goPage(cp){
	
	$("#mainFormPageIndex").val(cp);	
	$("#mainForm").submit();
}

<%-- highlight jquery 를 활용하여 검색 키워드에 특정 글꼴 적용 --%>
function highlightStr()
{	
	let searchStr = "${param.query}";
	searchStr = searchStr.split(' ');
	for(let i = 0; i < searchStr.length; i++)
	{
		$(".result-item").highlight(searchStr[i]);
	}	
}

<%-- 장문의 검색 결과의 내용을 줄여 줌 --%>

</script>




<script>
$(document).ready(function(){
	highlightStr();	
});


</script>
	<div class="container-wrap">
		<div id="sec02">
			<div class="wrap">
				<c:set var="totalCnt" value="0" />				
				<c:forEach items="${categoryResult}" var="result" varStatus="status">
					<c:set var="totalCnt" value="${totalCnt + result.cnt }" />
				</c:forEach>
				<p>
					검색어 <span>"${param.query }"</span>에 대한 <span>총 ${totalCnt}건</span>의 검색결과를 찾았습니다.
				</p>
			</div>
		</div>
	</div>
	<div>
		<div id="sec03">
			<div class="container-wrap">
				<div class="wrap">
					<div class="result">
						<div class="category">
							<ul>
								<li class="${ (param.bbsId == null or param.bbsId == '') ? 'on' : ''  }"><a href="javascript:goToSearchAll();">전체 (${totalCnt})</a></li>
								<c:forEach items="${categoryResult}" var="result" varStatus="status">
									<li class="${ (result.bbsId == param.bbsId ) ? 'on' : ''}"><a href="javascript:goToSearchBoardLst('${result.bbsId}');">
											${result.bbsNm} (${result.cnt})</a></li>
								</c:forEach>
							</ul>
							<div class="clear"></div>
						</div>
						<div class="list">
							<div class="list-wrap">
								<c:forEach items="${categoryResult}" var="result" varStatus="status">
									<c:if test="${ (param.bbsId == null or param.bbsId == '') or result.bbsId == param.bbsId }">
										<div class="result-section">
											<%-- 상단에 카테고리의 검색 수를 표기한다. --%>
											<div class="category-cnt">
												<p>
													<span class="">${result.bbsNm}</span> 총 ${result.cnt}건
												</p>
											</div>
											<!-- 결과 항목 시작 -->
											<c:forEach items="${searchResult}" var="searchResult" varStatus="status">
												<c:if test="${searchResult.bbsId == result.bbsId }">
													<div class="result-item">
														<p class="item-title">
															<a href="/bbs/${searchResult.bbsId}/${searchResult.nttId}" target="_new">${searchResult.nttSj }</a>
															${searchResult.frstRegistPnttm }
														</p>
														<p class="item-content">
															<c:out value="${searchResult.nttCnWithoutHtml}" escapeXml="false" />
														</p>
													</div>
												</c:if>												
											</c:forEach>
											<%-- 검색 결과 수 5 초과이고 통합 검색 결과 일 경우 더보기 버튼 노출 --%>

											<c:choose>
												<c:when test="${result.cnt > param.pageUnit and ( param.bbsId == null or param.bbsId == '' ) }">
													<div class="category-more">
														<button onclick="goToSearchBoardLst('${result.bbsId}'); return false;">더보기</button>
													</div>
												</c:when>
												<c:when test="${param.bbsId != null and param.bbsId != '' and paginationInfo != null }">			
													<div class="paging">
														<ul>
															<ui:pagination paginationInfo="${paginationInfo}" type="image" jsFunction="goPage" />
														</ul>
													</div>											
												</c:when>
											</c:choose>
										</div>
									</c:if>
								</c:forEach>
							</div>
						</div>
						<div class="clear"></div>
					</div>
				</div>
			</div>
		</div>
	</div>

	<form name="mainForm" id="mainForm" method="get" action="/search" style="display:none;">
		<input type="hidden" id="bbsId" name="bbsId" value="${param.bbsId}" /> 
		<input type="hidden" id="query" name="query" value="${param.query }" /> 		
		<input type="hidden" name="<%=MetaDataConf.PAGE_INDEX%>" id="mainFormPageIndex" value="${param.pageIndex}" />
		<input type="hidden" name="<%=MetaDataConf.PAGE_UNIT%>" id="mainFormPageUnit" value="10" />
		<input type="hidden" name="<%=MetaDataConf.PAGE_SIZE%>" id="mainFormPageUnit" value="10" />
	</form>