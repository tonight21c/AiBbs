/**
* 주체 그리드의 이벤트 핸들러 클래스
 */
function BrowserObjFactory() {
	this.product = {};
}

/**
* 인터페이스를 등록한다.
 */
BrowserObjFactory.prototype.registerProduct = function(interfaceName, product) {
	if(!interfaceName || !product) return;
	
	eval("this.product."+interfaceName+" = product");
};

BrowserObjFactory.prototype.getProduct = function(interfaceName) {
	if(!interfaceName) return;
	let retProduct = null;
	eval("retProduct = this.product."+interfaceName);
	return retProduct;
};



