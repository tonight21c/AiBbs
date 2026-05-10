package nexchal.err.hndlr;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.SimpleMappingExceptionResolver;

public class MappingExceptionResolver extends SimpleMappingExceptionResolver
{
	@Override
	protected ModelAndView doResolveException(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex)
	{

		// 예외가 발생하면 바로 로그를 남긴다.
		if (ex != null)
		{
//			System.out.println("에러발생 Mapping Exception Resolver 내에서 호출");
			
			/*
			 * 사용자가 보낸 request parameter 정보를 가져오고
			 * header 까지 정보를 취득하여 저장한다.
			 * 일단 장문일 경우 문제가 발생할 수 있으니... 꼭 확인해야 한다.!!!! 
			 */
			
			ex.printStackTrace();
			
//			System.out.println("이곳에서 request 객체의 주요정보를 저장한다.");
			
			
		}

		// Expose ModelAndView for chosen error view.
		String viewName = determineViewName(ex, request);
		if (viewName != null)
		{
			// Apply HTTP status code for error views, if specified.
			// Only apply it if we're processing a top-level request.
			Integer statusCode = determineStatusCode(request, viewName);
			if (statusCode != null)
			{
				applyStatusCodeIfPossible(request, response, statusCode);
			}
			return getModelAndView(viewName, ex, request);
		} 
		else
		{
			return null;
		}
	}

}
