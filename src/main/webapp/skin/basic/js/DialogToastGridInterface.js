/**
 * 대화상자에 탑재된 그리드 와 부모 윈도우간 그리드와 상호 소통을 구현하는 클래스
 */
function DialogToastGridInterface(gridInstance, columnNames, objName, pageUrl, popupDialogId)
{
	this.objName = objName; // 인터페이스 선언 변수명
	this.srcGridInstance = gridInstance;	 // 원본 그리드 인스턴스
	this.columnNames = columnNames; // 연동할 컬럼명들(, 분리)
	this.pageUrl = pageUrl; //
	this.popupDialogId = popupDialogId;
	
	
	this.srcRowKey = null;
	this.openDialogPageCalled = false;	
}

/**
* 상호 그리드간 컬럼명이 일치해야 값을 갱신할 수 있음
 */
DialogToastGridInterface.prototype.dialogEditorContentUpdate = function(editorId )
{		
	if(!(this.srcRowKey == 0 || this.srcRowKey)) return;
	
	//console.log(this.srcGridInstance);
	let columnNamesAr = this.columnNames.split(',');
	
	let updateValueCtlr = document.getElementById(editorId);
	if(updateValueCtlr) updateValueCtlr = updateValueCtlr.value;
	
	console.log("updateValueCtlr : " + updateValueCtlr);
	
	if(columnNamesAr != null)
	{
		for(let i = 0 ; i < columnNamesAr.length; i++)
		{			
			this.srcGridInstance.setValue( this.srcRowKey , columnNamesAr[i], updateValueCtlr);			
		}	
	}
	
	closeDialog(this.popupDialogId);
}


DialogToastGridInterface.prototype.rowKeyUpdate = function(rowKey)
{
	console.log(this.srcGridInstance);
	this.srcRowKey = rowKey;	
	console.log(this.srcRowKey);	
}

/**
* 서버 부하를 방지하기 위해 불러온 페이지는 굳이 열 필요 없이 세팅
 */
DialogToastGridInterface.prototype.updateOpenDialogPageCalled = function(called)
{
	this.openDialogPageCalled = called;
}

/**
* ajax로 페이지 html 를 가져오고 대화상자를 연다.
masterFrm - 자식윈도우에서 보낼 form 객체
requiredFieldNm 필수 필드 없으면 보낼 수 없음
 */
DialogToastGridInterface.prototype.openSettingACellDialog = function(event, editorYn)
{		
	let thisObj = this;
	let rowKey = event.rowKey;
	
	console.log(event);
	
	// 연결할 rowkey 세팅한다.
	this.rowKeyUpdate(rowKey);
	
	openDialog(this.popupDialogId);
	
	if(this.openDialogPageCalled) 
	{
		thisObj.editorUpdate(event);
		return;
	}		
	
	let qryString = "popupDialogId=" + this.popupDialogId + "&interfaceName=" + this.objName;	
	
	$.ajax({
		url: this.pageUrl,
		method : "post",
		dataType : "html",
		data : qryString,
		error: function()
		{
			alert("실패했습니다.\n관리자에게 문의 바랍니다.");				
		},
		success : function(data)
		{
			thisObj.updateOpenDialogPageCalled(true);
			$("#" + thisObj.popupDialogId).html(data);
		}
		,complete : function()
		{
			if(editorYn)
			{
				thisObj.editorUpdate(event, true);
			}
		}
	});
}

/**
* ajax로 페이지 html 를 가져오고 대화상자를 연다.
masterFrm - 자식윈도우에서 보낼 form 객체
requiredFieldNm 필수 필드 없으면 보낼 수 없음
 */
DialogToastGridInterface.prototype.openSettingACellEditorDialog = function(event)
{		
	this.openSettingACellDialog(event, true);
	
}

DialogToastGridInterface.prototype.editorUpdate = function(event, loadYn)
{
	
	let rowKey = event.rowKey;
	let columnNames = this.columnNames;
	
	let gridInstance2 = event.instance;
	
	let popupEditorObj = null;
	eval( "popupEditorObj = " + this.popupDialogId + "UpdateHtml");
	
	if(columnNames)
	{
		let columnNamesAr = columnNames.split(",");
		console.log("columnNames : " + columnNamesAr);
		for(let i = 0 ; i < columnNamesAr.length; i++)
		{
			let innerCellValue = gridInstance2.getValue(rowKey, columnNamesAr[i]);
			
			$("#" + this.popupDialogId + "TextArea").val(innerCellValue);
			if(!loadYn) {
				popupEditorObj(innerCellValue);
				
			}
			
		}
	}
	 
}

/**
* ajax로 페이지 html 를 가져오고 대화상자를 연다.
masterFrm - 자식윈도우에서 보낼 form 객체
requiredFieldNm 필수 필드 없으면 보낼 수 없음
 */
DialogToastGridInterface.prototype.sendFrmDataAndOpenDialogPage = function(masterFrm, requiredFieldNm, checkMessage)
{		
	let thisObj = this;
	let frmSerializeStr = null;
	
	if(masterFrm && requiredFieldNm && checkMessage){
		let keyFieldValue = $("#" + masterFrm + " #" + requiredFieldNm).val();
		
		if(!keyFieldValue) {
			alert(checkMessage);
			return;	
		}
		frmSerializeStr = $("#" + masterFrm).serialize();
	}
	
	openDialog(this.popupDialogId);
	if(this.openDialogPageCalled)
	{
		this.dialogFrmSubmit(frmSerializeStr);
		return;	
	} 		
	
	let qryString = "popupDialogId=" + thisObj.popupDialogId + "&interfaceName=" + this.objName;	
	
	$.ajax({
		url: this.pageUrl,
		method : "post",
		dataType : "html",
		data : qryString,
		error: function()
		{
			alert("실패했습니다.\n관리자에게 문의 바랍니다.");				
		},
		success : function(data)
		{
			thisObj.updateOpenDialogPageCalled(true);
			$("#" + thisObj.popupDialogId).html(data);			
			
			thisObj.dialogFrmSubmit(frmSerializeStr);
		}
	});
}

DialogToastGridInterface.prototype.dialogFrmSubmit = function(frmSerializeStr)
{
	try
	{
		
		if(frmSerializeStr) {
			// 역직렬화 테스트
			$("#" + this.popupDialogId +" form").each(function(){
				$(this).deserialize(frmSerializeStr);
				$(this).submit() ;
			});						
		}
	}
	catch(deserializeException){}
}

/**
* 상호 그리드간 컬럼명이 일치해야 값을 갱신할 수 있음
 */
DialogToastGridInterface.prototype.dialogListItemClicked = function(eventObj)
{		
	if(!(this.srcRowKey == 0 || this.srcRowKey)) return;
	
	//console.log(this.srcGridInstance);
	let columnNamesAr = this.columnNames.split(',');
	
	// 대화상자 내 배치한 그리드 인스턴스
	let gridInstance2 = eventObj.instance;
	
	//if(!columnNamesAr.includes(columnName)) return;
	
	let gridInstance2RowKey = eventObj.rowKey;
	
	if(columnNamesAr != null)
	{
		for(let i = 0 ; i < columnNamesAr.length; i++)
		{
			let rowValue = gridInstance2.getValue(gridInstance2RowKey, columnNamesAr[i]);
			this.srcGridInstance.setValue( this.srcRowKey , columnNamesAr[i], rowValue);			
		}	
	}	
	
	console.log(this.popupDialogId);
	closeDialog(this.popupDialogId);
}

/**
* 상호 그리드간 컬럼명이 일치해야 값을 갱신할 수 있음
 */
DialogToastGridInterface.prototype.addMultiRow = function(gridInstance)
{		
	// 대화상자 내 배치한 그리드 인스턴스
	
	let columnNamesAr = this.columnNames.split(',');
	
	//if(!columnNamesAr.includes(columnName)) return;
	
	let checkedRows = gridInstance.getCheckedRows();
	
	console.log(checkedRows);
	
	if(checkedRows != null && this.srcGridInstance)
	{
		for(let i = 0 ; i < checkedRows.length; i++)
		{
			let innerRow = {};
			for(let j = 0 ; j < columnNamesAr.length; j++)
			{
				try				
				{
					eval("innerRow."+columnNamesAr[j]+" = checkedRows[i]." + columnNamesAr[j]);
				}
				catch(e)
				{					
					
				}
			}
			console.log(innerRow);
			//this.srcGridInstance.prependRow( innerRow , {focus:false});
			this.srcGridInstance.prependRow( checkedRows[i] , {focus:false});			
		}	
	}	
}
