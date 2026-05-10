/**
 * 
 */

function DialogUpdateFrmInterface(gridInstance, searchFrmId)
{
	this.srcGridInstance = gridInstance;
	this.searchFrmId = searchFrmId;	
}

DialogUpdateFrmInterface.prototype.saveAndUpdateGrid = function (obj, dialogId)
{
	if(!obj) return;
	
	var gridInstance = this.srcGridInstance;
	
	if(confirm('등록하시겠습니까?'))
	{
		$.ajax({
			url: $(obj).prop("action"),
			method : "post",
			dataType : "html",
			data : $(obj).serialize(),
			error: function(){
				alert("실패했습니다.\n관리자에게 문의 바랍니다.");
			},
			success : function(data)
			{
				alert('저장되었습니다.');				
				gridInstance.reloadData();			
				
				closeDialog(dialogId);
			}
		});
	}
}