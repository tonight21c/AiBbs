package nexchal.com.ajax.vo;

import java.util.Map;

/**
 * ajax 시 결과를 담을 클래스 
 * parameters, 결과, 데이터를 담는다.
 * @author tonig
 *
 */
public class AjaxResult
{
	private final boolean success;
	private final Object data;
	private Map<String, Object> params;
	
	public AjaxResult(final boolean success, final Object data)
	{
		// TODO Auto-generated constructor stub
		this.success = success;
		this.data = data;
	}
	
	public AjaxResult(final boolean success, final Object data, final Map<String, Object> params)
	{
		// TODO Auto-generated constructor stub
		this.success = success;
		this.data = data;
		this.params = params;
	}

	public boolean isResult()
	{
		return success;
	}

	public Object getData()
	{
		return data;
	}

	public Map<String, Object> getParams()
	{
		return params;
	}
}
