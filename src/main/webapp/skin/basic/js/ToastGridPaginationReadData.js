/**
 * @classdesc 토스트 그리드 pagingreaddata 
 */

function ToastGridPaginationReadData(url, searchFrmId, copyToExcelDownloadFnc)
{		
	this.url = url;	
	this.totalPageCount = 1;
	this.copyToExcelDownloadFnc = copyToExcelDownloadFnc;
	this.searchFrmId = searchFrmId;
	this.retObj = null;
};


ToastGridPaginationReadData.prototype.createReadDataApiObj = function()
{
	if(this.retObj) return this.retObj;
	
	var readDataObj = this;
	
	this.retObj = {
		serializer(params) {
			return readDataObj.serializeParams(params);		
		}
	};
	this.retObj.url = this.url;
	this.retObj.method = "POST";
	this.retObj.contentType= "application/x-www-form-urlencoded";
	this.retObj.withCredentials = true;
		
		
	return this.retObj;
};

ToastGridPaginationReadData.prototype.serializeParams = function(params)
{
	console.log(params);
	if(!params) return;
	
	if(this.copyToExcelDownloadFnc) // 엑셀 다운
	{
		this.copyToExcelDownloadFnc();
	}
	
	var _csrf = null;
	//_csrf 변수 존재여부 확인
	if( $("#" + this.searchFrmId) || $("#" + this.searchFrmId +" > input[name='_csrf']:eq(0)"))
	{
		_csrf = $("input[name='_csrf']:eq(0)").val();
		console.log("_csrf : "+ _csrf);	
	}						
	console.log("params : " + $("#" + this.searchFrmId).serialize() + "&page=" + params.page + "&perPage=" + params.perPage + ( _csrf ? "&_csrf=" + _csrf : "" ));
	return $("#" + this.searchFrmId).serialize() + "&page=" + params.page + "&perPage=" + params.perPage + ( _csrf ? "&_csrf=" + _csrf : "" );
};