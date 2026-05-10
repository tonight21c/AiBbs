package egovframework.com.adm.main.web;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.mvc.cntlr.cud.ModifyDataWithMapper;
import nexchal.com.mvc.cntlr.simple.SimpleCntlr;
import nexchal.com.var.UrlConstant;

@Controller
public class AdminIndexController extends BizinfoContext
{
	private static final Logger logger = LoggerFactory.getLogger(AdminIndexController.class);

	@RequestMapping(value = UrlConstant.ADMIN_INDEX)
	public String admIndex(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		try
		{
			SimpleCntlr process = new SimpleCntlr(request, response, dao);
			return process.action(model);
		} catch (Exception e)
		{
			e.printStackTrace();
			throw e;
		}

//		CntlrCom nc = new NcCntlrCom(request);		
//		return nc.getViewPath(model);
	}

	@RequestMapping(value = "/dummyData.do")
	public void dummyData(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		response.setHeader("Content-Type", "application/json");

		response.setCharacterEncoding("utf-8");
		PrintWriter pw = null;

		try
		{
			pw = response.getWriter();

			JSONObject jo = new JSONObject();
			jo.put("result", true);

			Map<String, Object> data = new LinkedHashMap<String, Object>();
			data.put("contents", new ArrayList());
			jo.put("data", data);

			pw.write(jo.toString());
			pw.flush();
			logger.info(jo.toString());

		} catch (Exception e)
		{
			e.printStackTrace();
		} finally
		{
			if (pw != null)
				pw.close();
		}

	}

	@RequestMapping(value = "/adm/modifyManageMetaInfo.do")
	public void updateToastGridMetaInfo(@RequestParam Map<String, Object> paramMap, HttpServletRequest request, HttpServletResponse response, ModelMap model) throws Exception
	{
		System.out.println("paramMap: " + paramMap);

		ModifyDataWithMapper nc1 = new ModifyDataWithMapper(request, response, dao);
		nc1.action(model);

	}
}
