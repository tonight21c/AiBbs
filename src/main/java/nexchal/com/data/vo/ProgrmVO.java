package nexchal.com.data.vo;

import java.io.Serializable;

public class ProgrmVO extends CommonDataVO implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 807659481930817737L;
	private String progrmFileNm;
	private String url;
	private String progrmKoreanNm;
	
	public String getUrl()
	{
		return url;
	}
	public void setUrl(String url)
	{
		this.url = url;
	}
	public String getProgrmFileNm()
	{
		return progrmFileNm;
	}
	public void setProgrmFileNm(String progrmFileNm)
	{
		this.progrmFileNm = progrmFileNm;
	}
	public String getProgrmKoreanNm()
	{
		return progrmKoreanNm;
	}
	public void setProgrmKoreanNm(String progrmKoreanNm)
	{
		this.progrmKoreanNm = progrmKoreanNm;
	}
}
