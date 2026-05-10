<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<!-- 게시판 관리자에 다수개의 그룹을 추가하는 대화상자  -->
<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}GroupToBbsMultiAddDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/grp/add/bbs" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="bbsId,groupNm,groupId"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}GroupToBbsMultiAddDialogGridInterface" />
	<jsp:param name="width" value="600px" />
	<jsp:param name="minHeight" value="650px" />		
</jsp:include>

<!-- 다수개의 롤을 추가하는 대화상자  -->
<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}RoleInfoSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/sec/rmt" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="roleCode,roleNm,authorCode"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}RoleInfoMultiAddDialogGridInterface" />
	<jsp:param name="width" value="800px" />
	<jsp:param name="minHeight" value="650px" />		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}CcmCmmnCodeSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/com/popup/ccm/cca" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="codeId,codeIdNm"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}CcmCmmnCodePopupGridInterface" />
	<jsp:param name="width" value="800px" />
	<jsp:param name="minHeight" value="650px" />		
</jsp:include>
<%-- 그룹에 추가하라 사용자 검색 --%>
<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}ClCodeSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/com/popup/ccm/ccc" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="clCode,clCodeNm"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}ClCodePopupGridInterface" />
	<jsp:param name="width" value="800px" />
	<jsp:param name="minHeight" value="650px" />		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}UserToGroupMultiAddDialog" />
	<jsp:param name="pageUrl" value="/adm/com/popup/grp/add/mber" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="userId,userNm,groupId,esntlId"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}UserToGroupMultiAddDialogGridInterface" />
	<jsp:param name="width" value="800px" />
	<jsp:param name="minHeight" value="650px" />		
</jsp:include>

<%-- 사용자가 속하지 않은 검색 --%>
<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}GroupToUserMultiAddDialog" />
	<jsp:param name="pageUrl" value="/adm/com/popup/mber/add/grp" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="groupNm,groupId,esntlId"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}GroupToUserMultiAddDialogGridInterface" />
	<jsp:param name="width" value="800px" />
	<jsp:param name="minHeight" value="650px" />		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}GroupToMenuMultiAddDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/grp/add/menu" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="menuNo,groupNm,groupId"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}GroupToMenuMultiAddDialogGridInterface" />
	<jsp:param name="width" value="600px" />
	<jsp:param name="minHeight" value="650px" />		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}GroupToBtnMultiAddDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/btn/auth/group/to/btn" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="tbMetaUrlBtnDSq,groupNm,groupId"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}GroupToBtnMultiAddDialogGridInterface" />
	<jsp:param name="width" value="600px" />
	<jsp:param name="minHeight" value="650px" />		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}AuthToBtnMultiAddDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/btn/auth/to/add" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="tbMetaUrlBtnDSq,authorNm,authorCode"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}AuthToBtnMultiAddDialogGridInterface" />
	<jsp:param name="width" value="600px" />
	<jsp:param name="minHeight" value="650px" />		
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}UserToAuthorMultiAddDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/scrty/estbs/user" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="userId,userNm,authorCode,esntlId"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}UserToAuthorMultiAddDialogGridInterface" />
	<jsp:param name="width" value="800px" />
	<jsp:param name="minHeight" value="650px" />		
</jsp:include>


<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}ProgrmSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/prm" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="progrmFileNm,url,progrmKoreanNm"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}ProgrmPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}SqlMapSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/sqlmap/info" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="tbMetaUrlSqlmapMSq,sqlmapId"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}SqlMapPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}ExcelDownloadSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/excel/down/m"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="tbMetaUrlExcelDownloadMSq,url,fileName"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}ExcelDownloadPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}ExcelUploadSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/excel/upload/m" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="tbMetaUrlExcelUploadMSq,url,uploadFrmTitle,uploadFrmName"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}ExcelUploadPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}SelectTreeSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/select/tree/m"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="tbMetaUrlSelectTreeMSq,url,modelMapKey"/>
	<jsp:param name="interfaceName" value="${param.gridInstanceName}SelectTreePopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}SelectTreeDetailSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/select/tree/d"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}" />
	<jsp:param name="columnNames" value="tbMetaUrlSelectTreeDSq,url,tableName" />	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}SelectTreeDetailPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}ViewGroupSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/view/group"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="tbMetaUrlViewGroupMSq,groupNm"/>	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}ViewGroupPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}GridInfoSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/toast/grid/info"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="tbMetaUrlToastGridInfoMSq,gridInstanceName,url" />	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}GridInfoPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />			
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}DataModifyFrmSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/data/frm"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="columnNames" value="tbMetaUrlDataModifyFrmMSq,modifyFrmName" />	
	<jsp:param name="interfaceName" value="${param.gridInstanceName}DataModifyFrmPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />			
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}BbsMasterSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/mng/popup/bbs/mst" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}" />
	<jsp:param name="columnNames" value="bbsId,bbsNm" />
	<jsp:param name="interfaceName" value="${param.gridInstanceName}BbsMasterPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<%--버튼 마스터 팝업 인터페이스 설정 --%>
<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}BtnMasterSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/btn/m" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}" />
	<jsp:param name="columnNames" value="btnMName,url,tbMetaUrlBtnMSq" />
	<jsp:param name="interfaceName" value="${param.gridInstanceName}BtnMasterPopupGridInterface" />
	<jsp:param name="width" value="700px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>


<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}SearchFrmSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/search/frm" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}" />
	<jsp:param name="columnNames" value="url,tbMetaUrlSearchFrmMSq,searchFrmName" />
	<jsp:param name="interfaceName" value="${param.gridInstanceName}SearchFrmPopupGridInterface" />
	<jsp:param name="width" value="700px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}TblCudSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/cud/m" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}" />
	<jsp:param name="columnNames" value="url,tableName,tbMetaUrlTblCudMSq,cudGb" />
	<jsp:param name="interfaceName" value="${param.gridInstanceName}TblCudPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}TblCudDetailSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/sym/popup/cud/d" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}" />
	<jsp:param name="columnNames" value="url,tableName,columnName,tbMetaUrlTblCudDSq" />
	<jsp:param name="interfaceName" value="${param.gridInstanceName}TblCudDetailPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}StudySubjectSelectPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/mng/popup/study/subject" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}" />
	<jsp:param name="columnNames" value="subjectNm,tbStudySubjectMSq" />
	<jsp:param name="interfaceName" value="${param.gridInstanceName}StudySubjectPopupGridInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="650px" />
</jsp:include>


<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}QuestionHtmlEditorPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/mng/popup/html/editor" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}" />
	<jsp:param name="columnNames" value="questionTxt" />
	<jsp:param name="interfaceName" value="${param.gridInstanceName}QuestionHtmlEditorPopupInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="500px" />
</jsp:include>

<jsp:include page="../inc/inc.js.ajax.grid.inter.dialog.jsp">	
	<jsp:param name="popupDialogId" value="${param.gridInstanceName}CorrectAnswerHtmlEditorPopupDialog" />
	<jsp:param name="pageUrl" value="/adm/mng/popup/html/editor" />
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}" />
	<jsp:param name="columnNames" value="correctAnswer" />
	<jsp:param name="interfaceName" value="${param.gridInstanceName}CorrectAnswerHtmlEditorPopupInterface" />
	<jsp:param name="width" value="900px" />
	<jsp:param name="minHeight" value="500px" />
</jsp:include>