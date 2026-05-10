/**
*
 */
function DataManagerWithForm(frmName)
{		
	this.frmName = frmName;
	this.excelUploadResultKey = null;
}



DataManagerWithForm.prototype.uploadRefresh  = function(data)
{
	//cert_upload_gridInstance.clear();
	
	//console.log("cert_upload_gridInstance");
	
	console.log(data);	
	
	let uploadData = null;
	
	console.log(this.excelUploadResultKey);
	
	eval("uploadData = data." + this.excelUploadResultKey);	
	
	if(uploadData)
	{
		for(let i = 0 ; i < uploadData.length; i++)
		{
			$("#" + this.frmName).find("select,input,textarea").each(function(){
				let innerName = $(this).prop("name");
				let innerValue = null;
				let innerType = $(this).prop("type");
				
				if(innerType == 'submit' || innerType =='button' || innerType =='reset' ) return;
				
				try
				{
					eval("innerValue=uploadData[i]." + innerName);
				}
				catch(noSuchPropertyException)
				{
					console.log(noSuchPropertyException);
				}			
				if(innerValue) $(this).val(innerValue);										
			});	
		}
		
	}	
	return true;
}

/*
엑셀 업로드 시 객체 명을 지정한다.
 */
DataManagerWithForm.prototype.updateExcelUploadResultKey = function(keyName)
{
	this.excelUploadResultKey = keyName;
}