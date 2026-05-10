<%@ page language="java" contentType="application/javascript; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true" buffer="100kb"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ page import="nexchal.com.context.BeanFinder"%>
<%@ page import="egovframework.com.cmm.util.EgovWildcardReloadableResourceBundleMessageSource"%>
<%@ page import="org.springframework.core.io.support.PathMatchingResourcePatternResolver"%>
<%	
response.setHeader("Cache-Control", "public, max-age=3600, immutable");
EgovWildcardReloadableResourceBundleMessageSource messageSource =  (EgovWildcardReloadableResourceBundleMessageSource)BeanFinder.getBean(request, "messageSource");
%><c:set var="customMessageCodes" value="<%=messageSource.getAllCodes()%>" />
var customMessages = {}; var customMessage = null;
<c:forEach var="messageCode" items="${customMessageCodes}" varStatus="varStatus"><c:catch var="e"> customMessage = '<spring:message code="${messageCode}" htmlEscape="true" />';</c:catch><c:choose> <c:when test="${empty e}"> customMessages.<c:out value="${fn:replace(messageCode, '.', '_')}"/> = '<spring:message code="${messageCode}" htmlEscape="true" />';</c:when><c:otherwise>';</c:otherwise></c:choose>delete customMessage;</c:forEach>