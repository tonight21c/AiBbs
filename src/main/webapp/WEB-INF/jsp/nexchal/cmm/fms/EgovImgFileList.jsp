<%--
  Class Name : EgovImgFileList.jsp
  Description : 이미지 파일 조회화면(include)
  Modification Information
 
      수정일         수정자                   수정내용
    -------    --------    ---------------------------
     2009.03.31  이삼섭          최초 생성
     2011.08.31  JJY       경량환경 버전 생성
 
    author   : 공통서비스 개발팀 이삼섭
    since    : 2009.03.31
--%>
<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<jsp:useBean id="strBase64Util" class="nexchal.com.security.StrBase64Util" />
	
<c:forEach var="fileVO" items="${fileList}" varStatus="status">
	<div>
		<div class="${param.wraperClass }">
			<div class="${param.imgWrapClass }">											
				<div><img src="<c:url value='/'/>image/${strBase64Util.encodeToBase64(fileVO.fileStreCours)}/${strBase64Util.encodeToBase64(fileVO.streFileNm)}/${fileVO.fileExtsn}" alt="갤러리파일" /></div>
			</div>
		</div>
	</div>
</c:forEach>
	