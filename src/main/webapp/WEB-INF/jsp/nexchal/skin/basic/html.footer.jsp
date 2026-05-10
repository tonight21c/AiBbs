<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<footer>
	<div class="footer">
		<div class="inner">
			<h1><a href="#LINK"><img src="${skinPath}images/logo_footer.png" alt="표준프레임워크 포털 eGovFrame"></a></h1>
	
			<div class="mid">
				<address>
					대표문의메일 : egovframesupport@gmail.com  |  대표전화 : 0000-0000 (000-0000-0000)<br>
					호환성확인 : 000-0000-0000  |  교육문의 : 000-0000-0000
				</address>
				<p class="copy">Copyright © 2021 Ministry Of The Interior And Safety. All Rights Reserved.
				&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
					<c:choose>
						<c:when test="${OLD_VERSION == 'Y' }"><a href="/goBackOlder.jsp">현재로 돌아가기</a></c:when>
						<c:otherwise><a href="/return.jsp" style="font-size:20pt;font-weight:bold;">이전으로 돌아가기</a></c:otherwise>
					</c:choose>
				</p>
			</div>
	
			<div class="right_col">
				<c:if test="${OLD_VERSION == 'Y' }">
					<a href="#LINK"><img src="${skinPath}images/banner01.png" alt="행정안전부"></a>
					<a href="#LINK"><img src="${skinPath}images/banner02.png" alt="NIA 한국지능정보사회진흥원"></a>
				</c:if>
			</div>
		</div>
	</div>
</footer>