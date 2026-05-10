package egovframework.com.adm.user.vo;

import java.io.Serializable;

import org.apache.commons.lang3.builder.ToStringBuilder;

import nexchal.com.data.vo.ProgrmVO;

/**
 * 사용자정보 VO클래스로서일반회원, 기업회원, 업무사용자의 비지니스로직 처리시 기타조건성 항을 구성한다.
 * 
 * @author 공통서비스 개발팀 조재영
 * @since 2009.04.10
 * @version 1.0
 * @see
 *
 *      <pre>
 * << 개정이력(Modification Information) >>
 *   
 *   수정일      수정자           수정내용
 *  -------    --------    ---------------------------
 *   2009.04.10  조재영          최초 생성
 *   2011.08.31  JJY            경량환경 템플릿 커스터마이징버전 생성
 *
 *      </pre>
 */
public class UserPrefVO extends UserVO implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8351243146238779165L;

	private String contentsSignature;
	private String themeMode;
	private String contentsSignatureWithoutHtml;

	public String getContentsSignature()
	{
		return contentsSignature;
	}

	public void setContentsSignature(String contentsSignature)
	{
		this.contentsSignature = contentsSignature;
	}

	public String getThemeMode()
	{
		return themeMode;
	}

	public void setThemeMode(String themeMode)
	{
		this.themeMode = themeMode;
	}

	public String getContentsSignatureWithoutHtml()
	{
		return contentsSignatureWithoutHtml;
	}

	public void setContentsSignatureWithoutHtml(String contentsSignatureWithoutHtml)
	{
		this.contentsSignatureWithoutHtml = contentsSignatureWithoutHtml;
	}


}
