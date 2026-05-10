<%@page import="java.util.concurrent.ConcurrentHashMap"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" trimDirectiveWhitespaces="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%@ page import="egovframework.com.props.BizinfoPropertyService"%>
<%@ page import="nexchal.com.dao.NcAbstractDAO"%>
<%@ page import="java.util.*"%>
<%@ page import="nexchal.com.bbs.vo.BbsVO"%>
<%@ page import="nexchal.com.var.MetaDataConf"%>

<%	
	NcAbstractDAO dao =  BizinfoPropertyService.getInstance().getDao(request);

	List<Map<String, Object>> bbsLst = (List<Map<String, Object>>)request.getAttribute("bbsLst");
	
	if(bbsLst != null && bbsLst.size() > 0)
	{
		List<Object> atchFileIdList = new ArrayList<Object>();
		for(Map<String, Object> tmp : bbsLst)
		{
			Object atchFileId = tmp.get("atchFileId");
			atchFileIdList.add(atchFileId);
		}		
		System.out.println(atchFileIdList);
		
		
		Map<String,Object> paramMap = new ConcurrentHashMap<String, Object>();
		paramMap.put("atchFileIdList", atchFileIdList);
		
		List<Map<String, Object>> thumbImgList = dao.selectList(MetaDataConf.SELECT_BBS_THUMB_IMG_LIST, paramMap);
		
		request.setAttribute("thumbImgList", thumbImgList);
		
	}
%>

