<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<script type="text/javascript">
function ${param.gridExcelDownload}(fileName)
{
	var nDate = new Date();
	// 엑셀 다운로드 옵션
	const options = {
		includeHiddenColumns: false
		, excelCompatibilityMode: true
		, onlySelected: false
		, fileName: fileName + nDate.getMilliseconds() + ".xlsx"
	};	
	// 엑셀 다운로드 함수 메소드 호출
	${param.gridInstanceName}.export('xlsx', options);	
}	
</script>