package nexchal.com.util;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 클라이언트(웹브라우저)에서 실행될 자바스크립트
 */
public class JavaScript
{
	public static final int JAVASCRIPT_CONTENT = 2;

//	@Autowired
//	private ErrorService errorService;	

	private List<String> scripts = new ArrayList<String>();

	/**
	 * JavaScript를 생성한다.
	 */
	public JavaScript()
	{

	}

	/**
	 * JavaScript를 생성한다.
	 * 
	 * @param script 스크립트 코드
	 */
	public JavaScript(String script)
	{
		addScript(script);
	}

	/**
	 * 자바스크립트 코드를 추가한다.
	 * 
	 * @param script 스크립트 코드
	 */
	public void addScript(String script)
	{
		scripts.add(script);
	}

	/**
	 * 자바스크립트 코드를 포함한 페이지를 만들어 Response로 보낸다.
	 * 
	 * @param request  HttpServletRequest
	 * @param response HttpServletResponse
	 */
	public void execute(HttpServletRequest request, HttpServletResponse response)
	{

		try
		{
			response.setContentType("text/html; charset=" + request.getCharacterEncoding());
			response.setCharacterEncoding(request.getCharacterEncoding());
			PrintWriter out = response.getWriter();
			out.println("<!DOCTYPE html>");
			out.println("<html lang='ko'>");
			out.println("<head>");
//			out.println("<title>" + SiteConfig.SITE_NAME + "</title>");
			out.println("</head>");
			out.println("<script type=\"text/javascript\">");
			for (String script : scripts)
				out.println(script);
			out.println("</script>");
			out.println("</html>");
			out.flush();
		} catch (IOException e)
		{
//			errorService.insertError(e);
			// 오류는 무시한다.
		}
	}
	
	/**
	 * 자바스크립트 코드를 포함한 페이지를 만들어 Response로 보낸다.
	 * 
	 * @param request  HttpServletRequest
	 * @param response HttpServletResponse
	 */
	public void securityLogoutExecute(HttpServletRequest request, HttpServletResponse response)
	{

		try
		{
			String formName = "logoutForm";
			response.setContentType("text/html; charset=" + request.getCharacterEncoding());
			response.setCharacterEncoding(request.getCharacterEncoding());
			PrintWriter out = response.getWriter();
			out.println("<!DOCTYPE html>");
			out.println("<html lang='ko'>");
			out.println("<head>");
//			out.println("<title>" + SiteConfig.SITE_NAME + "</title>");
			out.println("</head>");
			out.println("<script type=\"text/javascript\">");
			out.println("document.forms."+formName+".submit();");
			out.println("</script>");
			out.println("<body>");
			out.println("<form id='"+formName+"' name='"+formName+"' method='post' action='/egov_security_logout'>");
			out.println("<input type='hidden' name='_csrf' value='" + request.getParameter("_csrf") + "'>");
			out.println("</form>");
			out.println("</body>");
			out.println("</html>");
			out.flush();
		} catch (IOException e)
		{
//			errorService.insertError(e);
			// 오류는 무시한다.
		}
	}

	public void writeJavaScriptContent(HttpServletRequest request, HttpServletResponse response)
	{
		try
		{
			response.setContentType("text/javascript; charset=" + request.getCharacterEncoding());
			response.setCharacterEncoding(request.getCharacterEncoding());
			PrintWriter out = response.getWriter();
			for (String script : scripts)
				out.println(script);
			out.flush();
		} catch (IOException e)
		{
//			errorService.insertError(e);
			// 오류는 무시한다.
		}
	}

	/**
	 * alert 메시지를 표시하는 JavaScript를 만든다.
	 * 
	 * @param message 표시할 메시지
	 * @return JavaScript
	 */
	public static JavaScript alert(String message)
	{
		return new JavaScript("alert( '" + message + "' ); history.back();");
	}

	/**
	 * alert 메시지를 표시하는 JavaScript를 만든다.
	 * 
	 * @param message 표시할 메시지
	 * @return JavaScript
	 */
	public static JavaScript alert2(String message)
	{
		return new JavaScript("alert( '" + message + "' ); location.href='/'");
	}

	/**
	 * alert 메시지를 표시하는 JavaScript를 만든다.
	 * 
	 * @param message 표시할 메시지
	 * @return JavaScript
	 */
	public static JavaScript alertAndReturn(String message)
	{
		return new JavaScript("alert( '" + message + "' ); return;");
	}

	/**
	 * 부모 창을 리로드하고 현재 창을 닫는 JavaScript를 만든다.
	 * 
	 * @return JavaScript
	 */
	public static JavaScript reloadOpenerAndCloseWindow()
	{
		return new JavaScript("opener.location.reload(); window.close();");
	}

	/**
	 * 메시지를 보여준뒤 부모 창을 리로드하고 현재 창을 닫는 JavaScript를 만든다.
	 * 
	 * @return JavaScript
	 */
	public static JavaScript reloadOpenerAndCloseWindowAndMessage(String message)
	{
		return new JavaScript("alert( '" + message + "'); opener.location.reload(); window.close();");
	}

	/**
	 * 메시지를 보여준뒤 부모 창을 이동하고 현재 창을 닫는 JavaScript를 만든다.
	 * 
	 * @return JavaScript
	 */
	public static JavaScript moveOpenerAndCloseWindowAndMessage(String message, String url)
	{
		return new JavaScript("alert( '" + message + "'); opener.location.href='" + url + "'; window.close();");
	}

	/**
	 * 부모 창을 이동하고 현재 창을 닫는 JavaScript를 만든다.
	 * 
	 * @return JavaScript
	 */
	public static JavaScript moveOpenerAndCloseWindow(String url)
	{
		return new JavaScript("opener.location.href='" + url + "'; window.close();");
	}

	/**
	 * 인증용 스크립트 작성 JavaScript를 만든다.
	 * 
	 * @return JavaScript
	 */
	public static JavaScript PutinputOpenerAndCloseWindow()
	{
		return new JavaScript("alert( '인증이 완료되었습니다.');" + "window.close();");
	}

	/**
	 * 인증용 스크립트 작성 JavaScript를 만든다.
	 * 
	 * @return JavaScript
	 */
	public static JavaScript PutinputOpenerAndCloseWindow2()
	{
		return new JavaScript("window.close();");
	}

	/**
	 * 현재 창을 닫는 JavaScript를 만든다.
	 * 
	 * @return JavaScript
	 */
	public static JavaScript closeWindow()
	{
		return new JavaScript("window.close();");
	}

	/**
	 * 메시지를 보여주고, 창을 닫는다.
	 * 
	 * @param message
	 * @return
	 */
	public static JavaScript closeWindow(String message)
	{
		return new JavaScript("alert( '" + message + "' ); window.close();");
	}

	/**
	 * 메시지를 보여주고, 해당URL로 이동한다.
	 * 
	 * @param message
	 * @return
	 */
	public static JavaScript locationWindow(String message, String url)
	{
		return new JavaScript("alert( '" + message + "' ); parent.location.href='" + url + "';");
	}

	/**
	 * alert 메시지를 보여주고 창을 리로드한다.
	 * 
	 * @param message
	 * @return
	 */
	public static JavaScript reloadAndMessage(String message)
	{
		return new JavaScript("alert( '" + message + "'); location.reload(); ");
	}

	/**
	 * alert 메시지를 보여주고, 이전페이지로 이동한다.
	 * 
	 * @param message
	 * @return
	 */
	public static JavaScript historybackAndMessage(String message)
	{
		return new JavaScript("alert( '" + message + "'); history.back(); ");
	}

	/**
	 * alert 메시지를 보여주고 해당 주소를 불러온다.
	 * 
	 * @param message
	 * @return
	 */
	public static JavaScript messageAndUrl(String message, String url)
	{
		String urls[] = url.split("\\?");
		String param = "";
		if (urls.length == 2)
		{
			param = makeParam(urls[1]);
		}
		return new JavaScript("alert( '" + message + "'); document.writeln('<form name=\"javascriptMoveUrlForm\" action=\"" + urls[0] + "\">');" + param
				+ "document.writeln('</form>');document.javascriptMoveUrlForm.submit();");
	}

	/**
	 * alert 메시지를 보여주고 해당 주소를 불러오고 부모창을 리로드 한다.
	 * 
	 * @param message
	 * @return
	 */
	public static JavaScript messageAndUrlAndReloadOpener(String message, String url)
	{
		String urls[] = url.split("\\?");
		String param = "";
		if (urls.length == 2)
		{
			param = makeParam(urls[1]);
		}
		return new JavaScript("opener.location.reload(); alert( '" + message + "'); document.writeln('<form name=\"javascriptMoveUrlForm\" action=\"" + urls[0] + "\">');" + param
				+ "document.writeln('</form>');document.javascriptMoveUrlForm.submit();");
	}

	public static JavaScript messageAndUrlPost(String message, String url)
	{
		String urls[] = url.split("\\?");
		String param = "";
		if (urls.length == 2)
		{
			param = makeParam(urls[1]);
		}
		return new JavaScript("alert( '" + message + "'); document.writeln('<form method=\"post\" name=\"javascriptMoveUrlForm\" action=\"" + urls[0] + "\">');" + param
				+ "document.writeln('</form>');document.javascriptMoveUrlForm.submit();");
	}

	/**
	 * alert 메시지를 보여주고 해당 주소를 새창으로 불러온다.
	 * 
	 * @param message
	 * @return
	 */
	public static JavaScript messageAndNewWindowUrl(String message, String url)
	{
		return new JavaScript(
				"alert( '" + message + "'); window.open('" + url + "', 'new', 'width=1000, height=800, left=30, top=30, scrollbars=yes, titlebar=yes, status=yes,resizable=yes, fullscreen=no');");
	}

	public static JavaScript locationUrl(String url)
	{
		String urls[] = url.split("\\?");
		String param = "";
		if (urls.length == 2)
		{
			param = makeParam(urls[1]);
		}
		return new JavaScript(
				"document.writeln('<form name=\"javascriptMoveUrlForm\" action=\"" + urls[0] + "\">');" + param + "document.writeln('</form>');document.javascriptMoveUrlForm.submit(); ");
	}

	public static JavaScript locationUrlPost(String url)
	{
		String urls[] = url.split("\\?");
		String param = "";
		if (urls.length == 2)
		{
			param = makeParam(urls[1]);
		}
		return new JavaScript("document.writeln('<form method=\"post\" name=\"javascriptMoveUrlForm\" action=\"" + urls[0] + "\">');" + param
				+ "document.writeln('</form>');document.javascriptMoveUrlForm.submit(); ");
	}

	public static JavaScript localAlert(String message)
	{
		return new JavaScript("alert( '" + message + "');");
	}

	public static String makeParam(String uri)
	{
		StringBuffer sb = new StringBuffer();
		String params[] = uri.split("\\&");
		for (String param : params)
		{
			String tempParam[] = param.split("=");
			sb.append("document.writeln('<input type=\"hidden\" name=\"" + tempParam[0] + "\" value=\"");
			if (tempParam.length == 2)
			{
				sb.append(tempParam[1]);
			}
			sb.append("\"/>');");
		}
		return sb.toString();
	}

	/***
	 * alert 메시지와 해당 주소를 불러오고 부모창을 리로드 한다.(경고 창이 안뜨도록)
	 * 
	 * @param message
	 * @param url
	 * @return
	 */
	public static JavaScript messageAndUrlAndHrefOpener(String message, String url)
	{
		String urls[] = url.split("\\?");
		String param = "";
		if (urls.length == 2)
		{
			param = makeParam(urls[1]);
		}
		return new JavaScript("opener.courseLibraryForm.submit(); alert( '" + message + "'); document.writeln('<form name=\"javascriptMoveUrlForm\" action=\"" + urls[0] + "\">');" + param
				+ "document.writeln('</form>');document.javascriptMoveUrlForm.submit();");
	}

	public static JavaScript messageAndUrlAndOpenerReload(String message, String url)
	{
		String urls[] = url.split("\\?");
		String param = "";
		if (urls.length == 2)
		{
			param = makeParam(urls[1]);
		}
		return new JavaScript("alert( '" + message + "');opener.location.reload(); document.writeln('<br/><form id=\"scriptFormId\" action=\"" + urls[0] + "\">');" + param
				+ "document.writeln('</form>');document.getElementById('scriptFormId').submit();");
	}

	public static JavaScript messageAndMoveOpenerFormSubmit(String message, String url)
	{
		String urls[] = url.split("\\?");
		String param = "";
		if (urls.length == 2)
		{
			param = makeParamOpener(urls[1]);
		}
		return new JavaScript("alert( '" + message + "');opener.document.writeln('<br/><form id=\"scriptFormId\"  method=\"post\" action=\"" + urls[0] + "\">');" + param
				+ "opener.document.writeln('</form>');opener.document.getElementById('scriptFormId').submit();window.close();");
	}

	public static String makeParamOpener(String uri)
	{
		StringBuffer sb = new StringBuffer();
		String params[] = uri.split("\\&");
		for (String param : params)
		{
			String tempParam[] = param.split("=");
			sb.append("opener.document.writeln('<input type=\"hidden\" name=\"" + tempParam[0] + "\" value=\"");
			if (tempParam.length == 2)
			{
				sb.append(tempParam[1]);
			}
			sb.append("\"/>');");
		}
		return sb.toString();
	}

}
