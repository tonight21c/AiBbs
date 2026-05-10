<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>



<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%-- 메뉴서비스 초기화 작업 --%>

<%@ include file="./init.gnb.tag.str.jsp"%>

<nav>
	<div class="gnb-line"></div>
	<div style="position:relative">
		<div class="gnb">
			<div class="gnb-wrap">			
				<div class="ul-wrap">
					<%=gnbTagStr%><%--init.gnb.tag.str.jsp 에 정의되어 있는 변수 활용 --%>					
				</div>
			</div>			
		</div>		
	</div>
</nav>
<script type="text/javascript">
	// gnb jquery 모듈화
	$("#header nav .gnb").headerGnb(
	{
		mouseOutDelay : 200 // ms로 지정해야 할 것
		, gnbHoverClass : "on"
		, columnHoverClass : "column-on"
		, level1LiCls : "gnb-ul-li-1"
		, level2UlCls : "gnb-ul-1"
		, slideDurations : 200
	});
</script>


