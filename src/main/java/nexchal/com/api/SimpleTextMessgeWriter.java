package nexchal.com.api;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServletResponse;

/**
 * 
 * @author tonig
 *
 */
public class SimpleTextMessgeWriter
{
	/**
	 * 단순 메세지 전송용 json객체를 출력한다.
	 * @param msg
	 * @param response
	 * @return
	 * @throws Exception
	 */
	public Boolean write(String msg, HttpServletResponse response) throws Exception
	{
		response.setHeader("Content-Type", "application/json");
		response.setCharacterEncoding("utf-8");
		
		PrintWriter pw = null;
		
		Boolean completed = true;
		try
		{
			pw = response.getWriter();	
			
			pw.write(msg);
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
		if(!completed) throw new Exception("IOException occured.");
		return true;
	}
}
