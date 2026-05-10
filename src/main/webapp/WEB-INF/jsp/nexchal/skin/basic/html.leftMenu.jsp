<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ include file="./init.sub.page.menu.tag.jsp" %>

<div class="nav">	
	<div class="inner">
		${leftMenuStr }
	</div>
</div>

<script type="text/javascript">
$(".nav .inner").leftMenu(
{
	mouseOutDelay : 200 // ms로 지정해야 할 것
	, leftOnClass : "cur"
	, columnHoverClass : "column-on"
	, level2LiCls : "left-ul-li-2"
	, slideDurations : 200
});
</script>