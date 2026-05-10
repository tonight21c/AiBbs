<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<script type="text/javascript">
// 데이터 검색 및 삭제 api 구현 해 놓은 javascript 코드

var ${param.dataSourceName} = {
		  api: {
		     readData : { // 검색 api의 메소드 값이 POST 일 경우, contentType 지정해야 함 아니할 시 데이터 전송 안됨
				url: '${param.readDataUrl}',
				method: 'POST',
				contentType : "application/x-www-form-urlencoded",
				withCredentials: true, //필수
				serializer(params) { // 값 전송 관련 주의 해야 함
					<c:if test="${param.copyToExcelDownloadFnc != '' and param.copyToExcelDownloadFnc != null}">
					if(${param.copyToExcelDownloadFnc}) // 엑셀 다운
					{
						${param.copyToExcelDownloadFnc}();
					}
					</c:if>
					${param.pageIndexName} = params.page;
					
					var currRowCount = 0;
					
					try
					{
						currRowCount = gridInstance.getRowCount();					
					}
					catch(e)
					{
						
					}
					
					let totalPageCount = gridInstance.getPaginationTotalCount();
					
					console.log("${param.pageIndexName} : " + ${param.pageIndexName});
					console.log("totalPageCount : " + totalPageCount);
					
					
					// 마지막 페이지에 모든 데이터 삭제 시 page 번호를 하나씩 줄여야 함.
					if(currRowCount == 0 && ${param.pageIndexName} > 1 && totalPageCount == ${param.pageIndexName}) 
						params.page = params.page - 1;
					
					
					var _csrf = null;
					//_csrf 변수 존재여부 확인
					if( $("#${param.searchFrmId}") || 
							!$("#${param.searchFrmId} > input[name='_csrf']:eq(0)"))
					{
						_csrf = $("input[name='_csrf']:eq(0)").val();	
					}					
					console.log("_csrf : "+ _csrf);
					console.log("params : " + $("#${param.searchFrmId}").serialize() + "&page=" + params.page + "&perPage=" + params.perPage + ( _csrf ? "&_csrf=" + _csrf : "" ));
					return $("#${param.searchFrmId}").serialize() + "&page=" + params.page + "&perPage=" + params.perPage + ( _csrf ? "&_csrf=" + _csrf : "" );
				}
		    },	    
		    deleteData : { // 삭제 api의 메소드 값이 POST 일 경우, contentType 지정해야 함 아니할 시 데이터 전송 안됨
				url: '${param.deleteDataUrl}',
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
//	 				return params;
					var _csrf = null
					//_csrf 변수 존재여부 확인
					if( $("#${param.searchFrmId}") || 
							!$("#${param.searchFrmId} > input[name='_csrf']:eq(0)"))
					{
						_csrf = $("input[name='_csrf']:eq(0)").val();	
					}			
					
					
					return ( queryStrAr.length > 0 ? queryStrAr.join("&") : queryStr) + ( _csrf ? "&_csrf=" + _csrf : "" );
//	 				throw e;
				}
		    }
		    <c:if test="${param.modifyDataUrl != ''}">
		    , modifyData : { // 삭제 api의 메소드 값이 POST 일 경우, contentType 지정해야 함 아니할 시 데이터 전송 안됨
				url: '${param.modifyDataUrl}',
				method: 'POST',
				contentType : "application/x-www-form-urlencoded"
		    }
		    </c:if>
		  }
		  
};



</script>
