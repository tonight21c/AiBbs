/**
 * 사용자가 직접 회원정보 또는 환경설정을 수정할 시 쓰이는 JAVASCRIPT 클래스 이다.
초기화는 보통 출력 메세지가 위주이다.
messages 객체는 meessage-common_ko.properties 에서 확인하면 된다. ( '.' 을 '_' 로 변경되어 있음)
 */
function MemberManager(options, messages) 
{
	this.options = options;
	this.messages = messages;
}


// 그리드에 표시되어 있는 초기화 버튼을 클릭하면 초기화 진행
MemberManager.prototype.initPasswordWithGridInstance = function(event)
{
	let thisObj = this;
	let rowKey = event.rowKey;
	let gridInstance = event.instance;	
	let messagesObj = this.messages;	
	
	
	if(!confirm(messagesObj.confirm_init_password_msg)) return;
	
	
	let esntlId = gridInstance.getValue(rowKey, 'esntlId');
	let userId = gridInstance.getValue(rowKey, 'userId');
	
	// 연결할 rowkey 세팅한다.
		
	let qryString = "esntlId="+esntlId+"&userId="+userId+"&uniqId="+esntlId;	
	
	$.ajax({
		url: thisObj.options.initPasswordUrl,
		method : "post",
		dataType : "html",
		data : qryString,
		error: function()
		{
			alert(messagesObj.fail_common_ask_admin);	
		},
		success : function(data)
		{
			// 완료 결과에 따라 메세지 출려여부 확인한다.
			if(data){
				alert(messagesObj.info_init_password_msg);
			} 
		}
	});		
}

MemberManager.prototype.approveUserWithGridInstance = function(event)
{		
	
	
	let thisObj = this;
	let rowKey = event.rowKey;
	let gridInstance = event.instance;	 
	
	let messagesObj = this.messages;
	
	let userStatus = gridInstance.getValue(rowKey, event.columnName);
	
	if(userStatus == "P" || !confirm(messagesObj.common_acknowledgement_msg)) return;
	
	
	let esntlId = gridInstance.getValue(rowKey, 'esntlId');
	
	// 연결할 rowkey 세팅한다.
		
	let qryString = "esntlId=" + esntlId;	
	
	$.ajax({
		url: thisObj.options.approveUrl,
		method : "post",
		dataType : "json",
		data : qryString,
		error: function()
		{
			alert(messagesObj.fail_common_ask_admin);	
		},
		success : function(data)
		{
			// 완료 결과에 따라 메세지 출려여부 확인한다.
			if(data){
				alert(messagesObj.info_approve_complete_msg);
				gridInstance.reloadData();
			} 
		}
	});
}

MemberManager.prototype.registMember = function(frmObj) 
{
	let messagesObj = this.messages;
	if(frmObj.password && frmObj.password2)
	{
		if (frmObj.password.value != frmObj.password2.value) {
			alert(messagesObj.fail_user_passwordUpdate2);
			return false;
		}	
	}
	return confirm(this.messages.common_regist_msg);
}

MemberManager.prototype.updateMember = function(frmObj) 
{
	let messagesObj = this.messages;
	if(!confirm(this.messages.common_regist_msg))
		return;
	
	$.ajax({
		url : $(frmObj).prop("action"),
		method : "post",
		dataType : "html",
		data : $(frmObj).serialize(),
		error : function() {
			alert(messagesObj.fail_common_ask_admin);
		},
		success : function(data) {
			if (data) {
				$("#formUserUpdateDiv").html(data);
			}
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

MemberManager.prototype.checkPassword = function(frmObj) 
{
	let messagesObj = this.messages;
	$.ajax({
		url : $(frmObj).prop("action"),
		method : "post",
		dataType : "html",
		data : $(frmObj).serialize(),
		error : function() {
			alert(messagesObj.fail_common_ask_admin);
		},
		success : function(data) {
			if (data) {
				$("#formUserUpdateDiv").html(data);

			}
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

MemberManager.prototype.fnReturnId = function (frmId) {
	let retVal = "";
	let messagesObj = this.messages;

	let userCnt = $("#" + frmId + " #usedCnt").val();

	console.log("#" + frmId + " #usedCnt");
	console.log("userCnt :" + userCnt);

	if (userCnt == 0) {
		retVal = document.checkForm.resultId.value;

		$("#memberRegistFrm input#userId").val(retVal);
		$("#memberRegistFrm input#userIdView").val(retVal);
		closeDialog('idCheckDialog');
	} else if (userCnt > 0) {
		alert("이미 사용 중인 아이디입니다.");
		return;
	} else {
		alert("먼저 중복 확인을 실행하십시오");
		return;
	}
}


MemberManager.prototype.fnCheckId = function(frmObj) {
	let messagesObj = this.messages;
	
	
	if (frmObj.checkId.value == "") {
		alert("중복 조회할 아이디를 입력하십시오.");
		frmObj.checkId.focus();
		return;
	}

	$.ajax({
		url : $(frmObj).prop("action"),
		method : "post",
		dataType : "json",
		data : $(frmObj).serialize(),
		error : function() {
			alert(messagesObj.fail_common_ask_admin);
		},
		success : function(json) {
			if (json.data) {
				$("#resultId").val(frmObj.checkId.value);
				$("#usedCnt").val(json.data.usedCnt);

				let message = "<span>" + frmObj.checkId.value + "</span> 는 ";

				if (json.data.usedCnt > 0)
					message += "사용할수 없는 아이디입니다.";
				else
					message += "사용가능한 아이디입니다.";

				$(frmObj).find("p.result").html(message);

			}
		}
		,beforeSend : function()
		{						
			$(frmObj).find("p.result").html('&nbsp;');
			$(frmObj).find("p.result").addClass("loading-middle");
		}
		,complete : function()
		{			
			$(frmObj).find("p.result").removeClass("loading-middle");
		}
	});
	return false;
}


MemberManager.prototype.updatePassword = function(frmObj) {
	let messagesObj = this.messages;
		
	if (!frmObj.password.value ) {
		alert('현재 비밀번호를 입력해야 합니다');
		return false;
	}

	//
	if (frmObj.newPassword.value != frmObj.newPasswordConfirm.value) {
		alert(messagesObj.customMessages.fail_user_passwordUpdate2);
		return false;
	}

	return confirm(this.messages.common_update_msg);
}