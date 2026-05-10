/**
 * @classdesc 토스트 그리드 pagingreaddata 
 */
$.fn.excelUploadFormEvent = function(options) {	
	
	let optionsObj = options;
	
	let thisObj = this;
	
	$(this).find("input[type='file']").change(function() { // 파일을 지정할 시				
		let fileName = '';
		if(this) fileName = $(this).val().split(/(\\|\/)/g).pop();	
		
		thisObj.find(optionsObj.btnDescFileNameSelector).html(fileName);						
	});
	
	$(this).find(optionsObj.btnDescFileNameSelector).click(function() { // 파일찾기 버튼 클릭 시
		thisObj.find("input[type='file']").trigger('click');				
	});
	
	$(this).find(optionsObj.findFileBtnSelector).click(function() { // 파일찾기 버튼 클릭 시
		thisObj.find("input[type='file']").trigger('click');				
	});	
	
	
	$(this).on("submit",function() { // 파일찾기 버튼 클릭 시
		try
		{
			let fileObjAr = $(this).find("input[type='file']:first");
			let fileObj = null;
			
			if(fileObjAr.size() > 0) fileObj = fileObjAr[0];		
				
			let formData = new FormData();
				
			fileObj = fileObj.files[0];
				
			if(!fileObj) 
			{
				alert("파일을 선택해야 합니다.");
				return;
			}
				
			formData.append('excelFile', fileObj);
				
			$.ajax({
				type : "POST",
				url : optionsObj.uploadUrl,
				enctype: 'multipart/form-data',
				data : formData , 
				processData : false ,
				contentType : false ,
				dataType : "json" ,
				success : function(rtn) {			
	//				console.log("message: ", rtn);
					if(!rtn) {
						alert("오류가 발생했습니다.\n관리자에게 문의하시기 바랍니다.");
						return;
					}
					
					console.log(rtn);
					console.log(optionsObj);
					
					
					// 함수가 전달 될 시
					if(optionsObj.refreshFnc)
					{
						optionsObj.refreshFnc(rtn);
					}
					// 함수가 전달 될 시
					else if(optionsObj.interfacingObj)
					{
						console.log(optionsObj.interfacingObj);
						try
						{
							for(let i = 0 ; i < optionsObj.interfacingObj.length; i++)
							{
								console.log(optionsObj.interfacingObj[i]);
								optionsObj.interfacingObj[i].uploadRefresh(rtn);	
							}
								
						}
						catch(noSuchMethodException)
						{
							alert('오류가 발생했습니다');
							console.log(noSuchMethodException);
						}
						
					}
					
				},
				error : function(err) {
					alert("업로드한 엑셀파일을 확인하시기 바랍니다.");
					console.log("err:", err);
				}
			});
		}
		catch(e)
		{ 
			alert("오류가 발생했습니다.\n관리자에게 문의하시기 바랍니다.");
			console.log(e);
		}
		
		return false;				
	});
	
	return this;	
};

function excelUploadFrmGridInterface(interfacePropsAr)
{		
	this.interfacePropsAr = interfacePropsAr;
}
	
excelUploadFrmGridInterface.prototype.saveExcelUploadGridData = function ()
{		
	if(this.interfacePropsAr)
	{
		for(let i = 0 ; i < this.interfacePropsAr.length; i++)
		{		
			if(this.interfacePropsAr[i].gridInstance)
			{
				this.interfacePropsAr[i].gridInstance.request("createData", {
					url : this.interfacePropsAr[i].ajaxExcelInsertUrl
					, method : "post"
					, showConfirm : true
				});				
			}			
		}			
	}		
}
	
	
