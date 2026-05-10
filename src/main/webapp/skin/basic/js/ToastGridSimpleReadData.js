/**
 * @classdesc 토스트 그리드 pagingreaddata 
 */

function ToastGridSimpleReadData(url, searchFrmId, copyToExcelDownloadFnc)
{		
	this.url = url;	
	this.totalPageCount = 1;
	this.copyToExcelDownloadFnc = copyToExcelDownloadFnc;
	this.searchFrmId = searchFrmId;
	this.retObj = null;
};


ToastGridSimpleReadData.prototype.createReadDataApiObj = function()
{
	if(this.retObj) return this.retObj;
	
	var readDataObj = this;
		
	this.retObj = {
		url : this.url
	, method : "POST"
	, contentType : "application/x-www-form-urlencoded"
	, withCredentials : true
	};
	return this.retObj;
};