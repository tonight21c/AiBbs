<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ page import="nexchal.com.code.CodeService"%>
<%@ page import="egovframework.com.props.BizinfoPropertyService"%>
<%@ page import="nexchal.com.dao.NcAbstractDAO"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%	
	NcAbstractDAO dao =  BizinfoPropertyService.getInstance().getDao(request);
	CodeService codeService = new CodeService(request, dao);
%>
<c:set var="codeService" value="<%=codeService %>" scope="request" />
