package nexchal.com.bbs.vo;

import java.io.Serializable;

public class BbsComment extends BbsVO implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 5170299464555709582L;

	private String answerNo;
	private String wrterId;
	private String wrterNm;
	private String answer;
	private int answerCnt;
	private String parentAnswerNo;
	private String likeYn;
	private String dislikeYn;
	private int likeCnt;
	private int dislikeCnt;

	public String getAnswerNo()
	{
		return answerNo;
	}

	public void setAnswerNo(String answerNo)
	{
		this.answerNo = answerNo;
	}

	public String getWrterId()
	{
		return wrterId;
	}

	public void setWrterId(String wrterId)
	{
		this.wrterId = wrterId;
	}

	public String getWrterNm()
	{
		return wrterNm;
	}

	public void setWrterNm(String wrterNm)
	{
		this.wrterNm = wrterNm;
	}

	public String getAnswer()
	{
		return answer;
	}

	public void setAnswer(String answer)
	{
		this.answer = answer;
	}

	public int getAnswerCnt()
	{
		return answerCnt;
	}

	public void setAnswerCnt(int answerCnt)
	{
		this.answerCnt = answerCnt;
	}

	public String getParentAnswerNo()
	{
		return parentAnswerNo;
	}

	public void setParentAnswerNo(String parentAnswerNo)
	{
		this.parentAnswerNo = parentAnswerNo;
	}

	public String getLikeYn() {
		return likeYn;
	}

	public void setLikeYn(String likeYn) {
		this.likeYn = likeYn;
	}

	public String getDislikeYn() {
		return dislikeYn;
	}

	public void setDislikeYn(String dislikeYn) {
		this.dislikeYn = dislikeYn;
	}

	public int getLikeCnt() {
		return likeCnt;
	}

	public void setLikeCnt(int likeCnt) {
		this.likeCnt = likeCnt;
	}

	public int getDislikeCnt() {
		return dislikeCnt;
	}

	public void setDislikeCnt(int dislikeCnt) {
		this.dislikeCnt = dislikeCnt;
	}

}
