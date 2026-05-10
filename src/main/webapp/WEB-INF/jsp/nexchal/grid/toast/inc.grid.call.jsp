<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>

<script type="text/javascript">
	var ${param.gridInstanceName} = null;
	
	<c:if test="${initPageIndex == 'true'}">
	var ${param.pageIndexName} = 1;
	</c:if>

	<c:if test="${param.initCallYn == 'Y'}">
		$("document").ready(function() {
			${param.initMehtodName}();		
		});
	</c:if>
</script>
<script type="text/javascript">
function ${param.initMehtodName}() 
{
	if(!${param.gridInstanceName})
	{
		${param.gridInstanceName} = new Grid({
			el : document.getElementById('${param.gridDivId}') // Container element
			, scrollX : ${param.scrollX != '' && param.scrollX != null ? param.scrollX : 'false'}			
			, scrollY : ${param.scrollY != '' && param.scrollY != null ? param.scrollY : 'false'}			
// 			, header: {		    
// 				height: 80,
// 		        complexColumns: [
// 		          {	
// 		        	header: 'URL',
// 		            name: 'mergeColumn1',
// 		            childNames: ['url', 'progrmFileNm']
// 		          }
// 		        ]
// 		      }
			<c:if test="${param.treeYn == 'true' and param.appendRowFunc != ''}">
			, contextMenu:  ({ rowKey, columnName }) => (				 
			    [
			      [
			        {
			          name: 'appendRowData',
			          label: '추가',
			          action: function(){
			        	  ${param.appendRowFunc}(rowKey, columnName);
			          },
			          classNames: ['my']
			        }
			      ]
			    ]
			  )
			</c:if>
			<c:if test="${param.minBodyHeight != null}">
			, minBodyHeight : ${param.minBodyHeight}
			</c:if>
			<c:if test="${param.bodyHeight != null}">
				, bodyHeight : ${param.bodyHeight}
			</c:if>
			<c:if test="${param.usePageOptions == 'true'}">
			, pageOptions : {
				useClient : ${param.useClient != '' && param.useClient != null ? param.useClient : 'false'},
				perPage : 10
			}
			</c:if>
			<c:if test="${param.useCheckbox == 'true'}">
			, rowHeaders : [			
				{
					type : 'checkbox',
					header : ''
				}			
			]
			</c:if>
			<c:if test="${param.draggable == 'true'}">
			, draggable: true
			</c:if>		      
			<c:if test="${param.treeYn == 'true'}">
			, treeColumnOptions : 
			{
		        name: '${param.treeColumnName}',
		        useCascadingCheckbox: true
		    }
			</c:if>			 
			<c:if test="${param.dataSourceName != null && param.dataSourceName != ''}">
			, data : ${param.dataSourceName}
			</c:if>
			, columns : ${param.columnsVarName}
		});

		<c:if test="${param.showDetailFuncNm != null && param.showDetailFuncNm != ''}">		
		${param.gridInstanceName}.on("click", function(event) {
			${param.showDetailFuncNm}(event);
		});
		</c:if>
		
		<c:if test="${param.simpleClickHndlr != null && param.simpleClickHndlr != ''}">		
		${param.gridInstanceName}.on("click", function(event) {
			${param.simpleClickHndlr}(event);
		});
		</c:if>
		
		<c:if test="${param.saveCallbackFunc != null or param.saveCallbackFunc != ''}">		
		${param.gridInstanceName}.on("successResponse", function(event) {			
			<%-- 불러올 시 dummy 데이터의 result 값이 false 이어야 한다.(주의) --%>
			<%--alert("저장되었습니다."); --%>
			<%--${param.gridInstanceName}.request("readData"); --%>
			${param.saveCallbackFunc}(event);
			
			if(!event.xhr.response) return;
			try
			{
				var responseData = JSON.parse(event.xhr.response);	
				if(responseData.crud == "D") event.instance.reloadData();
				//if(responseData.crud == "R") setTotalPageCount(event.instance);
			}
			catch(e)
			{
			//	alert("오류가 발생했습니다.\n관리자에게 문의하시기 바랍니다.(내선번호 : 6565)");
			}
		});		
		</c:if>	
		<c:if test="${param.draggable == 'true' and param.dndHandlerFunc != ''}">
		${param.gridInstanceName}.on("drop", function(event) {	
			//console.log(event);
			${param.dndHandlerFunc}(event);
		});
		</c:if>
		
		<%-- --%>
		<c:if test="${param.gridDblClickHandler != '' and param.gridDblClickHandler != null}">
		${param.gridInstanceName}.on("dblclick", function(event) {			
			${param.gridDblClickHandler}(event);
		});
		</c:if>
		
		<c:if test="${param.afterCellChnagedFunc != '' and param.afterCellChnagedFunc != null}">
		${param.gridInstanceName}.on("afterChange", function(event) {			
			${param.afterCellChnagedFunc}(event);
		});
		</c:if>
		
		
	}
	else
	{
		${param.gridInstanceName}.clear();
	}
}
</script>