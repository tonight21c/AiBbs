/**
 * 사용자가 직접 회원정보 또는 환경설정을 수정할 시 쓰이는 JAVASCRIPT 클래스 이다.
초기화는 보통 출력 메세지가 위주이다.
messages 객체는 meessage-common_ko.properties 에서 확인하면 된다. ( '.' 을 '_' 로 변경되어 있음)
 */
function FormDataSender(options, messages) 
{
	this.options = options;
	this.messages = messages;
}

FormDataSender.prototype.submitFormUsingAjax = function(frmObj, confirmYn, oEditors) 
{
	let messagesObj = this.messages;
	let thisObj = this;
	
	if(confirmYn && !confirm(this.messages.common_regist_msg))
	{
		return;
	}
	
	try
	{
		// 에디터가 탑재되어 있으면.
		if(oEditors)
		{
			$("textarea.smarteditor2").each(function(){
				let textAreaId = $(this).attr("id");
				let textAreaRequired = $(this).attr("required");
				thisObj.setEditorHtml(textAreaId, textAreaRequired, oEditors);
			});
		}
		
	
		$.ajax({
			url : $(frmObj).prop("action"),
			method : "post",
			dataType : "json",
			data : $(frmObj).serialize(),
			error : function() {
				alert(messagesObj.fail_common_ask_admin);
			},
			success : function(data) {
				if (data.result) {
					alert(messagesObj.success_common_update);
				}
			}
			,beforeSend : function()
			{
				if(typeof onProcessingBlockEvent !== "undefined") onProcessingBlockEvent();
			}
			,complete : function()
			{
				if(typeof afterProcessing !== "undefined") afterProcessing();
			}
		});
	}
	catch(e)
	{
		console.log(e);
	}
}


FormDataSender.prototype.setEditorHtml = function(textAreaId, valueCheckYn, oEditors) 
{
	// 에디터 관련 체크 시작
	let wr_content_editor_data = oEditors.getById[textAreaId].getIR();
	let messagesObj = this.messages;
	
	//smart.editor.setting.jsp 에서 객체가 초기화 되어 있다.
	oEditors.getById[textAreaId].exec('UPDATE_CONTENTS_FIELD', []);
	
	if(valueCheckYn)
	{
		if (jQuery.inArray(document.getElementById(textAreaId).value
			.toLowerCase().replace(/^\s*|\s*$/g, ''), [ '&nbsp;',
			'<p>&nbsp;</p>', '<p><br></p>', '<div><br></div>', '<p></p>',
			'<br>', '' ]) != -1) {
		document.getElementById(textAreaId).value = '';
		}
		if (!wr_content_editor_data
				|| jQuery.inArray(wr_content_editor_data.toLowerCase(), [ '&nbsp;',
						'<p>&nbsp;</p>', '<p><br></p>', '<p></p>', '<br>' ]) != -1) {
			alert(messagesObj.common_no_content_msg);
			oEditors.getById[textAreaId].exec('FOCUS');
			return false;
		}	
	}
	
	//console.log(wr_content_editor_data); 
	$("#"+textAreaId).val(wr_content_editor_data);
}