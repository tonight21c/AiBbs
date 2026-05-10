package egovframework.com.adm.prm.vo;

import nexchal.com.data.vo.CommonDataVO;

public class ProgrmManageVO extends CommonDataVO
{
	/**
	 * 
	 */
	private static final long serialVersionUID = -7592729057971891099L;
	/** 프로그램파일명 */
	private String progrmFileNm;
	/** 프로그램저장경로 */
	private String progrmStrePath;
	/** 프로그램한글명 */
	private String progrmKoreanNm;
	/** URL */
	private String url;
	/** 프로그램설명 */
	private String progrmDc;

	/**
	 * progrmFileNm attribute를 리턴한다.
	 * 
	 * @return String
	 */
	public String getProgrmFileNm()
	{
		return progrmFileNm;
	}

	/**
	 * progrmFileNm attribute 값을 설정한다.
	 * 
	 * @param progrmFileNm String
	 */
	public void setProgrmFileNm(String progrmFileNm)
	{
		this.progrmFileNm = progrmFileNm;
	}

	/**
	 * progrmStrePath attribute를 리턴한다.
	 * 
	 * @return String
	 */
	public String getProgrmStrePath()
	{
		return progrmStrePath;
	}

	/**
	 * progrmStrePath attribute 값을 설정한다.
	 * 
	 * @param progrmStrePath String
	 */
	public void setProgrmStrePath(String progrmStrePath)
	{
		this.progrmStrePath = progrmStrePath;
	}

	/**
	 * progrmKoreanNm attribute를 리턴한다.
	 * 
	 * @return String
	 */
	public String getProgrmKoreanNm()
	{
		return progrmKoreanNm;
	}

	/**
	 * progrmKoreanNm attribute 값을 설정한다.
	 * 
	 * @param progrmKoreanNm String
	 */
	public void setProgrmKoreanNm(String progrmKoreanNm)
	{
		this.progrmKoreanNm = progrmKoreanNm;
	}

	

	/**
	 * progrmDc attribute를 리턴한다.
	 * 
	 * @return String
	 */
	public String getProgrmDc()
	{
		return progrmDc;
	}

	/**
	 * progrmDc attribute 값을 설정한다.
	 * 
	 * @param progrmDc String
	 */
	public void setProgrmDc(String progrmDc)
	{
		this.progrmDc = progrmDc;
	}

	public String getUrl()
	{
		return url;
	}

	public void setUrl(String url)
	{
		this.url = url;
	}
}
