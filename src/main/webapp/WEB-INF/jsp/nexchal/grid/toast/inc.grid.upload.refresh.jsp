<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<script type="text/javascript">
function ${param.uploadFormName}UploadRefresh(data)
{
	//${param.gridInstanceName}.clear();
	
	//console.log("${param.gridInstanceName}");
	
	if(data.${param.uploadFormName})
	{
		for(var i = 0 ; i < data.${param.uploadFormName}.length; i++)
		{	
			//무조건 순환 반복하여 밀어 넣어야 함 그렇지 않으면 반영이 안됨
			${param.gridInstanceName}.appendRow(data.${param.uploadFormName}[i]);
		}		
	}			
	${param.gridInstanceName}.checkAll();
}
</script>
