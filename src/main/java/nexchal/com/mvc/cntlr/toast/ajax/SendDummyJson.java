package nexchal.com.mvc.cntlr.toast.ajax;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;
import org.springframework.ui.ModelMap;

import nexchal.com.dao.NcAbstractDAO;

import nexchal.com.mvc.cntlr.CntlrCom;
import nexchal.com.mvc.cntlr.CntlrUISet;

public class SendDummyJson extends CntlrUISet
{
	private String crud;
	/**
	 * 컨트롤러가 흐름이 필요함.
	 * 
	 * @param request
	 * @throws Exception
	 */
	public SendDummyJson(HttpServletRequest request, HttpServletResponse response, NcAbstractDAO dao, String crud) throws Exception
	{
		super(request, response, dao);
		this.crud = crud;
	}

	/**
	 * Toast Grid 용 success 상태를 보내기 위한 dummy data 전송 수행 dummy 데이터 json 용 { result :
	 * true , contents { data : [] } }
	 * 
	 * @param response
	 * @throws Exception
	 */
	public Boolean action(ModelMap model) throws Exception
	{
		response.setHeader("Content-Type", "application/json");

		response.setCharacterEncoding("utf-8");
		PrintWriter pw = null;
		try
		{
			pw = response.getWriter();

			JSONObject jo = new JSONObject();
			jo.put("result", true);
			jo.put("crud", crud);
			

			Map<String, Object> data = new LinkedHashMap<String, Object>();
//			data.put("contents", new ArrayList<Object>()); // 비어있는 list 데이터 밀어 넣기
			jo.put("data", data);
			
//			 "data": {
//				    "contents": [],
//				    "pagination": {
//				      "page": 1,
//				      "totalCount": 100
//				    }

			pw.write(jo.toString());
			pw.flush();
		} catch (Exception e)
		{
			e.printStackTrace();
		} finally
		{
			if (pw != null)
				pw.close();
		}

		return true;

	}
}
