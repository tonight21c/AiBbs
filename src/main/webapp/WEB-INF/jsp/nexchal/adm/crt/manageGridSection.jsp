<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>

<script type="text/javascript">
/**
 * 선택된 아이템으로 grid에 전달
 */ 
$(document).ready(function(){
	
	try
	{		
		var frmSerializeStr = localStorage.getItem("manageGridSection.jsp");
		$("#FrmId").deserialize(frmSerializeStr);		
	}
	catch(e)
	{
		console.log(e);
	}
	
}) ;
 
function ajaxSave(obj)
{		
	localStorage.setItem("manageGridSection.jsp", $(obj).serialize());
	if(!confirm('저장하시겠습니까?')) return;	
	$.ajax({
		url: $(obj).prop("action"),
		method : "post",
		dataType : "html",
		data : $(obj).serialize(),
		error: function(){
			alert("실패했습니다.\n관리자에게 문의 바랍니다.");
		},
		success : function(data)
		{
			alert('<spring:message code="success.common.insert" />');			
		}
	});
}
</script>
<div>	
	<form id="FrmId" name="FrmName" action="/adm/meta/crt/modify/grid/section" onsubmit="ajaxSave(this); return false;" method="post">
		<sec:csrfInput/>
		<div class="tbl_frm01 tbl_wrap">
			<table summary="" style="min-width:800px">				
				<tr><th scope="row">table_name</th><td><input type="text" size="150" name="table_name" value="" class="frm_input" />	</td></tr>
				<tr><th scope="row">keyFieldName</th><td><input type="text" size="150" name="keyFieldName" value="keyFieldName" class="frm_input" />	</td></tr>
				
				<tr><th scope="row">progrmFileNm</th><td><input type="text" size="150" name="progrmFileNm" value="" class="frm_input" />	</td></tr>
				<tr><th scope="row">path</th><td><input type="text" size="150" name="path" value="" class="frm_input" />	</td></tr>
				<tr><th scope="row">mng_type</th><td>					
					<select name="mng_type" class="frm_input">
						<option value="sym">sym</option>
						<option value="com">com</option>
						<option value="mng">mng</option>
					</select>	
				</td></tr>
				
				<tr><th scope="row">readDataUrl</th><td><input type="text" size="150" name="readDataUrl" value="" class="frm_input" />	</td></tr>
				<tr><th scope="row">readDataProgrmFileNm</th><td><input type="text" size="150" name="readDataProgrmFileNm" value="" class="frm_input" />	</td></tr>
				<tr><th scope="row">updateDataUrl</th><td><input type="text" size="150" name="updateDataUrl" value="" class="frm_input" />	</td></tr>
				<tr><th scope="row">updateDataProgrmFileNm</th><td><input type="text" size="150" name="updateDataProgrmFileNm" value="" class="frm_input" />	</td></tr>
				<tr><th scope="row">deleteDataUrl</th><td><input type="text" size="150" name="deleteDataUrl" value="" class="frm_input" />	</td></tr>				
				<tr><th scope="row">deleteDataProgrmFileNm</th><td><input type="text" size="150" name="deleteDataProgrmFileNm" value="" class="frm_input" />	</td></tr>
				
				<tr><th scope="row">daoNameSpace</th><td><input type="text" size="150" name="daoNameSpace" value="" class="frm_input" />	</td></tr>				
				<tr><th scope="row">main_event_hndr_class</th><td><input type="text" size="150" name="main_event_hndr_class" value="SingleGridEventHandler" class="frm_input" />	</td></tr>
				
				
			</table>
		</div>

		<!-- 목록/저장버튼  -->
		<div class="board_view_bot">
			<div class="left_col btn3"></div>

			<div class="right_col btn1">
				<button class="btn" type="submit">
					<spring:message code="button.save" />
				</button>				
			</div>
		</div>
		<!-- // 목록/저장버튼 끝  -->

	</form>
</div>