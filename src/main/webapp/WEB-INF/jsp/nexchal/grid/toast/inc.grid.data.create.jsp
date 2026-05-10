<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<script type="text/javascript">

var ${param.dataSourceName} =
{ // 삭제 api의 메소드 값이 POST 일 경우, contentType 지정해야 함 아니할 시 데이터 전송 안됨
		url: '${param.createDataUrl}',
		method: 'POST',
		contentType : "application/x-www-form-urlencoded",
		serializer(params) { // parameter 를 직렬화 해야 함!!! 
			var queryStr = "";
			var queryStrAr = new Array();
			var deletedRows = params.deletedRows;
			for(var i = 0 ; i < deletedRows.length; i++)
			{
				// 전송 데이터 정보를 한꺼번에 조합한다
				var uniqKeyId = i+1;
				if(crypto.randomUUID) uniqKeyId = crypto.randomUUID();
				
				<c:forEach var="keyField" items="${fn:split(param.keyFieldName,',')}" varStatus="idx">
				queryStrAr.push( "${param.uuidName}=" + uniqKeyId +  "&${keyField}_" + uniqKeyId + "=" + deletedRows[i].${keyField});
				</c:forEach>
			}
//				return params;
			var _csrf = null;
			//_csrf 변수 존재여부 확인
			if( $("#${param.searchFrmId}") || 
					!$("#${param.searchFrmId} > input[name='_csrf']:eq(0)"))
			{
				_csrf = $("input[name='_csrf']:eq(0)").val();	
			}			
			
			
			return ( queryStrAr.length > 0 ? queryStrAr.join("&") : queryStr) + ( _csrf ? "&_csrf=" + _csrf : "" );
//				throw e;
		}
    };
</script>
