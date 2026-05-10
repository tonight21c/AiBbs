<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<%--
	로그인 하지 않을 시 수행하는 기능을 담는다.
 --%>
<div id="formUserUpdateDiv">
	<div class="P_LOGIN">
		<div class="loginbox">
			
			<c:import url="/form/place" charEncoding="utf-8">
				<c:param name="progrmFileNm">${progrm_file_nm }</c:param>
			</c:import>
			
		</div>
		<div style="height: 100px;"></div>
	</div>
</div>


<jsp:include page="./EgovIdDplctCnfirm.jsp"/>