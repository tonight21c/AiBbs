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
public class UserVO extends ProgrmVO implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5724879223269734701L;

	private String userId;
	private String orgnztId;
	private String userNm;
	private String password;
	private String emplNo;
	private String ihidnum;
	private String sexdstnCode;
	private String brthdy;
	private String fxnum;
	private String houseAdres;
	private String passwordHint;
	private String passwordCnsr;
	private String houseEndTelno;
	private String areaNo;
	private String detailAdres;
	private String zip;
	private String offmTelno;
	private String mbtlnum;
	private String emailAdres;
	private String ofcpsNm;
	private String houseMiddleTelno;
	private String pstinstCode;
	private String userSttusCode;
	private String esntlId;
	private String crtfcDnValue;
	private String sbscrbDe;
	private String nickname;

	public String getUserId()
	{
		return userId;
	}

	public void setUserId(String userId)
	{
		this.userId = userId;
	}

	public String getOrgnztId()
	{
		return orgnztId;
	}

	public void setOrgnztId(String orgnztId)
	{
		this.orgnztId = orgnztId;
	}

	public String getUserNm()
	{
		return userNm;
	}

	public void setUserNm(String userNm)
	{
		this.userNm = userNm;
	}

	public String getPassword()
	{
		return password;
	}

	public void setPassword(String password)
	{
		this.password = password;
	}

	public String getEmplNo()
	{
		return emplNo;
	}

	public void setEmplNo(String emplNo)
	{
		this.emplNo = emplNo;
	}

	public String getIhidnum()
	{
		return ihidnum;
	}

	public void setIhidnum(String ihidnum)
	{
		this.ihidnum = ihidnum;
	}

	public String getSexdstnCode()
	{
		return sexdstnCode;
	}

	public void setSexdstnCode(String sexdstnCode)
	{
		this.sexdstnCode = sexdstnCode;
	}

	public String getBrthdy()
	{
		return brthdy;
	}

	public void setBrthdy(String brthdy)
	{
		this.brthdy = brthdy;
	}

	public String getFxnum()
	{
		return fxnum;
	}

	public void setFxnum(String fxnum)
	{
		this.fxnum = fxnum;
	}

	public String getHouseAdres()
	{
		return houseAdres;
	}

	public void setHouseAdres(String houseAdres)
	{
		this.houseAdres = houseAdres;
	}

	

	public String getPasswordCnsr()
	{
		return passwordCnsr;
	}

	public void setPasswordCnsr(String passwordCnsr)
	{
		this.passwordCnsr = passwordCnsr;
	}

	public String getHouseEndTelno()
	{
		return houseEndTelno;
	}

	public void setHouseEndTelno(String houseEndTelno)
	{
		this.houseEndTelno = houseEndTelno;
	}

	public String getAreaNo()
	{
		return areaNo;
	}

	public void setAreaNo(String areaNo)
	{
		this.areaNo = areaNo;
	}

	public String getDetailAdres()
	{
		return detailAdres;
	}

	public void setDetailAdres(String detailAdres)
	{
		this.detailAdres = detailAdres;
	}

	public String getZip()
	{
		return zip;
	}

	public void setZip(String zip)
	{
		this.zip = zip;
	}

	public String getOffmTelno()
	{
		return offmTelno;
	}

	public void setOffmTelno(String offmTelno)
	{
		this.offmTelno = offmTelno;
	}

	public String getMbtlnum()
	{
		return mbtlnum;
	}

	public void setMbtlnum(String mbtlnum)
	{
		this.mbtlnum = mbtlnum;
	}

	public String getEmailAdres()
	{
		return emailAdres;
	}

	public void setEmailAdres(String emailAdres)
	{
		this.emailAdres = emailAdres;
	}

	public String getOfcpsNm()
	{
		return ofcpsNm;
	}

	public void setOfcpsNm(String ofcpsNm)
	{
		this.ofcpsNm = ofcpsNm;
	}

	public String getHouseMiddleTelno()
	{
		return houseMiddleTelno;
	}

	public void setHouseMiddleTelno(String houseMiddleTelno)
	{
		this.houseMiddleTelno = houseMiddleTelno;
	}

	public String getPstinstCode()
	{
		return pstinstCode;
	}

	public void setPstinstCode(String pstinstCode)
	{
		this.pstinstCode = pstinstCode;
	}

	public String getUserSttusCode()
	{
		return userSttusCode;
	}

	public void setUserSttusCode(String userSttusCode)
	{
		this.userSttusCode = userSttusCode;
	}



	public String getCrtfcDnValue()
	{
		return crtfcDnValue;
	}

	public void setCrtfcDnValue(String crtfcDnValue)
	{
		this.crtfcDnValue = crtfcDnValue;
	}

	public String getSbscrbDe()
	{
		return sbscrbDe;
	}

	public void setSbscrbDe(String sbscrbDe)
	{
		this.sbscrbDe = sbscrbDe;
	}

	public String getPasswordHint()
	{
		return passwordHint;
	}

	public void setPasswordHint(String passwordHint)
	{
		this.passwordHint = passwordHint;
	}

	public String getEsntlId()
	{
		return esntlId;
	}

	public void setEsntlId(String esntlId)
	{
		this.esntlId = esntlId;
	}

	public String getNickname()
	{
		return nickname;
	}

	public void setNickname(String nickname)
	{
		this.nickname = nickname;
	}

}
