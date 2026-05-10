

/* vertical tab */
$(function() {
	$('ul.tab li').click(function() {
		var activeTab = $(this).attr('data-tab');
		$('ul.tab li').removeClass('current');
		$('.tabcontent').removeClass('current');
		$(this).addClass('current');
		$('#' + activeTab).addClass('current');
	})
});


/* 메인 new sticker */
$(function(){
	$('#ticker').tickerme();
});


/* 모바일 게시판 변형 */
$(function() {
	$('.mobile-board-wrap .mbw-show-btn').hide();
	$('.mobile-board-wrap .mbw-btn').click(function() {	
		$('.tbl_basic colgroup col:nth-child(1)').addClass('show-div01');
		$('.tbl_basic colgroup col:nth-child(2)').addClass('show-div02');
		$('.tbl_basic colgroup col:nth-child(3)').addClass('show-div03');
		$('.tbl_basic colgroup col:nth-child(4)').addClass('show-div04');
		$('div.table-wrap').addClass('over-auto');
		$('table.tbl_basic').addClass('wd1000');
		$('table.tbl_basic td:nth-child(1), table.tbl_basic th:nth-child(1), table.tbl_basic td:nth-child(3), table.tbl_basic th:nth-child(3), table.tbl_basic td:nth-child(4), table.tbl_basic th:nth-child(4)').show();
		$('.mobile-board-wrap .mbw-btn').hide();
		$('.mobile-board-wrap .mbw-show-btn').show();
	})
	$('.mobile-board-wrap .mbw-show-btn').click(function() {	
		$('.tbl_basic colgroup col:nth-child(1)').removeClass('show-div01');
		$('.tbl_basic colgroup col:nth-child(2)').removeClass('show-div02');
		$('.tbl_basic colgroup col:nth-child(3)').removeClass('show-div03');
		$('.tbl_basic colgroup col:nth-child(4)').removeClass('show-div04');
		$('table.tbl_basic td:nth-child(1), table.tbl_basic th:nth-child(1), table.tbl_basic td:nth-child(3), table.tbl_basic th:nth-child(3), table.tbl_basic td:nth-child(4), table.tbl_basic th:nth-child(4)').hide();
		$('div.table-wrap').removeClass('over-auto');
		$('table.tbl_basic').removeClass('wd1000');
		$('.m-hide').hide();
		$('.mobile-board-wrap .mbw-show-btn').hide();
		$('.mobile-board-wrap .mbw-btn').show();
	})
});


/* main 레이어팝업 */
$(function() {
	$('.main-layer-popup').hide();
	$('.main-notice-pop').click(function() {
		$('.main-layer-popup').show();
	})
	$('.close-layer-popup').click(function() {
		$('.main-layer-popup').hide();
	})
});


$(document).ready(function() {
	$(".mobile-menu").click(function(){
		$(".menu-bg").show();
		$(".menu-area").addClass("slider");
		$("html").addClass("f-over");
	});
	$(".menu-bg, .slider-close").click(function(){
		$(".menu-bg").hide();
		$(".menu-area").removeClass("slider");
		$("html").removeClass("f-over");
	});
});

/* combo box 색상변경 */
$(function() {
	$("#combo-color").change(function() {
 		$("#combo-color").css("background-color", $(this).val())
		$("#combo-color").css("color", "#ffffff")
 	})
})


/* color picker */
$(function() {
	$('.color-picker-layer').hide();
	$('.color-picker').click(function() {
		$('.color-picker-layer').show();
		$('.color-picker').addClass('active');
	})
	$('.color-picker-close').click(function() {
		$('.color-picker-layer').hide();
		$('.color-picker').removeClass('active');
	})
});


$(document).ready(function() {	
	$(".stat-list ul li > a").on("click", function() {
		if ($(this).hasClass("active")) {
			$(this).removeClass("active");
			$(this).siblings(".stat-content").slideUp(200);			  
		} else {			
			$(".stat-list ul li > a").removeClass("active");
			$(this).addClass("active");
			$(".stat-content").slideUp(200);
			$(this).siblings(".stat-content").slideDown(200);
		}
	});
});


/* 전자교육수첩 */
$(document).ready(function() {	
	// header 메뉴 클릭 시 아이콘 이벤트 및 슬라이드 생성
	$('.header-menu').on('click', function() {
		$('.slide-wrap').fadeIn(50);
		$('.slide-bg').fadeIn(50);
		$('.slide-wrap .slide-menu').css('right', '0');
		if ($('.header-menu').hasClass('active')) {
			$(this).hide();
		} else {
			$(this).show();
		}
	});
	$('.slide-wrap .slide-menu .close-panel, .slide-bg').on('click', function() {
		$('.slide-wrap').fadeOut();
		$('.slide-wrap .slide-menu').css('right', '-100%');
	});

	// slider 신체계측 레이어 이벤트
	$('.profile').on('click', function() {
		$('.body-measure').show();
	});
	$('.modal-close').on('click', function() {
		$('.body-measure').hide();
	});

	// menu control 
	var subList = $(".left-menu ul li a"); 
	subList.click(function(){
		$(".left-menu ul li a").removeClass("active"); 
		$(this).addClass("active");
	})

	$(".lnbmenu ul li > a").on("click", function() {
		if ($(this).hasClass("active")) {
			$(this).removeClass("active");
			$(this).siblings(".lnb-content").slideUp(200);			  
		} else {			
			$(".lnbmenu ul li > a").removeClass("active");
			$(this).addClass("active");
			$(".lnb-content").slideUp(200);
			$(this).siblings(".lnb-content").slideDown(200);
		}
	});
});
// left flag
function fn_lnbMenu(flag) {
	$("[id^='lnbContent']").attr('style', "display:none;");
	$("#lnbContent"+flag).show();
	$(".right-content").show();
}