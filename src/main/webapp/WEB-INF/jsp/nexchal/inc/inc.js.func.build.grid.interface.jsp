<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<script type="text/javascript">
	
	function buildGridInterface(gridInstance , columnNames, interfaceName, pageUrl, popupDialogId)
	{
		return new DialogToastGridInterface(
			gridInstance
			, columnNames
			, interfaceName
			, pageUrl
			, popupDialogId
		);
	}
	
</script>