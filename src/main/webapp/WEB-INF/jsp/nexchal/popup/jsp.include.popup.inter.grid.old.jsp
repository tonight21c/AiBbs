<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<%-- 프로그램 찾기 팝업 --%>
<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openProgrmSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="progrmSelectPopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/sym/prm/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="progrmSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="progrmFileNm,url"/>		
</jsp:include>

<%-- sqlMap 찾기 팝업 --%>
<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openSqlMapSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="sqlmapSelectPopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/sym/meta/sqlmap/info/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="sqlmapSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="tbMetaUrlSqlmapMSq,sqlmapId"/>		
</jsp:include>

<%-- excel다운로드 찾기 팝업 --%>
<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openExcelDownloadSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="excelDownloadSelectPopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/sym/meta/excel/down/m/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="excelDownloadSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="tbMetaUrlExcelDownloadMSq,url,fileName"/>		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openExcelUploadSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="excelUploadSelectPopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/sym/meta/excel/upload/m/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="excelUploadSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="tbMetaUrlExcelUploadMSq,url,uploadFrmTitle,uploadFrmName"/>		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openSelectTreeSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="selectTreePopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/sym/meta/select/tree/m/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="selectTreeSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="tbMetaUrlSelectTreeMSq,url,modelMapKey"/>		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openSelectTreeDetailSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="selectTreeDetailPopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/sym/meta/select/tree/d/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="selectTreeDetailSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="tbMetaUrlSelectTreeDSq,url,tableName"/>		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openViewGroupSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="viewGroupPopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/sym/view/group/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="viewGroupSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="tbMetaUrlViewGroupMSq,groupNm"/>		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openBbsMasterSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="bbsMasterPopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/bbs/mst/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="bbsMasterSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="bbsId,bbsNm"/>		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openTblCudSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="tblCudPopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/sym/meta/cud/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="tblCudSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="tableName,columnName,tbMetaUrlTblCudMSq"/>		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openGridInfoSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="gridInfoPopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/sym/meta/toast/grid/info/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="gridInfoSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="url,tbMetaUrlToastGridInfoMSq"/>		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.old.jsp">
	<jsp:param name="functionSignature" value="openSearchFrmSelectPopupDialog"/>
	<jsp:param name="popupDialogId" value="searchFrmPopupDialog"/>
	<jsp:param name="pageUrl" value="/adm/sym/meta/search/frm/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="searchFrmSelectPopupGridInterface"/>
	<jsp:param name="columnNames" value="url,tbMetaUrlSearchFrmMSq,searchFrmName"/>		
</jsp:include>