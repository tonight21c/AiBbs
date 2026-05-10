<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>


<div class="board_view" style="max-width:700px; width:100%;">	
	<c:import url="/form/place" charEncoding="utf-8">
		<c:param name="progrmFileNm">${progrm_file_nm }</c:param>
	</c:import>	
</div>



<jsp:include page="./EgovIdDplctCnfirm.jsp"/>

<script type="text/javaScript">
<!--
		
//-->
</script>