/**
 * 
 */

$.fn.slideMap = function(options) {
	var mainObj = $(this);
	var objOptions = options;
	
	$(this).find(objOptions.closeSildeMapBtnSelector).click(function(event){
		$("body").removeClass("fixed");	
        mainObj.removeClass("on");
        return false;
	});
	
	$(this).find(options.topMenuSelector).click(function(){
		console.log("top Menu clicked");		
		if($(this).siblings("ul").size() > 0){
			$(options.topMenuSelector).removeClass("on");						
			$(this).toggleClass("on").siblings("ul").show();			
		}
	});
};