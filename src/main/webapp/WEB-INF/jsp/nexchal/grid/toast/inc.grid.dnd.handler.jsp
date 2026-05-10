<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<script type="text/javaScript">

function compareRowKey(a, b) 
{
	console.log(a.rowKey - b.rowKey);
	return a.rowKey - b.rowKey;
}


/**
 * 메뉴의 순서를 조정한다.(자동 조정)
 */
function ${dndHandlerFunc}(event)
{
	console.log(event);	
	try
	{
		var appended = event.appended;
		
		if(appended) appendedHandler(event);
		else insertedHandler(event);		
	}
	catch(e)
	{
		console.log("err : " , e);
	}
}

/**
 * 같은 항렬에 속한 행들의 순서를 지정한다.
 */
function insertedHandler(event)
{
	// rowKey 를 가져온다.
	var rowKey = event.rowKey;
	// rowKey 를 활용하여 row json 을 가져온다.
	var rowData = event.instance.getRow(rowKey);
	
	var ${upperKeyFieldName} = rowData.${upperKeyFieldName};
	
	var sameUpperRows = event.instance.findRows({
	    "${upperKeyFieldName}" : ${upperKeyFieldName}
	});	
	
	for(var i = 0; i < sameUpperRows.length; i++)
	{
		var innerRow = sameUpperRows[i];
		//console.log(i + " : " +  innerRow.menuNm);
		event.instance.setValue(innerRow.rowKey, "${ordrFieldName}", (i+1) + "", false);
	}	
}

/**
 * 어느행에 투입 될 경우 호출된다.
 * 이경우 가장 뒷 순서로 밀린다.
 */
function appendedHandler(event)
{
	
}
</script>