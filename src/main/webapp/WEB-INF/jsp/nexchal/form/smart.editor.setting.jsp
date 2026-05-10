<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ page import="java.util.*"%>
<%@ page import="egovframework.com.props.BizinfoPropertyService"%>
<%@ page import="nexchal.com.dao.NcAbstractDAO"%>
<%@ page import="nexchal.com.var.MetaDataConf"%>
<%@ page import="egovframework.com.cmm.LoginVO" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%	
	NcAbstractDAO dao =  BizinfoPropertyService.getInstance().getDao(request);
	LoginVO loginVO = (LoginVO)session.getAttribute("LoginVO");
	if(loginVO != null)
	{
		egovframework.com.adm.user.vo.UserPrefVO userPref = dao.selectOne(MetaDataConf.SELECT_USER_PREF_DETAIL_SQL_ID, loginVO);	
		request.setAttribute("userPref", userPref);	
	}
	
%>


<script type="text/javascript">
	var oEditors = [];

	// textarea 태그
	$("textarea.smarteditor2").each(
		function(index) {
			let get_id = $(this).attr("id");
			
			//서명보이기사용여부
			<c:if test="${bbsInfo.bbsMasterOptnVO.useSignatureYn == 'Y'}">
			$(this).html('${userPref.contentsSignature}');
			</c:if>			

			if (!get_id || $(this).prop("nodeName") != 'TEXTAREA')
				return true;

			nhn.husky.EZCreator.createInIFrame({
				oAppRef : oEditors,
				elPlaceHolder : get_id,
				sSkinURI : "<c:url value="/plugin/editor/smarteditor2/" />"
						+ "SmartEditor2Skin.html",
				htParams : {
					bUseToolbar : true, // 툴바 사용 여부 (true:사용/ false:사용하지 않음)
					bUseVerticalResizer : true, // 입력창 크기 조절바 사용 여부 (true:사용/ false:사용하지 않음)
					bUseModeChanger : true, // 모드 탭(Editor | HTML | TEXT) 사용 여부 (true:사용/ false:사용하지 않음)
					bSkipXssFilter : true, // client-side xss filter 무시 여부 (true:사용하지 않음 / 그외:사용)
					//aAdditionalFontList : aAdditionalFontSet,		// 추가 글꼴 목록
					fOnBeforeUnload : function() {
						//alert("완료!");
					}
				}, //boolean
				fOnAppLoad : function() {
					//예제 코드
					//oEditors.getById["ir1"].exec("PASTE_HTML", ["로딩이 완료된 후에 본문에 삽입되는 text입니다."]);
					// 다크모들
					const doc = oEditors.getById[get_id].getWYSIWYGDocument();
					
					initEditorFontSetting(doc);
				},
				fCreator : "createSEditor2"
			});
		});
</script>

<script type="text/javascript">
	function initEditorFontSetting(doc) 
	{
		const isDarkMode = $("body").hasClass("color_scheme_dark");

		if (isDarkMode) 
		{
			let style = doc.createElement("style");
			style.textContent = `html, body { background:#1e1e1e; color:#e0e0e0; }`;
			doc.head.appendChild(style);
		}
	}
</script>