/**
*
 */
function DataManagerWithToastGrid(gridInstanceCnf, eventHandlerObj, keyField)
{		
	this.gridInstanceCnf = gridInstanceCnf;
	this.gridInstance = null;	
	this.eventHandlerObj = eventHandlerObj;
	this.keyField = keyField;	
	this.excelUploadResultKey = null;
}

DataManagerWithToastGrid.prototype.getGridInstance = function(divId)
{	
	console.log(this.gridInstanceCnf);
	
	try
	{		
		if(this.eventHandlerObj.setContextMenu)
		{
			this.eventHandlerObj.setContextMenu(this, this.gridInstanceCnf);
		}
	}
	catch(noSuchMethodException){}
	
	if(!this.gridInstanceCnf.el) this.gridInstanceCnf.el = document.getElementById(divId);
	
	if(!this.gridInstance)
	{
		this.gridInstance = new Grid(this.gridInstanceCnf);		
	} 
	else this.gridInstance.clear();
	
	if(this.gridInstance && this.keyField)
	{		
		let keyFieldColum = this.gridInstance.getColumn(this.keyField);
		console.log(keyFieldColum);
		// 일반 자료 표시 방식이면 굳이 disabled 할 필요 없다.
		if(keyFieldColum && keyFieldColum.editor) this.gridInstance.disableColumn(this.keyField)
	} 
	
		
	return this.gridInstance;
}

/**
* 이벤트 핸들러 Obj
 */
DataManagerWithToastGrid.prototype.callHandlerObjsListner = function()
{		
	if(!this.eventHandlerObj) return;	
	
	this.eventHandlerObj.addEventListener(this.gridInstance);
}

/**
* 상호 그리드간 컬럼명이 일치해야 값을 갱신할 수 있음
 */
DataManagerWithToastGrid.prototype.addEventListener = function(eventType, hndlr)
{		
	if(!eventType || !hndlr) return;	
	
	this.gridInstance.on(eventType, function(event) {			
		hndlr(event);
	});	
}

/**
* 예: SingleGridEventHandler 가 그리드 이벤트 핸들러를 등록해야 한다. 
*/
DataManagerWithToastGrid.prototype.addSuccessResponseListener = function(eventType, hndlr)
{		
	this.gridInstance.on(eventType, function(event) {			
		if(hndlr) hndlr(event);
		if(!event.xhr.response) return;
		try
		{
			let responseData = JSON.parse(event.xhr.response);
			console.log(responseData);	
			if(responseData.crud == "D") event.instance.reloadData();
			if(responseData.crud == "U") event.instance.reloadData();			
			
		}
		catch(e)
		{
			alert("오류가 발생했습니다.\n관리자에게 문의하시기 바랍니다.(내선번호 : 6565)");
		}
		
		
	});	
}


DataManagerWithToastGrid.prototype.deleteData = function(requestYn)
{
	if(!this.gridInstance.getCheckedRows() 
		|| this.gridInstance.getCheckedRows().length == 0)
	{
		alert("삭제할 데이터를 체크하여 주시기 바랍니디."); 
	}
	if(this.gridInstance.removeCheckedRows(requestYn))
	{
		if(requestYn == true)
		{
			try
			{
				this.gridInstance.request("deleteData", {method : "POST" ,checkedOnly : true, showConfirm : false});
			}
			catch(e)
			{
				console.log(e);
			}	
		}		
	}	
}

DataManagerWithToastGrid.prototype.readData = function()
{
	let dataSource = this.gridInstanceCnf.data;
	console.log(dataSource);
	this.gridInstance.readData(1, dataSource, true);	
}

DataManagerWithToastGrid.prototype.modifyData = function(hasConfirmed)
{
	if(hasConfirmed || confirm("저장하시겠습니까?"))
	{
		this.gridInstance.request("modifyData", {checkedOnly:true, showConfirm : false});
	}
}

DataManagerWithToastGrid.prototype.modifyAllData = function()
{
	if(confirm("저장하시겠습니까?"))
	{
		this.gridInstance.checkAll();
		this.gridInstance.request("modifyData", {checkedOnly:false, showConfirm : false});
	}	
}

// form 에 있는 데이터와 함께 밀어 넣는다.
DataManagerWithToastGrid.prototype.sendAllData = function(frmName)
{
	let allRows = this.gridInstance.getData();
	
	console.log(allRows);
	
	console.log(this.gridInstanceCnf);
	try
	{
		if(confirm("저장하시겠습니까?"))
		{
			let url = this.gridInstanceCnf.data.api.modifyData.url;
			
			$("#"+frmName + " input," + "#"+frmName + " textarea," + "#"+frmName + " select").each(function(){
				for(let i = 0 ; i < allRows.length; i++)
				{
					console.log("allRows[i]." + $(this).prop("name") + " = '"+$(this).val()+"'");
					eval("allRows[i]." + $(this).prop("name") + " = '"+$(this).val()+"'");					
				}					
			});
			
			
			this.sendRows(url, null, null, allRows);
		}
	}
	catch(noVariableException)
	{
		
	}
}

DataManagerWithToastGrid.prototype.appendRow = function(propName)
{			
	let newRowData = {isCreated : true};
	let thisObj = this;
	console.log("appendRow Called , propName : " + propName);	
	
	if(propName != null && propName != '')
	{		
		this.refKeyField = propName;
		console.log("this.refKeyField : " + this.refKeyField);
		let queryString = window.location.search;
		console.log(queryString);
		let urlParams = new URLSearchParams(queryString); 
		let propNameValue = urlParams.get(propName);		
		if(propNameValue) eval("newRowData." + propName + " = '" + propNameValue + "'");
		

		setTimeout(function(){
			thisObj.setKeyFieldColumnEnabled();		
		}, 100);

	}
	
	
	this.gridInstance.appendRow(newRowData,{at : 0 , focus : true});
}



DataManagerWithToastGrid.prototype.uploadRefresh  = function(data)
{
	//cert_upload_gridInstance.clear();
	
	//console.log("cert_upload_gridInstance");
	
	console.log(data);
	
	let uploadData = null;
	
	console.log(this.excelUploadResultKey);
	
	eval("uploadData = data." + this.excelUploadResultKey);	
	
	if(uploadData)
	{
		this.gridInstance.clear();
		for(let i = 0 ; i < uploadData.length; i++)
		{	
			//무조건 순환 반복하여 밀어 넣어야 함 그렇지 않으면 반영이 안됨
			this.gridInstance.appendRow(uploadData[i]);
		}
		this.gridInstance.checkAll();		
	}	
	return true;
}

DataManagerWithToastGrid.prototype.filter = function(type, frmObj)
{		
	let innerGridInstance = this.gridInstance;
	innerGridInstance.expandAll();	
	setTimeout(function(){
		try
		{
			$(frmObj).find("select,input,textarea").each(function(){
				let innerId = $(this).prop("id");
				let innerValue = $(this).val();
				
				if(innerValue)
				{
					let innerState = [{
					  code: type
					,value: innerValue
					}];
					
					//console.log(innerId);
					//console.log(innerState);
					innerGridInstance.filter(innerId,innerState);
				}							
			});
		} catch(innerException){}	
	}, 1000);
		
}

DataManagerWithToastGrid.prototype.setKeyFieldColumnEnabled = function()
{
	// true로 세팅해야 키값만 가져옴
	let modifiedRows = this.gridInstance.getModifiedRows({rowKeyOnly : true});
	//console.log(modifiedRowsKey);
	try
	{
		let createdRowsKey = modifiedRows.createdRows;
		for(let i = 0 ; i < createdRowsKey.length; i++)
		{
			// 추가된 행의 셀의 키값을 입력할 수 있게 한다.
			console.log(createdRowsKey[i]);
			this.gridInstance.enableCell(createdRowsKey[i], this.keyField); // 
			this.gridInstance.startEditing(createdRowsKey[i], this.keyField, true); //포커싱 및 편접 가능
			
		}	
	}
	catch(noSuchPropertiesException)
	{
		console.log(noSuchPropertiesException);
	}
	
	
	
	//thisObj.gridInstance.enableCell(newRowObj.rowKey, thisObj.keyField);
	
}

/*
* @desc 트리 형태(메뉴) 그리드에서 행을 추가할 시
 */
DataManagerWithToastGrid.prototype.appendTreeRowHndlr = function(rowKey, columnName)
{
	let thisObj = this;
	let targetRowData = this.gridInstance.getRow(rowKey);
	
	
	
	this.gridInstance.appendTreeRow( {_attributes : {checked:true} ,upperId : targetRowData.id, rowOrdr : targetRowData.rowOrdr } , 
	{parentRowKey :rowKey, focus : true});
	
	
	
	setTimeout(function(){
		 
		thisObj.setKeyFieldColumnEnabled();
		//thisObj.gridInstance.enableCell(newRowObj.rowKey, thisObj.keyField);
	}, 100);
	
	
	//상위 메뉴를 펼친다.
	this.gridInstance.expand(rowKey, false);
}

/*
체크되어 있는 그리드 데이터의 키값을 넘겨준다.
 */
DataManagerWithToastGrid.prototype.sendCheckedRows = function(url, frmName, keyName)
{
	let checkedRows = this.gridInstance.getCheckedRows();
	this.sendRows(url, frmName, keyName, checkedRows);
}

/*
체크되어 있는 그리드 데이터의 키값을 넘겨준다.
 */
DataManagerWithToastGrid.prototype.sendRows = function(url, frmName, keyName, rows)
{
	try
	{
		let thisObj = this;		
		console.log(rows);
		
		let dataQry = [];
		
		for(let i = 0 ; i < rows.length;i++)
		{ 
			let uniqKeyId = i + 1;
			if(crypto.randomUUID) uniqKeyId = crypto.randomUUID();
			
			dataQry.push("uuid=" + uniqKeyId ) ;
			
			// uuid
			// 키값이 있을 경우
			if(keyName)	dataQry.push(keyName + "_" + uniqKeyId+ "=" + eval("rows[i]." + keyName) ) ;
			else
			{				
				for(key in rows[i])
				{
					dataQry.push(key + "_" + uniqKeyId+ "=" + eval("rows[i]." + key) ) ;
				}
			}
		}
	
	
		if(dataQry!= null && dataQry.length > 0)
		{
			$.ajax({
				url : url		
				, method : "post"
				, dataType : "html"
				, data :  (frmName != null ? $("#"+frmName).serialize() + "&" : "" )  
				 + dataQry.join("&")			
				, error: function(){
					alert("실패했습니다.\n관리자에게 문의 바랍니다.");
				}
				, success : function(data)
				{
					alert("저장했습니다");
					thisObj.gridInstance.reloadData();
				}
			});
		}
	}
	catch(funcException)
	{
		
	}
	
}


/*
엑셀 업로드 시 객체 명을 지정한다.
 */
DataManagerWithToastGrid.prototype.updateExcelUploadResultKey = function(keyName)
{
	this.excelUploadResultKey = keyName;
}
