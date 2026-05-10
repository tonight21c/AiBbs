<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<c:choose>
<%-- bbsId 가 있다면 수정하는 폼으로 인지해야 한다. --%>
	<c:when test="${ param.nttId != null and param.nttId != '' and (dtlData == null or dtlData == '') }">
		<script type="text/javascript">
			if('${param.password}' != '')
				alert('<spring:message code="fail.user.passwordUpdate1" />');			
			else
				alert('<spring:message code="cop.bbs.msg.alreadydelete" />');		
			
			history.back(-1);
			
		</script>
	</c:when>
	<c:otherwise>
	


<script src="<c:url value='/'/>skin/basic/js/jquery.file.dropdown.js" type="text/javascript"></script>


<c:set var="dataModifyFrm" value="${insFrmInfo != null ? insFrmInfo : updFrmInfo}" />
<c:set var="actionUrl" value="${insFrmInfo != null ? '/bbs/' += bbsInfo.bbsMasterVO.bbsId += '/regist' : '/bbs/' += bbsInfo.bbsMasterVO.bbsId += '/modify/' += dtlData.nttId }" />
<c:set var="dndFileObjNamePre" value="dndFileObj_" scope="request" />
<c:set var="addFileAndCnToAreaFunc" value="addFileAndCnToArea" scope="request" />



<form name="bbsFrm" id="bbsFrm" method="POST" action="<c:url value="${actionUrl}"/>" onsubmit="return checkFormData(this);" enctype="multipart/form-data">
	<input type="hidden" value="${param.bbsId}" name="bbsId" />
	<div class="board_view">
		<table>
			<colgroup>
				<col style="width: 170px;">
				<col style="width: auto;">
			</colgroup>

			<c:forEach items="${dataModifyFrm}" var="frmInfo" varStatus="staus">
				<c:set var="bbsOptnCtrlChk" value="false" />
				<%-- 데이터변경 컨트롤과 게시판 속성을 연동하여 컨트롤 표출 여부를 따진다. --%>
				<c:if test="${
					(
						(frmInfo.input_name != 'secretYn' and frmInfo.input_name != 'category' and frmInfo.input_name != 'hotYn' and frmInfo.input_name != 'password' )
						or (frmInfo.input_name == 'secretYn' and bbsInfo.bbsMasterOptnVO.useSecretYn == 'Y')
						or (frmInfo.input_name == 'category' and bbsInfo.bbsMasterOptnVO.useCategoryYn == 'Y')
						or (frmInfo.input_name == 'topYn' and bbsInfo.bbsMasterOptnVO.useTopYn == 'Y')				
						or (frmInfo.input_name == 'password' and sessionScope.LoginVO == null)
								
					) }">
					
					<c:set var="bbsOptnCtrlChk" value="true" />
					
				</c:if>
				
				
				<%-- 코드ID 를 미리세팅 --%>
				<c:set var="ctrlCodeId" value="${frmInfo.code_id }" />
				
				<%-- 게시판의 분류 사용여부를 따질시!!!! --%>
				<c:if test="${frmInfo.input_name == 'category' and bbsInfo.bbsMasterOptnVO.useCategoryYn == 'Y' and bbsInfo.bbsMasterOptnVO.categoryCodeId != ''}">					
					<c:set var="ctrlCodeId" value="${bbsInfo.bbsMasterOptnVO.categoryCodeId}" />					
				</c:if>
			
			
				<c:choose>
					<c:when test="${frmInfo.input_type != 'hidden' and bbsOptnCtrlChk}">
						<tr>
							<td class="lb">																
								${frmInfo.title}${frmInfo.req_yn == 'Y' ? '<span class="req">필수</span>' : '' }
							</td>
							<td>
					</c:when>
					<c:otherwise>
						<div>
					</c:otherwise>
				</c:choose>
				
				<c:if test="${bbsOptnCtrlChk}">
					<jsp:include page="../form/form.ctrl.jsp" flush="true">
						<jsp:param name="name" value="${frmInfo.input_name }"></jsp:param>
						<jsp:param name="title" value="${frmInfo.title }"></jsp:param>
						<jsp:param name="field_typ" value="${frmInfo.input_type }"></jsp:param>
						<jsp:param name="req_yn" value="${frmInfo.req_yn }"></jsp:param>
						<jsp:param name="code_id" value="${ctrlCodeId}"></jsp:param>
						<jsp:param name="data_type" value="${frmInfo.data_type }"></jsp:param>
						<jsp:param name="pattern" value="${frmInfo.pattern }"></jsp:param>
						<jsp:param name="upper_column_name" value="${frmInfo.upper_column_name }"></jsp:param>
						<jsp:param name="default_value" value="${frmInfo.default_value }"></jsp:param>
						<jsp:param name="upper_column_value" value="${frmInfo.upper_column_value }"></jsp:param>
						<jsp:param name="value" value="${dtlData[frmInfo.input_name]}"></jsp:param>
						<jsp:param name="ctrl_class" value="${frmInfo.input_class}"></jsp:param>
						<jsp:param name="key_field_yn" value="${frmInfo.key_field_yn}"></jsp:param>
						<jsp:param name="div_wrap_yn" value="Y"></jsp:param>
					</jsp:include>
				</c:if>
				
				<%-- 수정화면에서 파일 수정용 시작 --%>
				<c:if test="${frmInfo.input_type == 'file' }">
					<c:import url="/cmm/fms/selectFileInfsForUpdate.do" charEncoding="utf-8">
						<c:param name="param_atchFileId" value="${dtlData.atchFileId}" />
					</c:import>		
				</c:if>
				<%-- 수정화면에서 파일 수정용 종료 --%>
				
				<c:choose>
					<c:when test="${frmInfo.field_typ != 'hidden' and bbsOptnCtrlChk }">
						</td>
						</tr>
					</c:when>
					<c:otherwise>
						</div>
					</c:otherwise>
				</c:choose>
			</c:forEach>
		</table>
	</div>
	<div class="board_view_bot">
		<div class="left_col btn3"></div>

		<div class="right_col btn1">
			
			<button type="submit" class="btn bg-blue bold w_100"><spring:message code="button.save" /></button>
			<button onclick="location.href='<c:url value="/bbs/${bbsInfo.bbsMasterVO.bbsId}" />';" type="button" class="btn bg-blue bold w_100"><spring:message code="button.list" /></button>				
			<!-- 저장 -->
			
			<!-- 목록 -->
		</div>
	</div>
</form>

<script type="text/javascript">
	function checkFormData(obj)
	{
		// 에디터 관련 체크 시작
		let wr_content_editor_data = oEditors.getById['nttCn'].getIR();
		
		oEditors.getById['nttCn'].exec('UPDATE_CONTENTS_FIELD', []);
		
		if (jQuery.inArray(document.getElementById('nttCn').value
				.toLowerCase().replace(/^\s*|\s*$/g, ''), [ '&nbsp;',
				'<p>&nbsp;</p>', '<p><br></p>', '<div><br></div>', '<p></p>',
				'<br>', '' ]) != -1) {
			document.getElementById('nttCn').value = '';
		}
		if (!wr_content_editor_data
				|| jQuery.inArray(wr_content_editor_data.toLowerCase(), [ '&nbsp;',
						'<p>&nbsp;</p>', '<p><br></p>', '<p></p>', '<br>' ]) != -1) {
			alert("내용을 입력해 주십시오.");
			oEditors.getById['nttCn'].exec('FOCUS');
			return false;
		}
		console.log(wr_content_editor_data); 
		$("textarea.editor").val(wr_content_editor_data);
		// 에디터 관련 체크 종료
		
		//console.log("formObj : ");
		//console.log(obj);
		
		// 폼객체 초기화
		let formData = new FormData(obj);
		
		console.log(formData);
		//formData.delete('files');
		
		
		
		<%-- 첨부된 파일을 밀어 넣는다. --%>
		<c:forEach items="${dataModifyFrm}" var="frmInfo" varStatus="staus">
			<c:if test="${frmInfo.input_type == 'file' }">
				//파일 객체 지우기
				formData.delete("${frmInfo.input_name}");
				<c:if test="${bbsInfo.bbsMasterOptnVO.useFileContentYn == 'Y'}">
					//파일 설명 지우기
					formData.delete("${frmInfo.input_name}Cn");
				</c:if>
				${dndFileObjNamePre}${frmInfo.input_name}.appendFilesToFormData(formData,"${frmInfo.input_name}");					
			</c:if>
		</c:forEach>			
		
		//console.log(formData.get("uploadFile"));
		
// 		let confirmYn = confirm('<spring:message code="common.save.msg" />')
		
		if(confirm('<spring:message code="common.save.msg" />'))
		{
			$.ajax({
				type : "POST",
				url : $(obj).prop("action"),
				enctype: 'multipart/form-data',
				data : formData , 
				processData : false ,
		        contentType : false ,
		        dataType : "html" ,
				success : function(rtn) {			
					alert('등록되었습니다.');
					location.href = "<c:url value='/bbs/${bbsInfo.bbsMasterVO.bbsId}'/>";
				},
				error : function(err) {
					alert('<spring:message code="fail.common.msg" />');
					console.log("err:", err);
				}
				,beforeSend : function()
				{
					if(onProcessingBlockEvent) onProcessingBlockEvent();
				}
				,complete : function()
				{
					if(afterProcessing) afterProcessing();
				}
			});
		
		}
		
		return false;
	}	
	
	
</script>

<%-- 파일 드래그앤 드롭 세팅 시작 --%>
<c:forEach items="${dataModifyFrm}" var="frmInfo" varStatus="staus">

	<c:if test="${frmInfo.input_type == 'file' }">
		<script type="text/javascript">
			var ${dndFileObjNamePre}${frmInfo.input_name} = $("#dnd_${frmInfo.input_name}").fileDropDown({
				uploadSize : 50
				, maxUploadSize : 500
				, permitExts : [ 'jpeg', 'jpg', 'png', 'gif', 'bmp']
				, objVarName : "${dndFileObjNamePre}${frmInfo.input_name}"
				, darkMode : ${OLD_VERSION == 'Y' ? 'false' : 'true' }
				, dragEnabled : ${bbsInfo.bbsMasterOptnVO.useFileContentYn == 'Y' ? 'false' : 'true' }
			});
			
			<c:if test="${bbsInfo.bbsMasterOptnVO.useFileContentYn == 'N'}">
				var multiFileSender = $("#${frmInfo.input_name }").multiFileSender({
					toDndFileObj : ${dndFileObjNamePre}${frmInfo.input_name}
				});
			</c:if>			
		</script>
	</c:if>
</c:forEach>
<%-- 파일 드래그앤 드롭 세팅 종료 --%>

<!-- 에디터 활성 코드 -->
<jsp:include page="../form/smart.editor.setting.jsp" />
<!-- 파일 다운로드 및 삭제 관련 -->
<jsp:include page="../inc/inc.js.file.jsp" />
</c:otherwise>
</c:choose>