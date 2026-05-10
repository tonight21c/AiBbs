<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<%-- place.form.simply.jsp 파일 확인할 것 --%>
<c:import url="/form/place" charEncoding="utf-8">
	<c:param name="progrmFileNm">${progrm_file_nm}</c:param>
</c:import>