<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<%
// PaginationInfo paginationInfo = new PaginationInfo();
// paginationInfo.setCurrentPageNo(searchVO.getPageIndex());
// paginationInfo.setRecordCountPerPage(searchVO.getPageUnit());
// paginationInfo.setPageSize(searchVO.getPageSize());

// searchVO.setFirstIndex(paginationInfo.getFirstRecordIndex());
// searchVO.setLastIndex(paginationInfo.getLastRecordIndex());
// searchVO.setRecordCountPerPage(paginationInfo.getRecordCountPerPage());
/*
	private int currentPageNo;
	private int recordCountPerPage;
	private int pageSize;
	private int totalRecordCount;
	
	private int totalPageCount;
	private int firstPageNoOnPageList;
	private int lastPageNoOnPageList;
	private int firstRecordIndex;
	private int lastRecordIndex;
*/

%>

<jsp:useBean id="paginationInfo" class="org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo" scope="page"></jsp:useBean>
<%-- <jsp:useBean id="ncPropertyService" class="kr.co.nexchal.com.var.NcPropertyService" scope="page" ></jsp:useBean> --%> 

<%-- <jsp:setProperty property="request" name="paginationInfo" value="<%=request%>" /> --%>
<jsp:setProperty property="currentPageNo" name="paginationInfo" value="<%=1 %>" />
<jsp:setProperty property="pageSize" name="paginationInfo" value="10" />
<jsp:setProperty property="recordCountPerPage" name="paginationInfo" value="10" />


<div class="board_list_bot">
	<div class="paging" id="paging_div">
		<ul>
			<ui:pagination paginationInfo="${paginationInfo}" type="image" jsFunction="${params.jsFunction }" />
		</ul>
	</div>
</div>