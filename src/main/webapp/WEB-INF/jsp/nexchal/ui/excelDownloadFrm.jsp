<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<script type="text/javascript">
// 엑셀다운로드
function excelDownload()
{	
	//console.log($("#" + "${param.frmName}").serialize());
	$("#" + "${param.frmName}").submit();
}

/**
 * 엑셀 다운로드 폼에 입력된 객체를 직접 밀어 넣는다.
 */
function ${param.copyToExcelDownloadFnc}()
{	
	let srcChildren = $("#"+"${param.srcSearchFrmName}").children().clone(false);
	
	$("#" + "${param.frmName}").children().remove();
	
	$("#" + "${param.frmName}").append(srcChildren);
	console.log($("#" + "${param.frmName}").serialize());
}
</script>

<%-- 엑셀 다운로드 폼 --%>
<form name="${param.frmName}" id="${param.frmName}" action="${param.excelDownloadUrl}" method="post" target="_new" style="display:none;">
</form>

<%-- 숨겨져 있는 iframe 무조건 display none 으로 해야 한다. --%>
<!-- <iframe id="iframeName" name="iframeName" style="display:none;"></iframe> -->