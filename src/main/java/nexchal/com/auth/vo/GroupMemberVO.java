package nexchal.com.auth.vo;

import java.io.Serializable;

public class GroupMemberVO extends GroupVO implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8643693487381001951L;

	private String userId;
	private String userNm;
	private String creatDe;
	private String esntlId;
	private String groupMemberSq;
	private String authorCode;

	public String getUserId()
	{
		return userId;
	}

	public void setUserId(String userId)
	{
		this.userId = userId;
	}

	public String getUserNm()
	{
		return userNm;
	}

	public void setUserNm(String userNm)
	{
		this.userNm = userNm;
	}

	public String getCreatDe()
	{
		return creatDe;
	}

	public void setCreatDe(String creatDe)
	{
		this.creatDe = creatDe;
	}

	public String getGroupMemberSq()
	{
		return groupMemberSq;
	}

	public void setGroupMemberSq(String groupMemberSq)
	{
		this.groupMemberSq = groupMemberSq;
	}

	public String getEsntlId()
	{
		return esntlId;
	}

	public void setEsntlId(String esntlId)
	{
		this.esntlId = esntlId;
	}

	public String getAuthorCode()
	{
		return authorCode;
	}

	public void setAuthorCode(String authorCode)
	{
		this.authorCode = authorCode;
	}

}
