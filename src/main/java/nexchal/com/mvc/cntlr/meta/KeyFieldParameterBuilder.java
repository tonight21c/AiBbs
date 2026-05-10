package nexchal.com.mvc.cntlr.meta;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.meta.vo.TblCudVO;
import nexchal.com.util.StringUtil;

public class KeyFieldParameterBuilder
{
	public String build(CommandProps props) throws Exception
	{
		Collection<TblCudVO> paramKeyLst = props.getCudInfoLst();
		Map<String, Object> paramMap = props.getParamMap();
		List<String> param = new ArrayList<String>();

		if (paramKeyLst != null && paramKeyLst.size() > 0)
		{
//				sql.WHERE(DEFAULT_WHERE_EXP);
			for (TblCudVO expMap : paramKeyLst)
			{

				String paramKey = StringUtil.isNullToString(expMap.getColumnName());
				String key_field_yn = StringUtil.isNullToString(expMap.getKeyFieldYn());

				if ("Y".equals(key_field_yn))
				{
					param.add(paramKey + "=" + paramMap.get(paramKey));
				}
			}
			return String.join("&", param);
		}
		throw new Exception("No key fields");
	}
}
