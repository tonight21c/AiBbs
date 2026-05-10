<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ page import="nexchal.com.var.UrlConstant"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%
// 관리자 페이지 주소 세팅
request.setAttribute("adminIndexUrl", UrlConstant.ADMIN_INDEX);

%>

<div id="hd_login_msg">
	최고관리자 최고관리자님 로그인 중 <a href="/bbs/logout.php">로그아웃</a>
</div>

<header id="hd">
	<h1>대표홈페이지</h1>
	<div id="hd_top">
		<button type="button" id="btn_gnb" class="btn_gnb_close ">메뉴</button>
		<div id="logo">
			<a href="${adminIndexUrl}"><img src="<c:url value='/'/>skin/basic/img/logo.png" alt="대표홈페이지 관리자"></a>
		</div>

		<div id="tnb">
			<ul>
				<!-- 				<li class="tnb_li"><a href="" class="tnb_shop" target="_blank" title="쇼핑몰 바로가기">쇼핑몰 바로가기</a></li> -->
				<li class="tnb_li"><a href="<c:url value='/'/>" class="tnb_community" target="_blank" title="커뮤니티 바로가기">홈 바로가기</a></li>
				<!-- 				<li class="tnb_li"><a href="" class="tnb_service">부가서비스</a></li> -->
				<li class="tnb_li"><button type="button" class="tnb_mb_btn">
						관리자<span class="./img/btn_gnb.png">메뉴열기</span>
					</button>
					<ul class="tnb_mb_area">
						<li><a href="">관리자정보</a></li>
						<li id="tnb_logout"><a href="<c:url value='${logoutUrl}'/>">로그아웃</a></li>
					</ul></li>
			</ul>
		</div>
	</div>
	<jsp:include page="./html.admin.nav.jsp"></jsp:include>
	<script type="text/javascript">
	<!--
		jQuery(function($) {
			$(".tnb_mb_btn").click(function() {
				$(".tnb_mb_area").toggle();
			});
			
			$("#btn_gnb").click(function() {

	            var $this = $(this);

	            try {
	                if (!$this.hasClass("btn_gnb_open")) {
	                    set_cookie(menu_cookie_key, 1, 60 * 60 * 24 * 365);
	                } else {
	                    delete_cookie(menu_cookie_key);
	                }
	            } catch (err) {}

	            $("#container").toggleClass("container-small");
	            $("#gnb").toggleClass("gnb_small");
	            $this.toggleClass("btn_gnb_open");

	        });

	        $(".gnb_ul li .btn_op").click(function() {
	            $(this).parent().addClass("on").siblings().removeClass("on");
	        });

			
		});
	//-->
	</script>
	
	<script type="text/javascript">
	<!--
	$("document").ready(function() {			

		// 같은 url 일 경우 on addClass
		var pathname = location.pathname;
		
		$("nav#gnb a[href='"+pathname+"']").addClass("on");
		$("nav#gnb a[href='"+pathname+"']").closest("li.gnb_li").addClass("on");
		
		if($("nav#gnb a[href='"+pathname+"']").size() == 0)
		{
			$("nav#gnb a:eq(0)").closest("li.gnb_li").addClass("on");
		}
		
// 		console.log($("nav#gnb  a[href='"+pathname+"']")); 
		var admin_head_height = $("#hd_top").height() + $("#container_title").height() + 5;

		$("a[href^='#']").anchorScroll({
			scrollSpeed : 0, // scroll speed
			offsetTop : admin_head_height, // offset for fixed top bars (defaults to 0)
			onScroll : function() {
				// callback on scroll start
			},
			scrollEnd : function() {
				// callback on scroll end
			}
		});

		var hide_menu = false;
		var mouse_event = false;
		var oldX = oldY = 0;

		$(document).mousemove(function(e) {
			if (oldX == 0) {
				oldX = e.pageX;
				oldY = e.pageY;
			}

			if (oldX != e.pageX || oldY != e.pageY) {
				mouse_event = true;
			}
		});

		// 주메뉴
		var $gnb = $(".gnb_1dli > a");
		$gnb.mouseover(function() {
			if (mouse_event) {
				$(".gnb_1dli")
						.removeClass(
								"gnb_1dli_over gnb_1dli_over2 gnb_1dli_on");
				$(this)
						.parent()
						.addClass(
								"gnb_1dli_over gnb_1dli_on");
				menu_rearrange($(this).parent());
				hide_menu = false;
			}
		});

		$gnb.mouseout(function() {
			hide_menu = true;
		});

		$(".gnb_2dli").mouseover(function() {
			hide_menu = false;
		});

		$(".gnb_2dli").mouseout(function() {
			hide_menu = true;
		});

		$gnb.focusin(function() {
			$(".gnb_1dli").removeClass("gnb_1dli_over gnb_1dli_over2 gnb_1dli_on");
			$(this).parent().addClass("gnb_1dli_over gnb_1dli_on");
			menu_rearrange($(this).parent());
			hide_menu = false;
		});

		$gnb.focusout(function() {
			hide_menu = true;
		});

		$(".gnb_2da")
				.focusin(
						function() {
							$(".gnb_1dli")
									.removeClass(
											"gnb_1dli_over gnb_1dli_over2 gnb_1dli_on");
							var $gnb_li = $(this)
									.closest(".gnb_1dli")
									.addClass(
											"gnb_1dli_over gnb_1dli_on");
							menu_rearrange($(this).closest(
									".gnb_1dli"));
							hide_menu = false;
						});

		$(".gnb_2da").focusout(function() {
			hide_menu = true;
		});

		$('#gnb_1dul>li').bind('mouseleave', function() {
			submenu_hide();
		});

		$(document).bind('click focusin', function() {
			if (hide_menu) {
				submenu_hide();
			}
		});

		// 폰트 리사이즈 쿠키있으면 실행
		var font_resize_act = get_cookie("ck_font_resize_act");
		if (font_resize_act != "") {
			font_resize("container", font_resize_act);
		}
	});

	function submenu_hide() {
		$(".gnb_1dli").removeClass(
				"gnb_1dli_over gnb_1dli_over2 gnb_1dli_on");
		//$(window).trigger("resize");
	}

	function menu_rearrange(el) {
		var width = $("#gnb_1dul").width();
		var left = w1 = w2 = 0;
		var idx = $(".gnb_1dli").index(el);

		for (i = 0; i <= idx; i++) {
			w1 = $(".gnb_1dli:eq(" + i + ")").outerWidth();
			w2 = $(".gnb_2dli > a:eq(" + i + ")").outerWidth(true);

			if ((left + w2) > width) {
				el.removeClass("gnb_1dli_over").addClass("gnb_1dli_over2");
			}

			left += w1;
		}
	}
	//-->
	</script>
	
</header>