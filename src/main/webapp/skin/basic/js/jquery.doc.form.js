$.fn.docFormSetDynmically = function(options) {

	// 코드 계층 객체
	
	/**
	1. select 와 select 간 연결 완료
	2. select 와 이외의 컨트롤 간 연결 ( 진행)
	   - select 와 라디오
	3. 기타 선택 시 input 과 textarea 연결 완료
	4. 예 와 아니오 선택 시 완료
	5. 여러개의 폼을 추가 완료	
	
	6. 다수의 데이터를 한번에 입력 (완료)
	7. 기타 를 선택 시 바로 옆에 붙이게...
	8. 체크박스 문제 해결 및 최대 및 최소 선택 수 (완료)
	9. 체크박스 체크한 값이 모두 저장할 수 있게 조치(완료)
	 */
	
	var codeTree = options.codeTree;
	
	var thisObjId = $(this).prop("id");	
	

	$(this).find("select").change(function() {
		// 아이디 가져오기
		var ctrlId = $(this).prop("id");
		var code_id = $(this).attr(options.codeIdPropNm);
		var selectedValue = $(this).val();		
		
		// 연결된 자손 컨트롤 초기화
		clearDecendantCtrl(ctrlId, code_id, selectedValue);
		
		// 연결된 하위 컨트롤 갱신
		childCtrlItemUpdate(ctrlId, code_id, selectedValue);
		
						
	});
	
	$(this).find("input[type='radio']").click(function() { // 라디오 박스 체크 핸들러
				
		if(!$(this).is(":checked")) return;//체크하지 않을 경우		
		// 아이디 가져오기
		var ctrlId = $(this).prop("name");
		var code_id = $(this).attr(options.codeIdPropNm);
		
		var selectedValue = $(this).val();
		
		//자손 컨트롤 초기화
		clearDecendantCtrl(ctrlId, code_id, selectedValue);
		//연결된 자손 컨트롤 갱신		
		childCtrlItemUpdate(ctrlId, code_id, selectedValue);						
	});
	
	$(this).find("input[type='checkbox']").change(function() { // 체크박스 체크 시 이벤트 핸들러
		
		var ctrlId = $(this).prop("name");
		var code_id = $(this).attr(options.codeIdPropNm);
		
		var selectedValue = $(this).val();
		
		//자손 컨트롤 초기화
		clearDecendantCtrl(ctrlId, code_id, selectedValue);		
				
		// 체크한 체크박스 컨트롤을 순행하여 확인한다. 
		$("#" + thisObjId + " input[type='checkbox'][name='"+ctrlId +"']:checked").each(function(index, item){
			selectedValue = $(this).val();
			childCtrlItemUpdate(ctrlId, code_id, selectedValue);
		});				
	});
	
	function childCtrlItemUpdate(ctrlId, code_id, code)
	{							
		var childCodeLst = [];		
		
		var root = { code : '', code_id : '' };
		
		findChild(codeTree, root, code_id, code, childCodeLst);//자식노드를 순행하여 코드값을 가져온다.	
		
		//console.log(childCodeLst);		
		
		$(childCodeLst).each(function(index, item)
		{
			//console.log("#" + thisObjId +" *[" + options.upperColumnPropMame + "= '" + ctrlId + "']");
			$("#" + thisObjId +" *[" + options.upperColumnPropMame + "= '" + ctrlId + "']").each(function(){
				
				//console.log("#" + thisObjId +" *[" + options.upperColumnPropMame + "= '" + ctrlId + "']");
				
				var tagName = $(this).prop("tagName").toLowerCase();				
				var type = $(this).prop("type").toLowerCase();
				
				var valueCodeEqauls = ($(this).val() == item.code);				
				
				var codeIdEquals = ($(this).attr(options.codeIdPropNm) == item.code_id);
				
				var upperColumnValueCodeEqauls = ($(this).attr(options.upperColumnValuePropNm) == code);				
				
				//console.log("tagName : " + tagName);
				//console.log("$(this).val() : " + $(this).val());
				
				if(tagName == "select" && codeIdEquals )// 
				{
					$(this).append("<option value='" + item.code + "'>" + item.kor_name + "</option>");
				}
				else if(tagName == "input" && ( type == "radio" || type == "checkbox") 
						&& valueCodeEqauls && codeIdEquals)
				{
					$(this).prop("disabled",false)
						   .prop("checked",false);
				}
				else if((tagName == "input" || tagName == "textarea" )&& upperColumnValueCodeEqauls)
				{
					$(this).val("")
						   .prop("disabled",false);
				}					
			});
			
		});
	}
	
	/*
	* 연결된 자손 컨트롤을 초기화 한다.
	*/
	function clearDecendantCtrl(ctrlId, code_id, code)
	{
		if(!ctrlId) return;
		
		//console.log("clearDecendantCtrl called");
		
		var childSelectSelctor = "#" + thisObjId +" *[" + options.upperColumnPropMame + "= '" + ctrlId + "']";	
		
		$(childSelectSelctor).each(function(index, item){
			
			var tagName = $(this).prop("tagName").toLowerCase();
			//console.log("tagName : " + tagName);
			
			var childId = $(this).prop("id");
			var type = $(this).prop("type").toLowerCase();
			
			if(tagName == "select") // select 태그는 options 를 제거해야 함
			{
				$(this).find("option[value!='']").remove();
			}
			else if(tagName == "input" && ( type == "radio" || type == "checkbox"))
			{
				$(this).prop("disabled",true).prop("checked", false); 
				childId = $(this).prop("name");
			}
			else if(tagName == "input" || tagName == "textarea" )
			{
				$(this).val("");
				$(this).prop("disabled",true);
				childId = $(this).prop("name");
			}			
			
			clearDecendantCtrl(childId, code_id, code);
		});
		
		
	}	
	
	/**
	 * code tree 를 활용하여 자식 코드를 모두 찾아서 childCodeLst에 넣는다. 
	 */
	function findChild(treeLst, parent, code_id, code, childCodeLst)
	{		
		$(treeLst).each(function(index, item) // 트리를 탐색하여 자식 노드 목록을 가져온다.
		{			
			if(item.code_id == code_id && item.code == code 
				&& item.children && item.children.length > 0) // code_id 와 순행하여 가져온 id 와 비교하여 자식 코드가 있다면 
			{ 
				$(item.children).each(function(childIndex, childItem){ // 순행하여 childCodeLst 에 순행된 항목을 넣는다.
					childCodeLst.push(childItem);
				});				
			}
			else if( !(item.code_id == code_id && item.code == code) && item.children && item.children.length > 0)
				findChild(item.children, item, code_id, code, childCodeLst);
			
		});		
	}
	
	$(this).submit(function (event){ // 저장 버튼 클릭 이전에 체크박스 체크 할 것
		
		if(!isCheckboxValidated(this, options)) return false;
		
		return confirm("저장하시겠습니까?");
	});
	
	return this;

	//console.log(codeTree);
	//console.log("module has been initialized");

};

function isCheckboxValidated(obj, options)
{
	var checkboxValidated = true;
	var checkboxValidationObj = {};
	var checkboxNames = new Array();
	try
	{
		$("#" + thisObjId + " input[type='checkbox']:enabled").each(function(index, item){			
			var checkboxName = $(this).prop("name");
			var isChecked = $(this).prop("checked");
			var checkboxTitle = $(this).prop("title");
			var min_check = $(this).attr(options.minCheckProNm);
			var max_check = $(this).attr(options.maxCheckProNm);
			var checkedValue = $(this).val();
			
			checkboxNames.push(checkboxName);
			
			var innerTmpObj = null;			
			
			
			if(!checkboxValidationObj[checkboxName]){
				innerTmpObj = {};					
				innerTmpObj.checkedValues = new Array();
				
				checkboxValidationObj[checkboxName] = innerTmpObj;
			}
			else
			{
				innerTmpObj = checkboxValidationObj[checkboxName];
				
			}
			
			if(checkboxTitle) innerTmpObj.title = checkboxTitle;
			if(min_check) innerTmpObj[options.minCheckProNm] = min_check;
			if(max_check) innerTmpObj[options.maxCheckProNm] = max_check;
			if(isChecked) innerTmpObj.checkedValues.push(checkedValue);				
			
		});			
	}catch(ex)
	{
		console.log(ex);
		return false;
	}
	
	for(var i = 0 ; i < checkboxNames.length; i++)
	{
		var strItem = checkboxNames[i];
		var item = checkboxValidationObj[strItem];
		var min_check = item[options.minCheckProNm];
		var max_check = item[options.maxCheckProNm];
		var checkedValues = item.checkedValues;

		if(min_check > 0 && min_check > checkedValues.length) {
			alert(item.title + "의 최소 선택 갯수는 "+min_check + "개 입니다.");
			return false;
		}
		
		if(max_check > 0 && max_check < checkedValues.length) {
			alert(item.title + "의 최대 선택 갯수는 "+max_check + "개 입니다.");
			return false;
		}
	}
}
