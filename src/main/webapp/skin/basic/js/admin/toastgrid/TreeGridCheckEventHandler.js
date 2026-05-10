/**
* 주체 그리드의 이벤트 핸들러 클래스
 */
function TreeGridCheckEventHandler(columnInfoLst) {
	this.columnInfoLst = columnInfoLst;
}

/**
* 
 */
TreeGridCheckEventHandler.prototype.addEventListener = function(gridInstance) {
	if (!gridInstance) return;
	
	let handlrObj = this;
	
	gridInstance.on("click", function(event) {
		handlrObj.clickHandler(event);
	});	
	
	gridInstance.on("successResponse", function(event) {
		console.log("successResponse set");
		handlrObj.successResponse(event)
	});		
};

/**
* 단순 클릭 이벤트 처리하는 함수이다.
 */
TreeGridCheckEventHandler.prototype.clickHandler = function(event) {
	//console.log(event);
	let rowKey = event.rowKey;

	if (!(rowKey == 0 || rowKey)) return;

	let columnName = event.columnName;
	if (this.columnInfoLst == null) return;

	// 컬럼 정보 리스트를 순회해서 핸들러가 있는지 없는지 확인 후 핸들러를 수행한다.
	for (let i = 0; i < this.columnInfoLst.length; i++) {
		if (columnName == this.columnInfoLst[i].name) {
			let handlrName = this.columnInfoLst[i].clickHndlrMethod;
			let sendDataTo = this.columnInfoLst[i].sendDataTo;
			
			if(handlrName && sendDataTo) eval(handlrName+"(event, '" +sendDataTo+ "')");
			else if(handlrName) eval(handlrName+"(event)");
		}
	}
};

/**
* isChecked 를 활용하여 좌측에 있는 checkbox 체크
 */
TreeGridCheckEventHandler.prototype.updateCheckedData = function(event)
{
	let allData = event.instance.getData();
	try
	{
		for(let i = 0 ; i < allData.length; i++)
		{
			if(allData[i].isChecked == "true")
			{
				event.instance.check(allData[i].rowKey);
			}
		}
	}
	catch(except)
	{
		console.log(except);
	}
}

// 수정 및 삭제 이후 
TreeGridCheckEventHandler.prototype.successResponse = function(event)
{		
	let thisObj = this;
	if(!event.xhr.response) return;
	try
	{
		let responseData = JSON.parse(event.xhr.response);
		console.log(responseData);	
		
		setTimeout(function(){
			event.instance.expandAll();			
		},100);
		
		setTimeout(function(){	
			
			if(responseData.crud == "R"){
				thisObj.updateCheckedData(event);
			} 					
			
		},500);
	}
	catch(e)
	{
		console.log(e);
		alert("오류가 발생했습니다.\n관리자에게 문의하시기 바랍니다.(내선번호 : 6565)");
	}
		
		
		
}





