package nexchal.com.api;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;

import javax.servlet.http.HttpServletResponse;

import org.json.JSONArray;
import org.json.JSONException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 복수 데이터를 json로 변환하고 servlet 객체를 통해 json 데이터를 전송하는 클래스이다.
 * @author tonig
 *
 */
public class JsonArServletWriter
{
	
	private static final Logger logger = LoggerFactory.getLogger(JsonArServletWriter.class);
	
	
	public Boolean write(Collection<?> data, HttpServletResponse response) throws Exception
	{
		response.setHeader("Content-Type", "application/json");
		response.setCharacterEncoding("utf-8");
		
		PrintWriter pw = null;		
		
		Boolean completed = true;
		
		try
		{
			pw = response.getWriter();
			JSONArray json = new JSONArray(data);			

			String str = json.toString();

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
		catch(JSONException je)
		{
			logger.debug(je.getLocalizedMessage());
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
		return null;
	}
}
