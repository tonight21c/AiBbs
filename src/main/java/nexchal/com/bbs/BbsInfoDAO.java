package nexchal.com.bbs;

import java.util.List;
import java.util.Map;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

import egovframework.com.cmm.BizinfoContext;
import nexchal.com.bbs.vo.BbsExtraField;
import nexchal.com.bbs.vo.BbsMasterOptnVO;
import nexchal.com.bbs.vo.BbsMasterVO;
import nexchal.com.bbs.vo.BbsUseVO;
import nexchal.com.var.MetaDataConf;

@Repository("bbsInfoDAO")
public class BbsInfoDAO extends BizinfoContext
{
	@Cacheable(value="BbsMaster", key="{#params}")
	public BbsMasterVO selectBbsMasterVO(Map<String,Object> params)
	{
		return dao.selectOne(MetaDataConf.SELECT_BBS_MASTER_DETAIL_ID, params);
	}
	
	@Cacheable(value="BbsMasterOptn", key="{#params}")
	public BbsMasterOptnVO selectBbsMasterOptnVO(Map<String,Object> params)
	{
		return dao.selectOne(MetaDataConf.SELECT_BBS_MASTER_OPTN_DETAIL_ID, params);
	}
	
	@Cacheable(value="BbsUse", key="{#params}")
	public BbsUseVO selectBbsUseVO(Map<String,Object> params)
	{
		return dao.selectOne(MetaDataConf.SELECT_BBS_USE_DETAIL_ID, params);
	}
	
	@Cacheable(value="BbsExtraFieldLst", key="{#params}")
	public List<BbsExtraField> selectBbsExtraFieldLst(Map<String,Object> params)
	{
		return dao.selectList(MetaDataConf.SELECT_BBS_EXTRA_FIELD_LST_ID, params);
	}
	
	
}
