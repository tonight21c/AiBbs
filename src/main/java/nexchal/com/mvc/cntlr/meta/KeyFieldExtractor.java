package nexchal.com.mvc.cntlr.meta;

import java.util.Collection;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.meta.vo.TblCudVO;
import nexchal.com.util.StringUtil;

public class KeyFieldExtractor
{
	public String extract(CommandProps props) throws Exception
	{
		Collection<TblCudVO> paramKeyLst = props.getCudInfoLst();		

		if (paramKeyLst != null && paramKeyLst.size() > 0)
		{
//				sql.WHERE(DEFAULT_WHERE_EXP);
			for (TblCudVO expMap : paramKeyLst)
			{

				String paramKey = StringUtil.isNullToString(expMap.getColumnName());
				String key_field_yn = StringUtil.isNullToString(expMap.getKeyFieldYn());

				if ("Y".equals(key_field_yn))
				{
					return paramKey;
				}
			}
		} 
		
		
		throw new Exception("No key fields");

		
	}
}
