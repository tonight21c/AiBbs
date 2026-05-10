/**
 * 
 */

$.fn.leftMenu = function(options) {
	
	var objOptions = options;
	
	// 메뉴레벨 2의 링크 클릭시 이벤트를 발생한다.
	$(this).find("li." +objOptions.level2LiCls + " > a").click(function(){
		//console.log("gnb height : " + mainObj.height());
		
		
		
		if(!$(this).hasClass(objOptions.leftOnClass))  // 해당 링크가 맞을 경우
		{
			$(this).addClass(objOptions.leftOnClass);
			$(this).siblings("ul").stop().slideDown(objOptions.slideDurations);
		}
		else
		{			
			var linkObj = $(this); 
			$(this).siblings("ul").stop().slideUp(objOptions.slideDurations, function(){
				linkObj.removeClass(objOptions.leftOnClass);
			});			
		}
		
		// 최상위 메뉴 (1레벨) 하위에 있는 메뉴에 호버링 하고 있더라도 밑줄을 그어야 한다.
		//if(!$(this).hasClass(objOptions.columnHoverClass) && $(this).hasClass(objOptions.level1LiCls)) 
		//	$(this).addClass(objOptions.columnHoverClass);	
	});	
	
	// 현재 메뉴일 경우 슬라이드 다운을 한다.
	$(this).find("li." +objOptions.level2LiCls + " > a." + objOptions.leftOnClass).siblings("ul").slideDown(objOptions.slideDurations);
	
};