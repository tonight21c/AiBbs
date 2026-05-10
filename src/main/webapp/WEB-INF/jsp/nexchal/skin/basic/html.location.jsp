<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<ul>
    <li><a class="home" href="<c:url value='/'/>">Home</a></li>
    <%-- CtrlrVwGroupFac.java 에서 locationMenuLst 생성 --%>
    <c:forEach items="${locationMenuLst}" var="locationMenu" varStatus="staus">
    	<li><a ${locationMenu.url == '/' ? '' : 'href="' += locationMenu.url += '"' } >${locationMenu.menuNm }</a></li>    
    </c:forEach>  
</ul>

