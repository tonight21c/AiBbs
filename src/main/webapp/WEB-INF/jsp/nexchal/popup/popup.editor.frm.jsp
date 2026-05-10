<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec"%>

<c:set var="saveFuncName" value="updateHtmlData" />

<script type="text/javascript">
/**
 * 선택된 아이템으로 grid에 전달
 */ 
function ${param.popupDialogId}${saveFuncName}(editorId)
{	
	// 그리드 interface 이름이 넘어와야 상호 작용할 수 있음.
	if(!${param.interfaceName}) return;
	if(!${param.interfaceName}.dialogEditorContentUpdate) return;
	
	
	
	let wr_content_editor_data = ${param.popupDialogId}oEditors.getById[editorId].getIR();
	
	${param.popupDialogId}oEditors.getById[editorId].exec('UPDATE_CONTENTS_FIELD', []);
	
	if (jQuery.inArray(document.getElementById(editorId).value
			.toLowerCase().replace(/^\s*|\s*$/g, ''), [ '&nbsp;',
			'<p>&nbsp;</p>', '<p><br></p>', '<div><br></div>', '<p></p>',
			'<br>', '' ]) != -1) {
		document.getElementById(editorId).value = '';
	}
	if (!wr_content_editor_data
			|| jQuery.inArray(wr_content_editor_data.toLowerCase(), [ '&nbsp;',
					'<p>&nbsp;</p>', '<p><br></p>', '<p></p>', '<br>' ]) != -1) {
		alert("내용을 입력해 주십시오.");
		${param.popupDialogId}oEditors.getById['${param.popupDialogId}TextArea'].exec('FOCUS');
		return false;
	}
	
	$("#"+editorId).val(wr_content_editor_data);
	
	
	${param.popupDialogId}oEditors.getById[editorId].exec("SET_IR", [""]);
	
	
	// setColumnNames - controller 메소드에서 이름 지정함
	${param.interfaceName}.dialogEditorContentUpdate(editorId);
}

function ${param.popupDialogId}UpdateHtml(value)
{
	${param.popupDialogId}oEditors.getById["${param.popupDialogId}TextArea"].exec("SET_IR", [value]);	
}
</script>
<div>		
	<div class="tbl_frm01 tbl_wrap">
		<div>
			<textarea id="${param.popupDialogId}TextArea" name="${param.popupDialogId}TextArea"></textarea>
		</div>
	</div>

	<!-- 목록/저장버튼  -->
	<div class="board_view_bot">

		<div class="right_col btn1">
			<button class="btn" type="button" onclick="${param.popupDialogId}${saveFuncName}('${param.popupDialogId}TextArea')">
				<spring:message code="button.update" />
			</button>
			<!-- 저장 -->
			<button class="btn" type="button" onclick="closeDialog('${param.popupDialogId}');">
				<spring:message code="button.close" />
			</button>
			<!-- 목록 -->
		</div>
	</div>
	<!-- // 목록/저장버튼 끝  -->
	

</div>
<script type="text/javascript">

var ${param.popupDialogId}oEditors = [];

nhn.husky.EZCreator.createInIFrame({
	oAppRef : ${param.popupDialogId}oEditors,
	elPlaceHolder : '${param.popupDialogId}TextArea',
	sSkinURI : "<c:url value="/plugin/editor/smarteditor2/" />"
			+ "SmartEditor2Skin.html",
	htParams : {
		bUseToolbar : true, // 툴바 사용 여부 (true:사용/ false:사용하지 않음)
		bUseVerticalResizer : true, // 입력창 크기 조절바 사용 여부 (true:사용/ false:사용하지 않음)
		bUseModeChanger : true, // 모드 탭(Editor | HTML | TEXT) 사용 여부 (true:사용/ false:사용하지 않음)
		bSkipXssFilter : true, // client-side xss filter 무시 여부 (true:사용하지 않음 / 그외:사용)
		//aAdditionalFontList : aAdditionalFontSet,		// 추가 글꼴 목록
		fOnBeforeUnload : function() {
			//alert("완료!");
		}
	}, //boolean	
	height : "450px",
	fCreator : "createSEditor2"
});

</script>