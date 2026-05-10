/**
 * 
 */

function MemberManager() {
}



MemberManager.prototype.registMember = function(frmObj) 
{
	return confirm('<spring:message code="common.regist.msg" />');
}

MemberManager.prototype.checkPassword = function(frmObj) 
{
	$.ajax({
		url : $(frmObj).prop("action"),
		method : "post",
		dataType : "html",
		data : $(frmObj).serialize(),
		error : function() {
			alert("실패했습니다.\n관리자에게 문의 바랍니다.");
		},
		success : function(data) {
			if (data) {
				$("#formUserUpdateDiv").html(data);

			}
		}
	});
}


