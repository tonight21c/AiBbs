/**
 * 
 */
function DialogToastGridCtrlInterface(ctlrWithColumnRelations, tokenizer, innerTokenizer)
{
	this.ctlrWithColumnRelations = ctlrWithColumnRelations;
	this.tokenizer = tokenizer;
	this.innerTokenizer = innerTokenizer;
}

/**
* 상호 그리드간 컬럼명이 일치해야 값을 갱신할 수 있음
 */
DialogToastGridCtrlInterface.prototype.dialogListItemClicked = function(eventObj)
{			
	let ctlrWithColumnRelationsAr = this.ctlrWithColumnRelations.split(this.tokenizer);
	
	let gridInstance2 = eventObj.instance;
	
	console.log(eventObj);
	
	//if(!columnNamesAr.includes(columnName)) return;
	
	let gridInstance2RowKey = eventObj.rowKey;
	
	if(ctlrWithColumnRelationsAr != null)
	{
		for(let i = 0 ; i < ctlrWithColumnRelationsAr.length; i++)
		{
			
			let relations = ctlrWithColumnRelationsAr[i];
			let namesAr = relations.split('=');
			
			if(namesAr.length < 2) return;
			
			let columnName = namesAr[1];			
			// 컬럼명의 배열을 분리해서
			let gridColumnNameAr = columnName.split(this.innerTokenizer);
			
			console.log(gridColumnNameAr);
			
			
			if(gridColumnNameAr.length > 1) // innerTokenizer를 컬럼명을 분리할 시
			{
				for(let j = 0 ; j < gridColumnNameAr.length; j++)
				{
					console.log(eventObj.columnName == gridColumnNameAr[j]);
					if(eventObj.columnName == gridColumnNameAr[j]) columnName = eventObj.columnName;
				}
			}			
			
			let rowValue = gridInstance2.getValue(gridInstance2RowKey, columnName);
			
			$("#" + namesAr[0]).val(rowValue);		
		}	
	}	
}
