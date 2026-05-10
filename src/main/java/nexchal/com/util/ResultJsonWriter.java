package nexchal.com.util;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import nexchal.com.api.DtlJsonServletWriter;
import nexchal.com.var.MetaDataConf;

/**
 * data를 json 으로 인코딩해서 출력한다.
 * @author tonig
 *
 */
public class ResultJsonWriter
{
	private static DtlJsonServletWriter dtlWriter;
	
	
	public ResultJsonWriter()
	{
		if(dtlWriter == null) dtlWriter = new DtlJsonServletWriter();
	}
	
	/**
	 * json 으로 reponse printwriter 객체를 활용하여 출력한다.
	 * @param response
	 * @throws Exception
	 */
	public void printSuccessResult(HttpServletResponse response) throws Exception
	{
		Map<String,Object> retData = new LinkedHashMap<String,Object>();
		retData.put(MetaDataConf.RESULT_FIELD, MetaDataConf.SUCCESS_CODE);
		dtlWriter.write(retData, response);
	}
}
