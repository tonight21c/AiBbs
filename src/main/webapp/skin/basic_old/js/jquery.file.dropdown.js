/**
 * 
 */
$.fn.fileDropDown = function(options) {
	
	let thisObj = $(this);	
	
	let idStr = $(this).prop("id");
	
	// 파일 리스트 번호
	let fileIndex = 0;
	// 등록할 전체 파일 사이즈
	let totalFileSize = 0;
	// 파일 리스트
	let fileList = new Array();
	// 파일 사이즈 리스트
	let fileSizeList = new Array();
	// 등록 가능한 파일 사이즈 MB
	let uploadSize = options.uploadSize;
	// 등록 가능한 총 파일 사이즈 MB
	let maxUploadSize = options.maxUploadSize;
	
	let objVarName = options.objVarName;

	
	$(this).on('dragenter', function(e) {
		e.stopPropagation();
		e.preventDefault();
		// 드롭다운 영역 css		
		thisObj.css('background-color', '#E3F2FC');
	});
	$(this).on('dragleave', function(e) {
		e.stopPropagation();
		e.preventDefault();
		// 드롭다운 영역 css
		thisObj.css('background-color', '#FFFFFF');
	});
	$(this).on('dragover', function(e) {
		e.stopPropagation();
		e.preventDefault();
		// 드롭다운 영역 css
		thisObj.css('background-color', '#E3F2FC');
	});
	$(this).on('drop', function(e) {
		e.preventDefault();
		// 드롭다운 영역 css
		
		if(!e.originalEvent.dataTransfer.files) return;
		
		thisObj.css('background-color', '#FFFFFF');

		let files = e.originalEvent.dataTransfer.files;
		if (files != null) {
			if (files.length < 1) {
				/* alert("폴더 업로드 불가"); */
				console.log("폴더 업로드 불가");
				return;
			} else {
				selectFileObj(files);
			}
		} else {
			alert("ERROR");
		}
	});	
	
	this.selectFile = function (fileObject) {
		selectFileObj(fileObject);
	};
	
	this.getFileList = function() {
		return fileList;
	};
	
	
	let selectFileObj = function (fileObject) {
		let files = null;
	
		if (fileObject != null) {
			// 파일 Drag 이용하여 등록시
			files = fileObject;
		} else {
			// 직접 파일 등록시
			files = $('#multipaartFileList_' + fileIndex)[0].files;
		}
	
		// 다중파일 등록
		if (files != null) {
			
			if (files != null && files.length > 0) {
				thisObj.find(".fileDragDesc").hide(); 
				thisObj.find(".fileListTable").show();
			} else {
				thisObj.find(".fileDragDesc").show(); 
				thisObj.find(".fileListTable").hide();
			}
			
			for (var i = 0; i < files.length; i++) {
				// 파일 이름
				let fileName = files[i].name;
				let fileNameArr = fileName.split("\.");
				// 확장자
				let ext = fileNameArr[fileNameArr.length - 1];
				
				let fileSize = files[i].size; // 파일 사이즈(단위 :byte)
				console.log("fileSize="+fileSize);
				if (fileSize <= 0) {
					console.log("0kb file return");
					return;
				}
				
				let fileSizeKb = fileSize / 1024; // 
				let fileSizeMb = fileSizeKb / 1024;	// 
				
				let fileSizeStr = "";
				if ((1024*1024) <= fileSize) {	// 파일 용량이 1메가 이상인 경우 
					//console.log("fileSizeMb="+fileSizeMb.toFixed(2));
					fileSizeStr = fileSizeMb.toFixed(2) + " Mb";
				} else if ((1024) <= fileSize) {
					//console.log("fileSizeKb="+parseInt(fileSizeKb));
					fileSizeStr = parseInt(fileSizeKb) + " kb";
				} else {
					//console.log("fileSize="+parseInt(fileSize));
					fileSizeStr = parseInt(fileSize) + " byte";
				}
	
				/* if ($.inArray(ext, [ 'exe', 'bat', 'sh', 'java', 'jsp', 'html', 'js', 'css', 'xml' ]) >= 0) {
					// 확장자 체크
					alert("등록 불가 확장자");
					break; */
				if (jQuery.inArray(ext, options.permitExts) <= 0) {
					// 확장자 체크
					/* alert("등록이 불가능한 파일 입니다.");
					break; */
					
					let permitExtsStr = options.permitExts.join(", ");
					
					alert("등록이 불가능한 파일 입니다.("+fileName+")\n "+permitExtsStr+" 파일만 등록 가능합니다.");
					break;
				} else if (fileSizeMb > uploadSize) {
					// 파일 사이즈 체크
					alert("용량 초과\n업로드 가능 용량 : " + uploadSize + " MB");
					break;
				} else {
					// 전체 파일 사이즈
					totalFileSize += fileSizeMb;
	
					// 파일 배열에 넣기
					fileList[fileIndex] = files[i];
	
					// 파일 사이즈 배열에 넣기
					fileSizeList[fileIndex] = fileSizeMb;
	
					// 업로드 파일 목록 생성
					addFileList(fileIndex, fileName, fileSizeStr);
	
					// 파일 번호 증가
					fileIndex++;
				}
			}
		} else {
			alert("ERROR");
		}
	};
	
	let addFileList = function(fIndex, fileName, fileSizeStr) {
		/* if (fileSize.match("^0")) {
			alert("start 0");
		} */
	
		var html = "";		
		html += "<div id='fileTr_" + fIndex + "' class='fileTr left'>";
		html += fileName + " (" + fileSizeStr +") " 
				//+ "<a href='#' onclick='deleteFile(" + fIndex + "); return false;' class='btn small bg_02'> 삭제</a>"
				
				+ "<button onclick=\"deleteFile('"+objVarName+"' , " + fIndex + "); return false;\">X</button> &nbsp; <span style='font-weight:bold'></span>"
		html += "    </div>"		
	
		thisObj.find('.fileTableTbody').append(html);	
	};
	
	this.appendFilesToFormData = function(formData, fileKey) {		
		
		for(let i = 0; i < fileList.length; i++)
		{
			formData.delete(fileKey+"_"+i);
			formData.append(fileKey+"_"+i, fileList[i]);	
		}	
	};
	
	this.deleteFileElement = function(fIndex) {
		console.log("deleteFile.fIndex=" + fIndex);
		// 전체 파일 사이즈 수정
		totalFileSize -= fileSizeList[fIndex];
	
		// 파일 배열에서 삭제
		delete fileList[fIndex];
	
		// 파일 사이즈 배열 삭제
		delete fileSizeList[fIndex];
	
		// 업로드 파일 테이블 목록에서 삭제
		$("#fileTr_" + fIndex).remove();
		
		console.log("totalFileSize="+totalFileSize);
		
		if (thisObj.find(".fileTr").size() > 0) {
			thisObj.find(".fileDragDesc").hide(); 
			thisObj.find(".fileListTable").show();
		} else {
			thisObj.find(".fileDragDesc").show(); 
			thisObj.find(".fileListTable").hide();
		}
	};
	return this;
};

// 파일들을 삭제한다.
function deleteFile(dndObjVarName, fIndex)
{
	eval(dndObjVarName + ".deleteFileElement(fIndex)");
	//$("#"+id).deleteFileElement(fIndex);
}


$.fn.multiFileSender = function(options) {
	
	let toDndFileObj = options.toDndFileObj;
	
	$(this).on('change', function() {
		
		if(!$(this).val()) return;
		
		console.log(this);
		
		console.log(this.files[0]);		
		toDndFileObj.selectFile(this.files);
		$(this).val('');
		//this.files[0].size gets the size of your file.
		//alert(this.files[0].size);
	});
};
