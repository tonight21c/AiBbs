package nexchal.com.bbs;

import java.io.Serializable;
import java.util.List;

import nexchal.com.bbs.vo.BbsExtraField;
import nexchal.com.bbs.vo.BbsMasterOptnVO;
import nexchal.com.bbs.vo.BbsMasterVO;
import nexchal.com.bbs.vo.BbsUseVO;

public class BbsInfo implements Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = -6735945677149287405L;

	private final List<BbsExtraField> bbsExtraFieldLst;
	private final BbsMasterOptnVO bbsMasterOptnVO;
	private final BbsMasterVO bbsMasterVO;
	private final BbsUseVO bbsUseVO;

	public BbsInfo(final List<BbsExtraField> bbsExtraFieldLst, final BbsMasterOptnVO bbsMasterOptnVO, final BbsMasterVO bbsMasterVO, final BbsUseVO bbsUseVO)
	{
		this.bbsExtraFieldLst = bbsExtraFieldLst;
		this.bbsMasterOptnVO = bbsMasterOptnVO;
		this.bbsMasterVO = bbsMasterVO;
		this.bbsUseVO = bbsUseVO;
	}

	public List<BbsExtraField> getBbsExtraFieldLst()
	{
		return bbsExtraFieldLst;
	}

	public BbsMasterOptnVO getBbsMasterOptnVO()
	{
		return bbsMasterOptnVO;
	}

	public BbsMasterVO getBbsMasterVO()
	{
		return bbsMasterVO;
	}

	public BbsUseVO getBbsUseVO()
	{
		return bbsUseVO;
	}

}
