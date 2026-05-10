<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<script type="text/javascript">

    function fn_egov_downFile(atchFileId, fileSn){
        window.open("<c:url value='/cmm/fms/FileDown.do?atchFileId="+atchFileId+"&fileSn="+fileSn+"'/>");
    }   
    
    
    function fn_egov_deleteFile(thisObj, atchFileId, fileSn, rowCls) {
    	
    	if(!confirm('<spring:message code="common.delete.msg"/>')) return;
    		
        $.ajax({
        	url : "<c:url value='/cmm/fms/ajaxDeleteFileInfs.do' />"
        	, type : "POST"
        	, data : "atchFileId=" + atchFileId + "&fileSn=" + fileSn        	
        	, dataType : "json"
        	, success : function(json) {
        		try
        		{
        			alert('<spring:message code="success.common.delete"/>');
        			$(thisObj).closest("."+rowCls).remove();        				
        		}
        		catch(e)
        		{
        			console.log(e);
        		}				
			}
        	, error : function(err) {
					alert('<spring:message code="fail.common.msg" />');
					console.log("err:", err);
			}
        })
    }

</script>