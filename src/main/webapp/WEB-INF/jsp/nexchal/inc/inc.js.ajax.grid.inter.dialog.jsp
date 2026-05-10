<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<dialog id="${param.popupDialogId}" style="width:${param.width};min-height:${param.minHeight}">
	<div style="width:400px;height:500px;margin:auto;" >
		<div style="margin: 20px auto;" class="tui-grid-layer-state-loading"></div>
	</div>
</dialog>

<script type="text/javascript">

	// 그리드 및 대화상자 인터페이스 명
	let ${param.interfaceName} =  buildGridInterface(
		${param.interfacingGridInstanceName}
		, '${param.columnNames}'
		, '${param.interfaceName}'
		, '${param.pageUrl}'
		, '${param.popupDialogId}');
	
</script>