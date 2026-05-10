<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<%-- 그리드 및 UI 세팅 변수 시작 --%>
<c:set var="dataSourceName" value="${progrm_file_nm}popupDataSource" />
<c:set var="gridInstanceName" value="${progrm_file_nm}popupGridInstance" />
<c:set var="showDetailFunc" value="${progrm_file_nm}popShowDetail" />
<c:set var="columnsVarName" value="${progrm_file_nm}popupColumnsInfo" />
<c:set var="searchFrmName" value="${progrm_file_nm}popupSearchForm" />

<c:set var="pageIndexName" value="${progrm_file_nm}popupPageIndexName" />

<c:set var="gridDivId" value="${progrm_file_nm}popupGrid" />

<c:set var="selectItemAndSendData" value="${progrm_file_nm}selectItemAndSendData" />



<%-- controller메소드에서 지정하면 됨 --%>
<%-- <c:set var="readDataUrl" value="./ajaxLst.do" /> --%>
<c:set var="initMehtodName" value="${progrm_file_nm}initPopupToastGrid" />
<%-- keyParamName, keyFieldName 값 제거 --%>
<c:set var="keyFieldName" value="garbage" />
<c:set var="simpleClickHndlr" value="popupListItemClicked"/>

<%-- 토스트 그리드 정보를 활용하여 키 컬럼 추출 keyFieldName추출 --%>
<c:forEach items="${toastGridColumnInfo}" var="toastGridColumnInfo" varStatus="status">
	<c:if test="${toastGridColumnInfo.key_field_yn == 'true'}">
		<c:set var="keyFieldName" value="${toastGridColumnInfo.name}" />
	</c:if>
</c:forEach>

<c:set var="dataManagerName" value="popupDataManagerWithToastGrid"/>
<c:set var="gridConfigName" value="popupGridConfig"/>

<c:set var="readDataSourceName" value="popupReadDataSource"/>

<jsp:include page="../grid/toast/inc.grid.columns.click.hndlr.jsp">	
	<jsp:param name="functionSignature" value="${simpleClickHndlr }"/>		
</jsp:include>

<%-- 토스트 그리드 datasource 세팅 jsp --%>
<jsp:include page="../grid/toast/inc.grid.data.read.jsp">
	<jsp:param name="readDataUrl" value="${readDataUrl}" />
	<jsp:param name="searchFrmId" value="${searchFrmName}" />	
	<jsp:param name="dataSourceName" value="${readDataSourceName }" />	
	<jsp:param name="copyToExcelDownloadFnc" value="${copyToExcelDownloadFnc}"/>
	<jsp:param name="pageIndexName" value="${pageIndexName }" />	
</jsp:include>

<%-- 토스트 그리드 컬럼 설정 --%>
<jsp:include page="../grid/toast/inc.grid.columns.jsp">
	<jsp:param name="columnsVarName" value="${columnsVarName}"/>	
</jsp:include>

<%-- 필요시 datasource.jsp에 아래의 값을 올려야 할 것 --%>
<%-- 	<jsp:param name="keyParamName" value="${keyParamName}" />	 --%>
<%-- 	<jsp:param name="keyFieldName" value="${keyFieldName}" /> --%>



<jsp:include page="../grid/toast/inc.init.grid.config.jsp">
	<jsp:param name="gridDivId" value="${gridDivId}"/>
	<jsp:param name="dataSourceName" value="${dataSourceName }"/>	
	<jsp:param name="gridInstanceName" value="${gridInstanceName }"/>	
	<jsp:param name="columnsVarName" value="${columnsVarName}"/>
	
	<jsp:param name="gridConfigName" value="${gridConfigName}"/>
	
	<jsp:param name="readDataName" value="${readDataSourceName}"/>		
	
	<jsp:param name="usePageOptions" value="true" />
	<jsp:param name="useCheckbox" value="false" />	
	<jsp:param name="minBodyHeight" value="250" />
	
</jsp:include>

<script type="text/javascript">
	var ${dataManagerName} = null
	var ${gridInstanceName} = null
</script>


<script type="text/javascript">
function ${initMehtodName}()
{
	${dataManagerName} = new DataManagerWithToastGrid(${gridConfigName});
	${gridInstanceName} = ${dataManagerName}.getGridInstance('${gridDivId}');	
	
	<jsp:include page="../grid/toast/inc.grid.add.event.hndlr.jsp">	
		<jsp:param name="dataManagerName" value="${dataManagerName}" />		
		<jsp:param name="simpleClickHndlr" value="${simpleClickHndlr}" />
		<jsp:param name="useScriptTag" value="N" />
	</jsp:include>
}

</script>

<script type="text/javascript">
/**
 * 선택된 아이템으로 grid에 전달
 */ 
function ${selectItemAndSendData}(event)
{	
	// 그리드 interface 이름이 넘어와야 상호 작용할 수 있음.
	if(!${param.interfaceName}) return;
	if(!${param.interfaceName}.dialogListItemClicked) return;
	
	// setColumnNames - controller 메소드에서 이름 지정함
	${param.interfaceName}.dialogListItemClicked(event);

	
	closeDialog('${param.popupDialogId}');	
	
}
</script>




<div class="popup POP_POST_SEARCH">
  <div class="pop_inner">
      <div class="pop_header">
          <h1>우편번호 찾기</h1>
          <button type="button" class="close" onclick="closeDialog('${param.popupDialogId}'); ">닫기</button>
      </div>

      <div class="pop_container">
          <!-- 검색조건 -->	                
          <form name="${searchFrmName}" id="${searchFrmName}" action="/sym/cmm/EgovCcmZipSearchList.do" method="post" onsubmit="${dataManagerName}.readData(); return false;" autocomplete="off">
			<input name="searchCondition" type="hidden" size="35" value="4">
				<div class="condition">
			    	<label for="" class="lb mr10">동 명 : </label>
		        	<span class="item f_search">
		            	<input class="f_input w_350" name="searchKeyword" type="text" value="" maxlength="20" title="동명">
		                 <button class="btn" type="submit" onclick="javascript:fn_egov_search_Zip();"><spring:message code="button.inquire"></spring:message></button><!-- 조회 -->
					</span>
				</div>						
			</form>
            <!--// 검색조건 -->

          <!-- 게시판 -->
          
          <div id="${gridDivId}" class="mt40"></div>
          
         
          <!-- // 페이지 네비게이션 끝 -->
          <!--// 게시판 -->
        </div>
    </div>
</div>

<script type="text/javascript">
${initMehtodName}();
</script>

<!-- 엑셀다운로드 폼 영역 종료 -->