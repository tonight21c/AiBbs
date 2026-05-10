<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<script type="text/javascript">


function addSearchBtn(cellData)
{	
	let value = cellData.value;
	if(value == null) value = '';
	return "<input type='button' value='조회' />" + value;
}

function replaceSelectBtn(cellData)
{	
	return "<input type='button' value='선택' />";
}

function replaceSearchBtn(cellData)
{	
	return "<input type='button' value='찾기' />" ;
}

function replaceRegisterBtn(cellData)
{	
	return "<input type='button' value='등록' />" ;
}

function replaceApproveBtn(cellData)
{	
	let value = cellData.value;
	// 승인과 관련한 코드값이 있으면 일일이 추가해야 할 것
	if(value == "P") return "";
	return "<input type='button' value='승인' />" ;
}

function replaceInitBtn(cellData)
{	
	return "<input type='button' value='초기화' />" ;
}

function replaceHyperLink(cellData)
{	
	let value = cellData.value;
	if(value == null) value = '';
	return "<a style='cursor:pointer;text-decoration:underline;'>" + value + "</a>";
}

function replacePointerCursorLink(cellData)
{	
	let value = cellData.value;
	if(value == null) value = '';
	return "<a style='cursor:pointer;'>" + value + "</a>";
}

function stripHtmlTags(cellData)
{	
	let value = cellData.value;
	if(!value) return "";
	
	return value.replace(/<[^>]*>/g, '');
}

function replaceHtmlEditorCallBtn(cellData)
{	
	return "<input type='button' value='편집' />" ;
}
	

</script>