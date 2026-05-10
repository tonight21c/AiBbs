/**
* 주체 그리드의 이벤트 핸들러 클래스
 */
function SingleGridEventHandler(columnInfoLst) {
	this.columnInfoLst = columnInfoLst;
}

/**
* 
 */
SingleGridEventHandler.prototype.addEventListener = function(gridInstance) {
	if (!gridInstance) return;
	
	let handlrObj = this;
	
	gridInstance.on("click", function(event) {
		handlrObj.clickHandler(event);
	});
	
	gridInstance.on("afterChange", function(event) {
		handlrObj.afterCellChanged(event);
	});
	
	gridInstance.on("successResponse", function(event) {
		console.log("successResponse set");
		handlrObj.successResponse(event)
	});		
};

/**
* 단순 클릭 이벤트 처리하는 함수이다.
 */
SingleGridEventHandler.prototype.clickHandler = function(event) {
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
* 그리드의 내용을 수정 이후 수행하는 함수
 */
SingleGridEventHandler.prototype.afterCellChanged = function(event)
{
	let changes = event.changes;
	let gridInstance = event.instance;

	for(let i = 0 ; i < changes.length; i++)
	{		
		let rowObj = changes[i];
		let rowKey = rowObj.rowKey;
		gridInstance.check(rowKey);
	}

}

// 수정 및 삭제 이후 
SingleGridEventHandler.prototype.successResponse = function(event)
{		
	if(!event.xhr.response) return;
	try
	{
		let responseData = JSON.parse(event.xhr.response);
		console.log(responseData);	
		if(responseData.crud == "D") event.instance.reloadData();
		if(responseData.crud == "U") event.instance.reloadData();		
		if(responseData.crud == "C") event.instance.reloadData();		
	}
	catch(e)
	{
		alert("오류가 발생했습니다.\n관리자에게 문의하시기 바랍니다.(내선번호 : 6565)");
	}
		
		
		
}





