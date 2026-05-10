package nexchal.com.bbs.vo;

import java.io.Serializable;

public class BbsVO extends BbsMasterVO implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5170299464555709582L;

	private String nttId;

	private String nttNo;
	private String nttSj;
	private String nttCn;
	private String answerAt;
	private String parntscttNo;
	private String answerLc;
	private String sortOrdr;
	private String rdcnt;
	private String nttCnWithoutHtml;

	private String ntceBgnde;
	private String ntceEndde;
	
	private String FROMntceBgndeTOntceEndde;
	
	private String ntcrId;
	private String ntcrNm;
	private String password;
	private String atchFileId;
	private String blogId;
	private String modifyAtchFileId;
	private String secretYn;
	private String category;
	private String topYn;
	
	private String ntcrNickname;
	
	private String clientIp;

	public String getNttId()
	{
		return nttId;
	}

	public void setNttId(String nttId)
	{
		this.nttId = nttId;
	}

	public String getNttNo()
	{
		return nttNo;
	}

	public void setNttNo(String nttNo)
	{
		this.nttNo = nttNo;
	}

	public String getNttSj()
	{
		return nttSj;
	}

	public void setNttSj(String nttSj)
	{
		this.nttSj = nttSj;
	}

	public String getNttCn()
	{
		return nttCn;
	}

	public void setNttCn(String nttCn)
	{
		this.nttCn = nttCn;
	}

	public String getAnswerAt()
	{
		return answerAt;
	}

	public void setAnswerAt(String answerAt)
	{
		this.answerAt = answerAt;
	}

	public String getParntscttNo()
	{
		return parntscttNo;
	}

	public void setParntscttNo(String parntscttNo)
	{
		this.parntscttNo = parntscttNo;
	}

	public String getAnswerLc()
	{
		return answerLc;
	}

	public void setAnswerLc(String answerLc)
	{
		this.answerLc = answerLc;
	}

	public String getSortOrdr()
	{
		return sortOrdr;
	}

	public void setSortOrdr(String sortOrdr)
	{
		this.sortOrdr = sortOrdr;
	}

	public String getRdcnt()
	{
		return rdcnt;
	}

	public void setRdcnt(String rdcnt)
	{
		this.rdcnt = rdcnt;
	}

	public String getNtceBgnde()
	{
		return ntceBgnde;
	}

	public void setNtceBgnde(String ntceBgnde)
	{
		this.ntceBgnde = ntceBgnde;
	}

	public String getNtceEndde()
	{
		return ntceEndde;
	}

	public void setNtceEndde(String ntceEndde)
	{
		this.ntceEndde = ntceEndde;
	}

	public String getNtcrId()
	{
		return ntcrId;
	}

	public void setNtcrId(String ntcrId)
	{
		this.ntcrId = ntcrId;
	}

	public String getNtcrNm()
	{
		return ntcrNm;
	}

	public void setNtcrNm(String ntcrNm)
	{
		this.ntcrNm = ntcrNm;
	}

	public String getPassword()
	{
		return password;
	}

	public void setPassword(String password)
	{
		this.password = password;
	}

	public String getAtchFileId()
	{
		return atchFileId;
	}

	public void setAtchFileId(String atchFileId)
	{
		this.atchFileId = atchFileId;
	}

	public String getBlogId()
	{
		return blogId;
	}

	public void setBlogId(String blogId)
	{
		this.blogId = blogId;
	}

	public String getModifyAtchFileId()
	{
		return modifyAtchFileId;
	}

	public void setModifyAtchFileId(String modifyAtchFileId)
	{
		this.modifyAtchFileId = modifyAtchFileId;
	}

	public String getSecretYn()
	{
		return secretYn;
	}

	public void setSecretYn(String secretYn)
	{
		this.secretYn = secretYn;
	}

	public String getFROMntceBgndeTOntceEndde()
	{
		return FROMntceBgndeTOntceEndde;
	}

	public void setFROMntceBgndeTOntceEndde(String fROMntceBgndeTOntceEndde)
	{
		FROMntceBgndeTOntceEndde = fROMntceBgndeTOntceEndde;
	}

	public String getCategory()
	{
		return category;
	}

	public void setCategory(String category)
	{
		this.category = category;
	}

	public String getTopYn()
	{
		return topYn;
	}

	public void setTopYn(String hotYn)
	{
		this.topYn = hotYn;
	}

	public String getNtcrNickname()
	{
		return ntcrNickname;
	}

	public void setNtcrNickname(String ntcrNickname)
	{
		this.ntcrNickname = ntcrNickname;
	}

	public String getClientIp()
	{
		return clientIp;
	}

	public void setClientIp(String clientIp)
	{
		this.clientIp = clientIp;
	}

	public String getNttCnWithoutHtml()
	{
		return nttCnWithoutHtml;
	}

	public void setNttCnWithoutHtml(String nttCnWithoutHtml)
	{
		this.nttCnWithoutHtml = nttCnWithoutHtml;
	}

}
