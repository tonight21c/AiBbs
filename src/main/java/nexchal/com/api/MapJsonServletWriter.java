package nexchal.com.api;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletResponse;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 단일 데이터를 json로 변환하고 servlet 객체를 통해 json 데이터를 전송하는 클래스이다.
 * @author tonig
 *
 */
public class MapJsonServletWriter
{
	
	private static final Logger logger = LoggerFactory.getLogger(MapJsonServletWriter.class);
	
	
	/**
	 * 
	 * @param retData
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public Boolean write(Map<String,Object> retData, HttpServletResponse response) throws Exception
	{
		response.setHeader("Content-Type", "application/json");
		response.setCharacterEncoding("utf-8");
		
		PrintWriter pw = null;
		
		Boolean completed = true;
		try
		{
			pw = response.getWriter();	
			
			JSONObject jo = new JSONObject();
			
			if(retData != null && retData.size() > 0 ) // 데이터가 있어야 jsonobject에 밀어넣는다.
			{
				Set<String> keySet = retData.keySet();
				
				for(String key : keySet)
				{
					jo.put(key, retData.get(key));
				}
			}
			
			
			String str = jo.toString();
			
			logger.debug(str);

			pw.write(str);
			pw.flush();
		} 
		catch (IOException ioe)
		{
			if (pw != null)
			{
				pw.flush();
				pw.close();
			}
			completed = false;
		} 
		finally
		{
			if (pw != null)
			{
				pw.close();
			}
		}
		if(!completed) throw new Exception("Json encoding failure.");
		return true;
	}
}
