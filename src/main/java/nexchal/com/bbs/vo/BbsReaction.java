package nexchal.com.bbs.vo;

import java.io.Serializable;

/**
 * 게시판의 좋아요 및 싫어요 데이터를 담는 VO 클래스
 * 
 * @author tonig
 *
 */
public class BbsReaction extends BbsCommentReaction implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7216522648731803521L;

	private double stsfdgPt;
	private int userStsfdgPt;

	public double getStsfdgPt() {
		return stsfdgPt;
	}

	public void setStsfdgPt(int stsfdgPt) {
		this.stsfdgPt = stsfdgPt;
	}

	public int getUserStsfdgPt()
	{
		return userStsfdgPt;
	}

	public void setUserStsfdgPt(int userStsfdgPt)
	{
		this.userStsfdgPt = userStsfdgPt;
	}
}
