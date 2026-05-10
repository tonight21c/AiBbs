<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<script type="text/javascript">
// 데이터 검색 및 삭제 api 구현 해 놓은 javascript 코드
var ${param.dataSourceName} = {
	api: {
		readData: {
			method: 'POST'
			<c:choose>			
				<c:when test="${param.getDataUrl != null && param.getDataUrl != ''}">
					,url : '${param.getDataUrl}'
				</c:when>
				<c:otherwise>
					,url : '/dummyData.do'
					, initialRequest: true
				</c:otherwise>
			</c:choose>
		},		
		modifyData  : { // 검색 api의 메소드 값이 POST 일 경우, contentType 지정해야 함 아니할 시 데이터 전송 안됨
			url: '${param.createDataUrl}'
			, method: 'POST'
			, contentType : "application/x-www-form-urlencoded"
			, dataType : "html"
			, checkedOnly : true
		}
	}
	,withCredentials: true
};
</script>
