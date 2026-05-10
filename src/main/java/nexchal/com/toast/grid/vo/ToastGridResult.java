package nexchal.com.toast.grid.vo;

public class ToastGridResult
{
	private boolean result;

	private String crud;

	private ToastGridData data;
	
	public ToastGridResult(	boolean result, String crud, ToastGridData data) 
	{
		this.result = result;
		this.crud = crud;
		this.data = data;
	}

	public boolean isResult()
	{
		return result;
	}


	public String getCrud()
	{
		return crud;
	}

	public ToastGridData getData()
	{
		return data;
	}
}
