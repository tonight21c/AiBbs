<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<div class="board_view_bot div_excel_upload">	
	<form id="mainExcelUploadForm" enctype="multipart/form-data" method="post" >
		<div class="file-upload-box">				
			<div class="fLeft">
				<span class="excel-upload-label-txt">엑셀파일</span>
			</div>
			<div class="fRight">
				<input type="file" name="fileObject" value="첨부파일" placeholder="첨부파일" accept=".xlsx,.xls" />	
				<button class="btn file-name-txt" type="button"></button>
			</div>
			<div style="clear:both;float:none;"></div>
		</div>
		<div class="mt10 right_col">
			<button class="btn find-file-btn" type="button">파일찾기</button>
			<button class="btn" type="submit">업로드</button>
			<button class="btn excel-upload-form-file" type="button">양식다운로드</button>
		</div>
	</form>
</div>