package nexchal.com.bbs.vo;

import java.io.Serializable;

/**
 * 댓글의 좋아요 및 싫어요 데이터를 담는 VO 클래스
 * @author tonig
 *
 */
public class BbsCommentReaction extends BbsComment implements Serializable
{

	private static final long serialVersionUID = 5812425735302796404L;
	
	private String voteType;
	private String userId;
	private String userNm;	

	public String getUserNm()
	{
		return userNm;
	}

	public void setUserNm(String userNm)
	{
		this.userNm = userNm;
	}

	public String getUserId()
	{
		return userId;
	}

	public void setUserId(String userId)
	{
		this.userId = userId;
	}

	public String getVoteType() {
		return voteType;
	}

	public void setVoteType(String voteType) {
		this.voteType = voteType;
	}

}
