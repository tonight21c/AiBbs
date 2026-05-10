<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://www.springframework.org/security/tags" prefix="sec" %>
<script type="text/javascript">
	/**
	* 자
	*/
	var ${param.functionSignature}Called = false;
	
	var ${param.interfaceName} = null;
	
	function ${param.functionSignature}(obj)
	{
		if(!${param.interfaceName}) // null 일 경우 초기화 한다. 
			${param.interfaceName} = new DialogToastGridCtrlInterface('${param.ctlrWithColumnRelations}', '${param.tokenizer}', '${param.innerTokenizer}');
		
		console.log(${param.interfaceName});
		// 그리드 인터페이스 객체가 초기화 되지 않거나 rowKeyUpdate 메소드가 정의되지 않다면 되돌아 간다.		
		if( !${param.interfaceName}) return;
		
		openDialog('${param.popupDialogId}');// 대화상자 일단 오픈				
		
		if(${param.functionSignature}Called) return; //자원소모를 최소화하기 위해 한번 연 팝업은 다시한번 ajax 호출할 필요 없음
		
		console.log("${param.functionSignature} First called");
		
		$.ajax({
			url: "<c:url value='${param.pageUrl}'/>",
			method : "post",
			dataType : "html",
			data : "popupDialogId=${param.popupDialogId}&interfaceName=${param.interfaceName}" ,
			error: function()
			{
				alert("실패했습니다.\n관리자에게 문의 바랍니다.");				
			},
			success : function(data)
			{
				${param.functionSignature}Called = true;				
				$("#" + "${param.popupDialogId}").html(data);
			}
		});
	}

</script>

<dialog id="${param.popupDialogId}" style="width:${param.width};min-height:${param.minHeight };">
	<div style="width:400px;height:500px;margin:auto;" >
		<div style="margin: 20px auto;" class="tui-grid-layer-state-loading"></div>
	</div>
</dialog>