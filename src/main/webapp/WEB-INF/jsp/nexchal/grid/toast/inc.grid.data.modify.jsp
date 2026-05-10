<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<script type="text/javascript">
var ${param.dataSourceName} =
{ // 삭제 api의 메소드 값이 POST 일 경우, contentType 지정해야 함 아니할 시 데이터 전송 안됨
	url: '${param.modifyDataUrl}',
	method: 'POST',
	contentType : "application/x-www-form-urlencoded"
};
</script>