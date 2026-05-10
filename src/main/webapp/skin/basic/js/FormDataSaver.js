/**
 * 사용자가 직접 회원정보 또는 환경설정을 수정할 시 쓰이는 JAVASCRIPT 클래스 이다.
초기화는 보통 출력 메세지가 위주이다.
messages 객체는 meessage-common_ko.properties 에서 확인하면 된다. ( '.' 을 '_' 로 변경되어 있음)
 */
function FormDataSaver(options, messages) 
{
	this.options = options;
	console.log(this.options);
	this.messages = messages;
}

FormDataSaver.prototype.saveForm = function(frmObj) 
{
	let thisOptions = this.options;
	let thisObj = this;
	try
	{	
		// url 을 활용하여 저장한다.
		let saveItemKey = thisObj.genrateItemKey(frmObj);
		thisOptions.storageObj.setItem(saveItemKey, $(frmObj).serialize());	
	}
	catch(e)
	{
		console.log(e);
	}
}


FormDataSaver.prototype.loadForm = function() 
{
	let thisOptions = this.options;
	let thisObj = this;
	try
	{	
		// url 을 활용하여 저장한다.
		let url = location.pathname;
		$("form").each(function(){			
			let saveItemKey = thisObj.genrateItemKey(this);			
			let frmSerializeStr = thisOptions.storageObj.getItem(saveItemKey);	
			$(this).deserialize(frmSerializeStr);
		});
			
	}
	catch(e)
	{
		console.log(e);
	}
}

FormDataSaver.prototype.genrateItemKey = function(frmObj)
{
	let url = location.pathname;
	let frmObjId = $(frmObj).prop("id");
	
	return url + "||" + frmObjId;
} 
