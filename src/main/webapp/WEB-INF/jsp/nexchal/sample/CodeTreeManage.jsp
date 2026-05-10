<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%-- <link rel="stylesheet" href="<c:url value="/skin/basic/css/jquery-easy-ui/default/easyui.css"/>"/> --%>
<%-- <link rel="stylesheet" href="<c:url value="/skin/basic/css/jquery-easy-ui/icon.css"/>"/> --%>
<%-- <script src="<c:url value="/skin/basic/js/jquery.easyui.min.js"/>"></script> --%>

<script src="<c:url value="/skin/basic/js/jstree/jstree.js"/>"></script>
<link rel="stylesheet" href="<c:url value="/skin/basic/css/jstree/style.min.css"/>"/>
<script src="<c:url value="/js/jquery.form.min.js"/>"></script>

<script src="https://cdnjs.cloudflare.com/ajax/libs/jquery-modal/0.9.2/jquery.modal.min.js"></script>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/jquery-modal/0.9.2/jquery.modal.min.css" />

<div style="margin-top:50px">
	<div style="float:left; width:60%">
		<h4>코드 목록</h4>
	</div>
	<div style="float:right; width:35%">
		<div>
			<h4>코드 등록/수정</h4> 
		</div>
	</div>
	<div style="clear:both;"></div>
</div>

<div style="margin-top:10px;margin-bottom:200px">
	<div style="float:left; width:60%">
		<div id="ajax" style="border:1px solid silver;padding:10px;height:500px;overflow:scroll"></div>
	</div>
	<%-- 코드를 등록하거나 수정하는 작업을 진행한다. --%>
	<div style="float:right; width:35%">
		<div>
			<form name="codeManageMain" id="codeManageMain" method="post" class="condition terms">
				 <table border="0" cellpadding="0" cellspacing="0" >
				 	<colgroup>
				 		<col width="30%"/>
				 		<col width="70%"/>
				 	</colgroup>
				 	<tr>
				 		<th>상위 코드</th>
				 		<td><input type="button" name="parent_code_id" class="btn" value="상위코드 선택" onclick="openUpperCodeSeqModal();" /></td>
				 	</tr>
				 	<tr>
				 		<th>분류</th>
				 		<td><input type="text" name="code_id" class="f_txt w_full" placeholder="분류 선택" /></td>
				 	</tr>
				 	<tr>
				 		<th>코드</th>
				 		<td><input type="text" name="code" class="f_txt w_full" class="f_txt w_full" placeholder="분류 선택" /></td>
				 	</tr>
				 	<tr>
				 		<th>순서</th>
				 		<td><input type="number" class="f_txt w_full" name="code_order" id="code_order" placeholder="번호 입력" /></td>
				 	</tr>			 	
				 </table>
				 <div style="text-align:right;margin-top:10px;">
				 	<input type="submit" class="btn" value="저장"/>
				 	<input type="reset" class="btn" value="초기화"/>
				 </div>
			 </form>
		</div>
	</div>
	<div style="clear:both;"></div>
</div>


<div id="login-modal" class="modal">
  상위코드 선택
</div>



<!-- <div id="mm" class="easyui-menu" style="width:120px;"> -->
<!-- 	<div onclick="append()" data-options="iconCls:'icon-add'">Append</div> -->
<!-- 	<div onclick="removeit()" data-options="iconCls:'icon-remove'">Remove</div> -->
<!-- 	<div class="menu-sep"></div> -->
<!-- 	<div onclick="expand()">Expand</div> -->
<!-- 	<div onclick="collapse()">Collapse</div> -->
<!-- </div> -->

<script type="text/javascript">

function openUpperCodeSeqModal()
{
	$("#login-modal").modal({
		  escapeClose: false,
		  clickClose: true,
		  showClose: true
		});
}


var originalNode = [];
var updatedNode = [];

$(document).ready(function(){
	
	 
	
	$('#ajax').jstree({
		'core' : {
			'data' : {
				"url" : "/sym/ccm/cde/codeTree.do",
				"dataType" : "json" // needed only if you do not supply JSON headers
			}
			, "check_callback" : true		
		} 
		
	 	, "contextmenu" : {
			items : {
				"addItem" : { //사실상 "test"라는 이름은 변수에 가깝기 때문에 뭐든 상관없다 생각한다.
        			"separator_before" : false,
					"separator_after" : true,
					"label" : "추가",
					"action" : function(obj){ addCodeItem(obj); }
				} ,
				"delItem" : { //사실상 "test"라는 이름은 변수에 가깝기 때문에 뭐든 상관없다 생각한다.
        			"separator_before" : false,
					"separator_after" : true,
					"label" : "삭제",
					"action" : function(obj){ deleteCodeItem(obj); }
				}
			}
		}		
		, "plugins" : [ "contextmenu" ]
	//, "dnd" : {
			//	copy : true
		//}
		//, "plugins" : [ "dnd" ]
	}).bind("select_node.jstree",function (event, data) {
		console.log(event);
		console.log(data);
		if(data.node) updateModifyFrm(data.node.original);
	});
// 	}).bind("loaded.jstree", function(e,data){
// 		var inst = $.jstree.reference('#ajax'); 
// 		originalNode = inst._model.data;
// 		console.log(originalNode); 
// 	});
// 	$(this).bind("dnd_stop.vakata", function (e, data) {
// 		var inst = $.jstree.reference('#ajax');	    
		
// 		console.log(inst._model.data); 
	    
// 	    var targetNode = inst.get_node(data.event.target, false);

	        	
// 	    if(!data.data.nodes || data.data.nodes.length == 0 ) return;	    
	    
// 	    for(var i = 0 ; i < data.data.nodes.length; i++ )
//     	{
// 	    	var nodejson = inst.get_node(data.data.nodes[i], false);
	    	
// 	    	// 여기에 대상 노드와 이동 된 노드의 부모노드가 같을 시, 또는 
	    	
// 	    	console.log(nodejson);
// 	    	console.log("nodejson.parent : " +  nodejson.parent);
// 	    	console.log("targetNode.parent : " +  targetNode.parent);
	    	
// 	    	if(!targetNode || (targetNode.parent == "#" && nodejson.parent == "#") )
//     		{
//     			console.log("루트 노드로 이동");
//     		}
	    	
// 	    	if(targetNode.id != "#" && nodejson.parent == targetNode.parent)
//     		{
//     			console.log("다른 폴더로 이동하지 않음");
//     		}
	    	
// 	    	// 여기에 대상 노드의 자기 노드와 이동 된 노드의 부모노드가 같을 시	    	
// 	    	if(nodejson.parent == targetNode.id)
//     		{
// 	    		console.log("다른 폴더로 이동함");
//     		}
//     	}
	    
// 	});	
});

function updateModifyFrm(obj)
{
	transferDataToFrm("codeManageMain", obj);
}

function addCodeItem(obj)
{
	alert("test");
} 

function deleteCodeItem(obj)
{
	confirm("<spring:message code="common.delete.msg" />");	
}

</script>