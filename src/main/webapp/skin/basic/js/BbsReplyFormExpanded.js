/**
* 댓글 다는 클래스를 정의한다
@param commentBoxId - 댓글창 ID
@param expandedCls - 댓글창을 펼치려고 하는 Class
@param expandedCls - 댓글창을 펼치려고 하는 Class  
 */
function BbsReplyFormExpanded(commentBoxId, expandedCls, messages, authenticated, loginFormUrl)
{		
	this.commentBoxId = commentBoxId;	
	this.expandedCls = expandedCls;
	
	
	
	
	//
	$("#" + this.commentBoxId).on("focus",function(){
		
		// 로그인하지 않으면 펼치지 않는다.
		if(!authenticated) return;
		
		if(!$(this).hasClass( expandedCls ))
			$(this).addClass(expandedCls);
	});
	
	$("#" + this.commentBoxId).on("click",function(){
		
		if(!authenticated)
		{
			if(confirm(messages.info_bbs_not_login)) location.href = loginFormUrl;
			return;	
		}
	});

	//
	$("#" + this.commentBoxId).on("blur",function(){
		//let value = $(this).val();
		// 하위 입력한 textarea
		let value = $("#" + commentBoxId + " > form > textarea" ).eq(0).val();
		if($(this).hasClass( expandedCls )  && value.length <= 0  )
			$(this).removeClass(expandedCls);
	});	
	
	
	// textarea 포커스 및 포커스 아웃 이벤트 처리
	$("#" + this.commentBoxId + " > form >  textarea" ).on("focus",function(){
		if(!authenticated) return;
		if(!$("#"+commentBoxId).hasClass(expandedCls))
			$("#"+commentBoxId).addClass(expandedCls);
	});
	
	$("#" + this.commentBoxId + " > form >  textarea" ).on("blur",function(){
		let value = $(this).val();
		if($("#"+commentBoxId).hasClass( expandedCls ) && value.length <= 0)
		{
			$("#"+commentBoxId).trigger("blur");
		}
			
	});
}



