<!DOCTYPE html>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<% response.setStatus(403); %>
<html lang="ko">
<head>
<title>에러발생</title>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8" />
<meta http-equiv="X-UA-Compatible" content="IE=edge" />
	
<script type="text/javascript">
function fncGoAfterErrorPage(){
    history.back(-2);
}
</script>
	
</head>

<body class="login">
	<div class="login-wrap">
		<div class="ct-login-800">
			<div class="login-content">
				
				<div class="error-page">						
					<div class="ad-logo">
						<h1>BB AI</h1>
						<div class="back-title">Error</div>
						<h3>찾으시려는 웹페이지 주소가 잘못 입력되었거나<br>페이지가 삭제되어 <strong>페이지를 표시할 수 없습니다.</strong></h3>							
						<p>찾으시려는 페이지의 주소가 잘못 입력되었거나, 페이지의 변경 혹은 삭제로 인해 현재 사용하실 수 없습니다. 페이지의 주소가 정확한지 다시 한번 확인해주시길 부탁드립니다. 계속해서 해당 페이지가 보이신다면 관리자에게 문의해 주시기 바랍니다. 이용에 불편을 드려 대단히 죄송합니다. </p>
					</div>
					
					<div class="page-error-btn">
						<a href="/main">홈으로 이동</a>
						<a href="#" onclick="javascript:fncGoAfterErrorPage();">이전 페이지</a>
					</div>					
				</div>

			</div>
		</div>
	</div>
</body>
</html>