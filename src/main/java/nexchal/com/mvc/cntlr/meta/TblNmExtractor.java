package nexchal.com.mvc.cntlr.meta;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.dao.meta.vo.TblCudVO;

/**
 * Create update delete 진행 시, 반드시 필요한 테이블명을 가져온다.
 * @author tonig
 *
 */
public class TblNmExtractor
{	
	/**
	 * paramKeyLst 에 있는 것을 활용하여 테이블 명을 가져온다.
	 * @param props
	 * @return
	 * @throws Exception
	 */
	public String extract(CommandProps props) throws Exception
	{
		Collection<TblCudVO> fieldLst = props.getCudInfoLst();		

		// TODO Auto-generated method stub
		if (fieldLst != null && fieldLst.size() > 0)
		{
			
			
			for(TblCudVO tmp : fieldLst)
			{			
				String tblNm = tmp.getTableName();
				return tblNm;
			}
			
		}
		// 없으면 예외를 발생한다.
		throw new Exception("Can't extract the tblName.");
		
	}
}
