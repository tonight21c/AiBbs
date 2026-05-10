<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<script type="text/javascript">
// 데이터 검색 및 삭제 api 구현 해 놓은 javascript 코드

var ${param.dataSourceName} = new ToastGridPaginationReadData(
		'<c:url value="${param.readDataUrl}"/>'
		, '${param.searchFrmId}'
		, ${param.copyToExcelDownloadFnc}
	);

</script>