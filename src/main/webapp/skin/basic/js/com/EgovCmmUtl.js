/*
 * 요소기술 스크립트  
 */

// 숫자체크
function isNumber(control, msg) {
	
	var val = control;
	var Num = "1234567890";
	for (i=0; i<val.length; i++) {
		if(Num.indexOf(val.substring(i,i+1))<0) {
			alert(msg+' 형식이 잘못되었습니다.');
			return false;
		}
	}
	return true;
}

// 날짜체크
function isDate(control, msg) {
	
	// '/'나 '-' 구분자 제거
	var val = getRemoveFormat(control);
	
	// 숫자, length 확인
	if (isNumber(val, msg) && val.length == 8) {
		var year = val.substring(0,4);
		var month = val.substring(4,6);
		var day = val.substring(6,8);
		
		// 유효날짜 확인
		if(checkDate(year,month,day,msg)){
			return true;
		} else {
			return false;
		}
	} else {
		alert(msg + " 유효하지 않은 년,월,일(YYYYMMDD)입니다. 다시 확인해 주세요!");
		return false;
	}
}

// 구분자 제거
function getRemoveFormat(val) {
	if(val.length == 10) {
		var arrDate = new Array(3);
		arrDate = val.split("/");
		if(arrDate.length != 3) {
			arrDate = val.split("-");
		}
		return arrDate[0] + arrDate[1] + arrDate[2];
	} else {
		return val;
	}	
}

// 유효날짜 확인
function checkDate(varCk1, varCk2, varCk3, msg) {
	if (varCk1>="0001" && varCk1<="9999" && varCk2>="01" && varCk2<="12") {
		febDays = "29";
		if ((parseInt(varCk1,10) % 4) == 0) {
			if ((parseInt(varCk1,10) % 100) == 0 && (parseInt(varCk1,10) % 400) != 0){
				febDays = "28";
			}
		}else{
			febDays = "28";
		}
		if (varCk2=="01" && varCk3>="01" && varCk3<="31") return true;
		if (varCk2=="02" && varCk3>="01" && varCk3<=febDays) return true;
		if (varCk2=="03" && varCk3>="01" && varCk3<="31") return true;
		if (varCk2=="04" && varCk3>="01" && varCk3<="30") return true;
		if (varCk2=="05" && varCk3>="01" && varCk3<="31") return true;
		if (varCk2=="06" && varCk3>="01" && varCk3<="30") return true;
		if (varCk2=="07" && varCk3>="01" && varCk3<="31") return true;
		if (varCk2=="08" && varCk3>="01" && varCk3<="31") return true;
		if (varCk2=="09" && varCk3>="01" && varCk3<="30") return true;
		if (varCk2=="10" && varCk3>="01" && varCk3<="31") return true;
		if (varCk2=="11" && varCk3>="01" && varCk3<="30") return true;
		if (varCk2=="12" && varCk3>="01" && varCk3<="31") return true;
	}
	alert(msg + " 유효하지 않은 년,월,일(YYYYMMDD)입니다. 다시 확인해 주세요!");
	return false;
}

/**
* 입력값에 스페이스 이외의 의미있는 값이 있는지 체크
*/
function isEmpty(data){
   if (data == null || data.replace(/ /gi, "") == "") {
       return true;
   }
	return false;
}

/**
 * 메인페이지
 */
function fncMainPage(){
	location.href = "<c:url value='/wkpMainExtrl.do'/>";
}

/**
 * 게시글 상세팝업
 * @param nttId
 * @param bbsId
 */
function fncBbsDtlPopup(nttId, bbsId){
	
	var nWidth = 800;
	var nHeight = 900;
	
	var nLeft = (window.screen.width - nWidth ) / 2;
	var nTop  = (window.screen.height- nHeight) / 2;

	var openParam  = "";
	
	$("#frmBbsDetailPopup [id=nttId]").val(nttId);
	$("#frmBbsDetailPopup [id=bbsId]").val(bbsId);
	
	openParam += "toolbar=no,location=no,menubar=no,status=no,directories=no,resizable=yes,scrollbars=yes";
	openParam += ",left=" + nLeft;
	openParam += ",top=" + nTop;
	openParam += ",width=" + nWidth;
	openParam += ",height=" + nHeight;
	
	var frmBbsDetail = document.frmBbsDetailPopup;
	var url = "/wkp/wkpExtrlSelectBoardArticlePopup.do";
	
	window.open('', 'boardArticlePopup', openParam).focus();
	
	frmBbsDetail.action = url;
	frmBbsDetail.method = "post";
	frmBbsDetail.target = "boardArticlePopup";
	frmBbsDetail.submit();	
}

/**
 * 동료검색 상세팝업
 * @param nttId
 * @param bbsId
 */
function fncCrkNmSearchPopup(){
	
	var nWidth = 800;
	var nHeight = 800;
	
	var nLeft = (window.screen.width - nWidth ) / 2;
	var nTop  = (window.screen.height- nHeight) / 2;

	var openParam  = "";
	
	openParam += "toolbar=no,location=no,menubar=no,status=no,directories=no,resizable=yes,scrollbars=yes";
	openParam += ",left=" + nLeft;
	openParam += ",top=" + nTop;
	openParam += ",width=" + nWidth;
	openParam += ",height=" + nHeight;
	
	var frmSearch = document.frmSearchPopup;
	var url = "/wkp/wkpExtrlFindColleague.do";
	
	window.open('', 'colleaguePop', openParam).focus();
	
	frmSearch.action = url;
	frmSearch.method = "post";
	frmSearch.target = "colleaguePop";
	frmSearch.submit();
}


/**
 * 프린트 출력
 */
function goPrint() {
	window.print(); 
}

/**
 * 쿠키 저장
 * @param cookieName
 * @param value
 * @param exdays
 */
function setCookie(cookieName, value, exdays) {
	var exdate = new Date();
	exdate.setDate(exdate.getDate()+ exdays);
	var cookieValue = escape(value) + ((exdays==null) ? "" : "; expires=" + exdate.toGMTString());
	document.cookie = cookieName + "=" + cookieValue;
}

/**
 * 쿠키삭제
 * @param cookieName
 */
function deleteCookie(cookieName) {
	var expireDate = new Date();
	expireDate.setDate(expireDate.getDate() - 1);
	document.cookie = cookieName + "=" + "; expires=" + expireDate.toGMTString();
}

/**
 * 쿠키불러오기
 * @param cookieName
 * @returns
 */
function getCookie(cookieName) {
	cookieName = cookieName + "=";
	var cookieDate = document.cookie;
	var start = cookieDate.indexOf(cookieName);
	var cookieValue = "";
	if (start != -1) {
		start += cookieName.length;
		var end = cookieDate.indexOf(";", start);
		if (end == -1) end = cookieDate.length;
		cookieValue = cookieDate.substring(start, end);
	}
	return unescape(cookieValue);
}

function fnSearchHedPopup(){
	var nWidth = 800;
	var nHeight = 900;
	
	var nLeft = (window.screen.width - nWidth ) / 2;
	var nTop  = (window.screen.height- nHeight) / 2;

	var openParam  = "";
	
	openParam += "toolbar=no,location=no,menubar=no,status=no,directories=no,resizable=yes,scrollbars=yes";
	openParam += ",left=" + nLeft;
	openParam += ",top=" + nTop;
	openParam += ",width=" + nWidth;
	openParam += ",height=" + nHeight;
	
	var frmBbsDetail = document.frmBbsDetailPopup;
	var url = "/wkp/wkpSelectBizHedPopup.do";
	
	//window.open('', 'bizHedPopup', openParam).focus();
	
	frmBbsDetail.action = url;
	frmBbsDetail.method = "post";
	frmBbsDetail.target = "bizHedPopup";
	frmBbsDetail.submit();
}

function fnSearchMenPopup(){
	var nWidth = 800;
	var nHeight = 900;
	
	var nLeft = (window.screen.width - nWidth ) / 2;
	var nTop  = (window.screen.height- nHeight) / 2;

	var openParam  = "";
	
	openParam += "toolbar=no,location=no,menubar=no,status=no,directories=no,resizable=yes,scrollbars=yes";
	openParam += ",left=" + nLeft;
	openParam += ",top=" + nTop;
	openParam += ",width=" + nWidth;
	openParam += ",height=" + nHeight;
	
	var frmBbsDetail = document.frmBbsDetailPopup;
	var url = "/wkp/wkpMenPopupMain.do";
	
	//window.open('', 'bizHedPopup', openParam).focus();
	
	frmBbsDetail.action = url;
	frmBbsDetail.method = "post";
	frmBbsDetail.target = "bizMenPopup";
	frmBbsDetail.submit();
}

/**
 * 모바일 맞춤형 연결하기
 */
function fnMbizConnect(){
	document.main.action="/wkp/wkpMbizConnect.do";
	document.main.submit();
}