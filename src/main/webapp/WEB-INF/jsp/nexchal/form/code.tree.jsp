<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<jsp:include page="../action/initCodeService.jsp"/> 
<script type="text/javascript">
	var codeTreeLst = ${codeService.codeTree(url) };
	//console.log(codeTreeLst);
</script>