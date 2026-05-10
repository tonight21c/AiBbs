<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<script type="text/javascript">
/* ********************************************************
 * 조회 처리 함수
 ******************************************************** */
function ${param.queryDataBtnFunc}(obj) 
{
	${param.gridInstanceName}.readData(1, ${param.dataSourceName}, true);
	return false;
}
</script>