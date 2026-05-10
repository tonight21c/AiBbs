/**
* 주체 그리드의 이벤트 핸들러 클래스
 */
function SingleGridTreeEventHandler(columnInfoLst) {
	this.columnInfoLst = columnInfoLst;
}

/**
* 
 */
SingleGridTreeEventHandler.prototype.addEventListener = function(gridInstance) {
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
	
	gridInstance.on("drop", function(event) {
		console.log("drop set");
		handlrObj.dndHandler(event)
	});	
};

/**
* 단순 클릭 이벤트 처리하는 함수이다.
 */
SingleGridTreeEventHandler.prototype.clickHandler = function(event) {
	//console.log(event);
	let rowKey = event.rowKey;
	
	console.log(event.instance.getRow(rowKey));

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
SingleGridTreeEventHandler.prototype.afterCellChanged = function(event)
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
SingleGridTreeEventHandler.prototype.successResponse = function(event)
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

/**
드래그앤 드랍 이벤트 핸들러
id 와 upperId 필드는 있어야 함.
groupId -> id
upperGroupId -> upperId

 */
SingleGridTreeEventHandler.prototype.dndHandler = function(event)
{
	let thisObj = this;
	let gridInstance = event.instance;
	let appended = event.appended;
	let dropRowData = gridInstance.getRow(event.rowKey); 
	let targetRowData = gridInstance.getRow(event.targetRowKey);
	
	//console.log("targetRowData: " + targetRowData);
	
	try
	{
		if(!targetRowData)
		{
			gridInstance.checkAll();
		}
		if(appended && event.rowKey != event.targetRowKey)
		{
			//console.log(dropRowData);
			//console.log(targetRowData);
			//dropRowData.upperId = targetRowData.id;
			//dropRowData._attributes.checked = true;
			
			//gridInstance.setRow(event.rowKey, dropRowData);
			
			gridInstance.setValue(event.rowKey, "upperId", targetRowData.id, false);			
			gridInstance.expand(event.targetRowKey, false);	
			
			
			setTimeout(function(){				
				gridInstance.check(event.targetRowKey);
			}, 50);
			
		}
		else if(!appended && 
			(dropRowData.upperId != targetRowData.upperId || dropRowData.upperId == targetRowData.upperId ) )
		{			
			gridInstance.setValue(event.rowKey, "upperId", targetRowData.upperId, false);
			//gridInstance.enableRow(event.rowKey,true);
			
			setTimeout(function(){
				
				
				//부모노드 체크 할 것
				let parentRow = gridInstance.getParentRow(event.rowKey);				
				if(parentRow) gridInstance.check(parentRow.rowKey);		
				
			}, 50);
			
		}
	}
	catch(noSuchPropertyEx)
	{
		//console.log(noSuchPropertyEx);
	}
	
	
	setTimeout(function(){
		gridInstance.check(event.rowKey);		
		thisObj.updateOrdr(gridInstance);	
	}, 100);
	
	//console.log(dropRowData);

}

SingleGridTreeEventHandler.prototype.updateOrdr = function(gridInstance)
{
	
	let rowCount = gridInstance.getRowCount();	
	for(let i = 0; i < rowCount; i++)
	{
		let rowObj = gridInstance.getRowAt(i);		
		gridInstance.setValue(rowObj.rowKey, "rowOrdr", i+1, false);		
	}
}


SingleGridTreeEventHandler.prototype.setContextMenu = function(gridDataManager, gridConfig)
{
	let thisObj = this;
	gridConfig.contextMenu =  ({ rowKey, columnName }) => (				 
    [
      [
        {
          name: 'appendRowData',
          label: '추가',
          action: function(){
        	  gridDataManager.appendTreeRowHndlr(rowKey, columnName);
          },
          classNames: ['my']
        }
      ]
    ]
  );
}






