package nexchal.com.mvc.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import nexchal.com.dao.command.SqlComConst;
import nexchal.com.servlet.UrlExtractor;

public class CtrlModConfig
{
	public static String URL_KEY = "URL";
	
	private HttpServletRequest request;
	
	public CtrlModConfig(HttpServletRequest request) 
	{
		this.request = request;
	}

	public void addRequestURLtoMap(Map<String, Object> map) throws Exception
	{
		String uri = UrlExtractor.getInstance().getUrl(request, false);
		
		String [] splited = uri.split(";");
		
		if(splited != null && splited.length > 0) map.put(URL_KEY, splited[0]);
	}
	
	public List<Map<String, Object>> createColumnLstSelectParamKeyFrm(String urlField, String ynField) 
	{
		List<Map<String,Object>> columnLstSelectParamKey = new ArrayList<Map<String,Object>>();

		Map<String,Object> innerMap = new LinkedHashMap<String,Object>();
		innerMap.put(SqlComConst.PARAM_KEY, urlField);
		innerMap.put(SqlComConst.RIGHT_OPERAND, urlField);
		innerMap.put(SqlComConst.OPERATOR, "=");
		
		columnLstSelectParamKey.add(innerMap);
		
		innerMap = new LinkedHashMap<String,Object>();
		innerMap.put(SqlComConst.PARAM_KEY, ynField);
		innerMap.put(SqlComConst.RIGHT_OPERAND, ynField);
		innerMap.put(SqlComConst.OPERATOR, "=");
		
		columnLstSelectParamKey.add(innerMap);
		
		return columnLstSelectParamKey;
	}
	
	public void addColumnLstSelectParamKey(List<Map<String, Object>> columnLstSelectParamKey, String fieldName) 
	{		
		Map<String, Object> innerMap = new LinkedHashMap<String, Object>();
		innerMap.put(SqlComConst.PARAM_KEY, fieldName);
		innerMap.put(SqlComConst.RIGHT_OPERAND, fieldName);
		innerMap.put(SqlComConst.OPERATOR, "=");

		columnLstSelectParamKey.add(innerMap);		
	}

	/**
	 * 
	 * @param urlField
	 * @return
	 */
	public List<Map<String, Object>> createColumnLstSelectParamKeyForUpdate(String urlField) 
	{
		List<Map<String, Object>> columnLstSelectParamKey = new ArrayList<Map<String, Object>>();
		Map<String, Object> innerMap = new LinkedHashMap<String, Object>();
		innerMap.put(SqlComConst.PARAM_KEY, urlField);
		innerMap.put(SqlComConst.RIGHT_OPERAND, urlField);
		innerMap.put(SqlComConst.OPERATOR, "=");

		columnLstSelectParamKey.add(innerMap);
		return columnLstSelectParamKey;
	}
	
	/**
	 * 
	 * @param urlField
	 * @param keySeqNoFieldNm
	 * @return
	 */
	public List<Map<String, Object>> createColumnLstSelectParamKeyForSelect(String urlField, String keySeqNoFieldNm) 
	{
		List<Map<String, Object>> columnLstSelectParamKey = new ArrayList<Map<String, Object>>();		
		
		Map<String, Object> innerMap = new LinkedHashMap<String, Object>();
		innerMap.put(SqlComConst.PARAM_KEY, keySeqNoFieldNm);
		innerMap.put(SqlComConst.RIGHT_OPERAND, keySeqNoFieldNm);
		innerMap.put(SqlComConst.OPERATOR, "=");
		
		columnLstSelectParamKey.add(innerMap);
		
		innerMap = new LinkedHashMap<String, Object>();
		
		innerMap.put(SqlComConst.PARAM_KEY, urlField);
		innerMap.put(SqlComConst.RIGHT_OPERAND, urlField);
		innerMap.put(SqlComConst.OPERATOR, "=");

		columnLstSelectParamKey.add(innerMap);
		
		innerMap = new LinkedHashMap<String, Object>();
		innerMap.put(SqlComConst.PARAM_KEY, "del_yn");
		innerMap.put(SqlComConst.RIGHT_OPERAND, "del_yn");
		innerMap.put(SqlComConst.OPERATOR, "=");

		columnLstSelectParamKey.add(innerMap);
		return columnLstSelectParamKey;
	}
}
