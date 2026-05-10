<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<%-- 우편번호 검색 팝업 --%>
<jsp:include page="../inc/inc.js.ajax.inter.ctlr.dialog.jsp">
	<jsp:param name="functionSignature" value="openZipSearchPopupDialog"/>
	<jsp:param name="popupDialogId" value="zipSearchPopupDialog"/>
	<jsp:param name="pageUrl" value="/popup/zip/popup.do"/>
	<jsp:param name="interfacingGridInstanceName" value="${param.gridInstanceName}"/>
	<jsp:param name="interfaceName" value="zipSearchPopupGridInterface"/>
	<jsp:param name="tokenizer" value=","/>
	<jsp:param name="innerTokenizer" value="||"/>
	<jsp:param name="width" value="800px"/>
	<jsp:param name="minHeight" value="650px"/>
	<jsp:param name="ctlrWithColumnRelations" value="zip_view=zip,zip=zip,adres=address1||address2"/>		
</jsp:include>

