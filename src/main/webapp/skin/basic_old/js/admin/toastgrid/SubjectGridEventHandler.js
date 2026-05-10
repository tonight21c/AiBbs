/**
* 주체 그리드의 이벤트 핸들러 클래스
 */
function SubjectGridEventHandler(columnInfoLst) {
	this.columnInfoLst = columnInfoLst;
}

/**
* 
 */
SubjectGridEventHandler.prototype.addEventListener = function(gridInstance) {
	if (!gridInstance) return;
	
	let handlrObj = this;
	
	gridInstance.on("click", function(event) {
		handlrObj.clickHandler(event);
	});
};

/**
* 단순 클릭 이벤트 처리하는 함수이다.
 */
SubjectGridEventHandler.prototype.clickHandler = function(event) {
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
			console.log(this.columnInfoLst);
			if(handlrName && sendDataTo) {
				console.log(handlrName+"(event, '" +sendDataTo+ "')");
				eval(handlrName+"(event, '" +sendDataTo+ "')");	
			}
			else if(handlrName) eval(handlrName+"(event)");
		}
	}
};


