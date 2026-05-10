/**
 * 
 */

$.fn.imgSliderBuilder = function(options) {

	let objOptions = options;
	let slickObj = null;
	
	let imgCnt = $(this).find("img").size();
	
	
	if(imgCnt > 0 )
	{	
		// 현재 열람중인 IMG 위치를 표시하는 객체 추가
		let idxDivObj = document.createElement("div");
		let idxPObj = document.createElement("p");
		$(idxPObj).attr("class", "al_c");
		
		$(idxPObj).html("<span id='" + options.curSlideIdxId +"' style='font-weight:bold'>1</span> / <span style='color:#a0a0a0;font-size:12pt'>" + imgCnt + "</span></p>");
		$(idxDivObj).append(idxPObj);
		
		
		$(this).append(idxDivObj);	
		$(this).append("<div id='" + options.bxPagerId + "'></div>");
		
		let imgIdx = 0;	
		
		
		
		// slick 객체 추가
		$(this).find("img").each(function(){
			let divObj = document.createElement("div");
			let linkObj = document.createElement("a");
			
			$(linkObj).attr("data-slide-index", imgIdx);
			$(linkObj).attr("href", "#;");
			
			imgIdx++;
			
			let imgObj = $(this).clone(true);
			
			$(linkObj).append(imgObj);
			$(divObj).append(linkObj);
			$("#"+ options.bxPagerId).append(divObj);
		});
		
		
		$(objOptions.innerBxSlider).bxSlider({
			mode: 'horizontal',
			adaptiveHeight: false,
			speed: 100,
			auto: false,
			controls: true,
			touchEnabled: false,
			pagerCustom: '#' + objOptions.bxPagerId,
			pager: true,
			nextText: '<span class="next-image"></span>',
			prevText: '<span class="prev-image"></span>',
			onSlideBefore: function(eventObj, oldIndex, newIndex) {
				// 슬릭 객체를 활용하여 다음 슬라이드로 이동할 시 썸네일 슬라이드를 이동시킨다.
				if (slickObj) slickObj.slick("slickGoTo", newIndex);
				$("#" + objOptions.curSlideIdxId).html(newIndex + 1);
			}
		});
		
		
		slickObj = $('#' + objOptions.bxPagerId).slick({
			dots: true,
			infinite: false,
			arrows: true,
			draggable: false,
			speed: 50,
			slidesToShow: 7,
			slidesToScroll: 7,
			responsive: [
				{
					breakpoint: 1023,
					settings: {
						slidesToShow: 6,
						slidesToScroll: 6,
					}
				}
				, {
					breakpoint: 800,
					settings: {
						slidesToShow: 4,
						slidesToScroll: 4,
					}
				}, {
					breakpoint: 450,
					settings: {
						slidesToShow: 3,
						slidesToScroll: 3,
					}
				}
			]
		});
		
		
		$(this).find(options.wrapClsForZoom).zoom({
			on: 'click', magnify: 1.8
			, onZoomIn: function() {
				console.log($(this));
				$(this).addClass("zoomin");
			}
			, onZoomOut: function() {
				console.log($(this));
				$(this).removeClass("zoomin");
			}
		});
	}

};