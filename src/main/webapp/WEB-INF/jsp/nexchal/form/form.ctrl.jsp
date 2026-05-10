<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>

<jsp:include page="../action/initCodeService.jsp"/> 
<%
// 	System.out.println("form.ctrl.jsp opened");
%>

<c:set var="upperColumnNameIsNull" value="${param.upper_column_name == null || param.upper_column_name == '' }" />
<c:set var="ctrlName" value="${param.name }" />
<c:set var="ctrlUpperColumnName" value="${param.upper_column_name}" />
<c:if test="${param.uuid != null && param.uuid != '' }">
	<c:set var="ctrlName" value="${param.name }_${param.uuid }" />
</c:if>

<c:if test="${!upperColumnNameIsNull && param.uuid != null && param.uuid != '' }">
	<c:set var="ctrlUpperColumnName" value="${param.upper_column_name}_${param.uuid }" />
</c:if>

<c:if test="${param.div_wrap_yn == 'Y' }">
	<div class="f_${param.field_typ }">
</c:if>

<c:choose>
	<c:when test="${param.field_typ == 'textarea' }"> <%-- textarea 일 경우 --%>
		<textarea type="${param.field_typ }" name="${ctrlName}" id="${ctrlName}" title="${param.title}" 
			placeholder="${param.title} 입력" ${param.req_yn == 'Y' ? ' required ' : '' } 
			${!upperColumnNameIsNull ? 'upper_column_name="' += ctrlUpperColumnName += '" disabled ' : '' }
			${param.upper_column_value != '' ? 'upper_column_value="' += param.upper_column_value += '" ' : '' } class="${param.ctrl_class }">${param.value }</textarea>
	</c:when>
	<c:when test="${param.field_typ == 'checkbox' || param.field_typ == 'radio' }">
		<c:forEach items="${codeService.codeList(param.code_id)}" var="code">
			<input type="${param.field_typ}" name="${ctrlName}" id="${ctrlName}${code.code }" ${code.code == param.value ? ' checked ' :'' } 
			value="${code.code }" title="${param.title }" ${param.req_yn == 'Y' and param.field_typ == 'radio' ? ' required ' : '' } code_id="${param.code_id }"
			${!upperColumnNameIsNull ? 'upper_column_name="' += ctrlUpperColumnName += '" disabled ' : '' }  
			${param.min_check ? 'min_check="' += param.min_check += '" ' : ( param.req_yn == 'Y' and param.field_typ == 'checkbox' ? ' min_check="1" ' : ''  ) }
			${ param.req_yn == 'Y' and param.max_check > 0 ? 'max_check="' += param.max_check += '" ' : '' } /> <label for="${ctrlName}${code.code }">${code.code_nm}</label>
		</c:forEach>
	</c:when>
	
	
	<c:when test="${param.field_typ == 'select'  }">
		<select id="${ctrlName}" name="${ctrlName}" title="${param.title}" ${param.req_yn == 'Y' ? ' required ' : '' }		 
		${!upperColumnNameIsNull ? 'upper_column_name="' += ctrlUpperColumnName += '" ' : '' } code_id="${param.code_id }" class="${param.ctrl_class }">
			<option value="">-- ${param.title} 선택 --</option>
			<c:if test="${upperColumnNameIsNull}">
				<c:forEach items="${codeService.codeList(param.code_id)}" var="code">
					<option value="${code.code }" ${code.code == param.value ? 'selected' :'' }>${code.code_nm}</option> 
				</c:forEach>
			</c:if>	
		</select>
	</c:when>
	
	
	<c:when test="${param.field_typ == 'editor' }"> <%-- textarea 일 경우 --%>
		<textarea name="${ctrlName}" id="${ctrlName}"  title="${param.title}" class="${param.ctrl_class }" style="height:300px;width:100%;">${param.value}</textarea>		
	</c:when>
	
	
	<c:when test="${param.field_typ == 'hidden'  }">
		<input type="hidden" name="${ctrlName }" id="${ctrlName}" value="${param.value }" />
	</c:when>
	<c:when test="${param.field_typ == 'view'  }">
		<input type="${param.field_typ }" name="${ctrlName}" 
			id="${ctrlName}" value="${( param.value != null and param.value != '') ? param.value : param.default_value }" class="${param.ctrl_class }" readonly />
		
	</c:when>
	
	<%-- 일자 입력할 시!! --%>
	<c:when test="${param.field_typ == 'datetime-local'  }">
	
		<c:set var="ctrlNameAr" value="${ctrlName}" />
		<c:set var="paramValueAr" value="${param.value}" />
	
		<%-- 첫 번째 변수: FROM 과 TO 사이 --%>
		<c:if test="${fn:indexOf(ctrlName, 'FROM') != -1 and fn:indexOf(ctrlName, 'TO') != -1}">
			
			<!-- 첫 번째 변수: FROM가 이후 -->
			<c:set var="fromVar" value="${fn:substring(ctrlName, fn:indexOf(ctrlName, 'FROM') + 4, fn:indexOf(ctrlName, 'TO')) }" />
			<!-- 두 번째 변수: TO 이후 -->
			<c:set var="toVar" value="${fn:substringAfter(ctrlName, 'TO')}" />
			
			<c:set var="ctrlName" value="${fromVar},${toVar}" />			
		</c:if>
		
		<%-- ~ 가 포함되어 있다면 --%>
		<c:if test="${fn:indexOf(param.value, '~') != -1 }">
			
			<!-- 첫 번째 변수: ~이전 이후 -->
			<c:set var="fromValue" value="${fn:substring(param.value, 0, fn:indexOf(param.value, '~') ) }" />
			<!-- 두 번째 변수: ~ 이후 -->
			<c:set var="toValue" value="${fn:substringAfter(param.value, '~')}" />
			
			<c:set var="paramValueAr" value="${fromValue},${toValue}" />			
		</c:if>
		
		
		
		<c:set var="ctrlNameAr" value="${fn:split(ctrlName,',')}" />
		<c:set var="paramValueAr" value="${fn:split(paramValueAr,',')}" />
		
		<c:forEach var="ctrlNameArEl" items="${ctrlNameAr}" varStatus="varStatus">
			
			<c:if test="${varStatus.index > 0 }"> ~ </c:if>			
		
			<input type="${param.field_typ }" ${param.pattern != '' ? "pattern='" += param.pattern += "'" : ""} name="${ctrlNameArEl}" 
			id="${ctrlNameArEl}" title="${param.title}" placeholder="${param.title} 입력" ${param.req_yn == 'Y' ? 'required' : '' }			
			${!upperColumnNameIsNull ? 'upper_column_name="' += ctrlUpperColumnName += '" disabled ' : '' }
			${param.upper_column_value != '' ? 'upper_column_value="' += param.upper_column_value += '" ' : '' }
			value="${paramValueAr[varStatus.index]}" class="${param.ctrl_class }" />
		</c:forEach>		
	</c:when>
	
	<c:when test="${param.field_typ == 'searchBtnAdded'  }">		
		
		<span class="${param.ctrl_class }">
					 
			<input type="text" name="${ctrlName}View" id="${ctrlName}View" title="${param.title}" placeholder="${param.title} 검색" ${param.req_yn == 'Y' ? 'required' : '' }			
			value="${( param.value != null and param.value != '') ? param.value : param.default_value }" readonly disabled  />
			
			<input id="${ctrlName}" name="${ctrlName}" type="hidden" value="${param.value }" ${param.req_yn == 'Y' ? 'required' : '' } />
			
			<c:if test="${param.tb_meta_url_btn_m_sq != null}">
				<c:import url="/btn/place/simply">
					<c:param name="tbMetaUrlBtnMSq">${param.tb_meta_url_btn_m_sq}</c:param>
				</c:import>
			</c:if>			
		</span> <span class="f_txt_inner ml15">(${param.title } 검색)</span>
	</c:when>
	
	<c:when test="${param.field_typ == 'file'  }">
		<input type="${param.field_typ }" ${param.pattern != '' ? "pattern='" += param.pattern += "'" : ""} name="${ctrlName}" 
			id="${ctrlName}" title="${param.title}" placeholder="${param.title} 입력" ${param.req_yn == 'Y' ? 'required' : '' }			
			${!upperColumnNameIsNull ? 'upper_column_name="' += ctrlUpperColumnName += '" disabled ' : '' }
			${param.upper_column_value != '' ? 'upper_column_value="' += param.upper_column_value += '" ' : '' }
			value="${( param.value != null and param.value != '') ? param.value : param.default_value }" class="${param.ctrl_class }" 
			${bbsInfo.bbsMasterOptnVO.useFileContentYn == 'Y' ? '' : 'multiple'} />
		<c:if test="${bbsInfo.bbsMasterOptnVO.useFileContentYn == 'Y'}">
			<input type="text" value="" placeholder="${param.title} 설명 입력" name="${ctrlName}Cn" id="${ctrlName}Cn"  />
			<button type="button" class="btn bold" onclick="${addFileAndCnToAreaFunc}('${ctrlName}', '${ctrlName}Cn', ${dndFileObjNamePre}${ctrlName});">+</button>
		</c:if>		
		
	</c:when>
	
	<c:otherwise>
		<input type="${param.field_typ }" ${param.pattern != '' ? "pattern='" += param.pattern += "'" : ""} name="${ctrlName}" 
			id="${ctrlName}" title="${param.title}" placeholder="${param.title} 입력" ${param.req_yn == 'Y' ? 'required' : '' }			
			${!upperColumnNameIsNull ? 'upper_column_name="' += ctrlUpperColumnName += '" disabled ' : '' }
			${param.upper_column_value != '' ? 'upper_column_value="' += param.upper_column_value += '" ' : '' }
			value="${( param.value != null and param.value != '') ? param.value : param.default_value }" class="${param.ctrl_class }" />
	</c:otherwise>
</c:choose>

<c:if test="${param.div_wrap_yn == 'Y' }">
	</div>
</c:if>


<c:choose>
	
	<c:when test="${param.field_typ == 'file'  }">
		<div id="dnd_${ctrlName}" class="mt20 mb20 h_200 border-color-gray" style="padding:15px;overflow-y:scroll" >
		
			<c:if test="${bbsInfo.bbsMasterOptnVO.useFileContentYn == 'N'}">
				<div class="fileDragDesc">파일을 드래그 해주세요.</div>
			</c:if>			
			<div>
				<div class="fileTableTbody"></div>
			</div>		
		</div>		
		
	</c:when>
</c:choose>