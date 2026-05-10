/**
 * 
 */

$.fn.headerGnb = function(options) {

	var mainObj = $(this);
	var objOptions = options;
	var timeOutObj = null;
	
	$(this).find("li." +objOptions.level1LiCls).mouseover(function(){
		//console.log("gnb height : " + mainObj.height());
		
		// 타임아웃 객체가 초기화 되었으면 무조건 초기화 처리 한다.
		if(timeOutObj != null) clearTimeout(timeOutObj);
		
		if(!mainObj.hasClass(objOptions.gnbHoverClass)) 
		{
			mainObj.addClass(objOptions.gnbHoverClass);
			mainObj.find("ul." + objOptions.level2UlCls).slideDown(objOptions.slideDurations);
		}
		
		// 최상위 메뉴 (1레벨) 하위에 있는 메뉴에 호버링 하고 있더라도 밑줄을 그어야 한다.
		if(!$(this).hasClass(objOptions.columnHoverClass) && $(this).hasClass(objOptions.level1LiCls)) 
			$(this).addClass(objOptions.columnHoverClass);	
	});
	
	$(this).find("li." + objOptions.level1LiCls).mouseleave(function(){		
		
		if($(this).hasClass(objOptions.columnHoverClass)) 
			$(this).removeClass(objOptions.columnHoverClass);	
		
	});
	
	$(this).mouseleave(function(){
		
		//console.log("gnb height : " + mainObj.height());		
		removeOnClass();				
	});
	
	
	// 마우스가 빠져나갈 시 수행하는 함수
	function removeOnClass()
	{
		timeOutObj = setTimeout(function(){
		
			if(mainObj.hasClass(objOptions.gnbHoverClass)) // on class 가 있으면 진행하면 된다.
			{ 
				mainObj.removeClass(objOptions.gnbHoverClass);
				mainObj.find("ul." + objOptions.level2UlCls).slideUp(objOptions.slideDurations);
			}
		}, objOptions.mouseOutDelay);
	}

	
};