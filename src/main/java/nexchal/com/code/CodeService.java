package nexchal.com.code;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * maven 내 의존 설정해야 함!!
 */
import org.json.JSONArray;
import org.springframework.cache.annotation.Cacheable;

import nexchal.com.context.BeanFinder;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.dao.command.CommandProps;
import nexchal.com.dao.command.SqlComConst;
import nexchal.com.dao.meta.vo.OrderByExp;
import nexchal.com.dao.meta.vo.ParamKey;
import nexchal.com.service.AbstractService;
import nexchal.com.tree.TreeBuilder;
import nexchal.com.tree.TreeNode;
import nexchal.com.var.MetaDataConf;

/**
 * 
 * @author tonig
 *
 */
public class CodeService extends AbstractService
{
	
	
	public CodeService(HttpServletRequest request, NcAbstractDAO dao)
	{
		super(request, dao);
		// TODO Auto-generated constructor stub
	}

	public static String SELECT_CODE_TREE_SQL_ID = "codeDao.selectCodeTree";

	
	@Cacheable(value="CodeDetailLst", key = "{#codeId}")	
	public Collection<Map<String, Object>> codeList(String codeId) throws Exception
	{
		Map<String, Object> infoParamMap = new LinkedHashMap<String, Object>();
		infoParamMap.put("CODE_ID", codeId);	
		
		List<ParamKey> columnLstSelectParamKey = new ArrayList<ParamKey>();
		
		columnLstSelectParamKey.add(new ParamKey("CODE_ID", "=" , "CODE_ID" , "AND"));
		columnLstSelectParamKey.add(new ParamKey("CODE", "!=" , "CODE" , "AND"));		
		
		List<OrderByExp> orderLst = new ArrayList<OrderByExp>();
		
		orderLst.add(new OrderByExp("code_id" , "asc"));
		orderLst.add(new OrderByExp("code_ordr" , "asc"));
		
		CommandProps props = new CommandProps()
				.setTblName(MetaDataConf.CODE_TABLE_NAME)
				.setParamMap(infoParamMap)
				.setParamKeyLst(columnLstSelectParamKey)
				.setOrderLst(orderLst);

		// table 목록 가져오기 dao.create
		List<Map<String, Object>> tblLst = dao.createFullSelectCommand(props).execute();
		return tblLst;
	}

	/**
	 * code 계층 구조를 담는 json string 을 리턴한다.
	 * @param Url
	 * @return
	 * @throws Exception
	 */
	public String codeTree(String Url) throws Exception
	{
		Map<String, Object> whereMap = new LinkedHashMap<String, Object>();

		whereMap.put("URL", Url);

		List<Code> codeLst = dao.selectList(SELECT_CODE_TREE_SQL_ID, whereMap);
		codeLst = buildCodeTree(codeLst);		
		JSONArray ja = new JSONArray(codeLst);

		return ja.toString();

	}

	/**
	 * 코드 계층 리스트를 만든다.
	 * @param tblLst
	 * @return
	 */
	public List<Code> buildCodeTree(List<Code> codeLst)
	{
		TreeBuilder<Code> builder = new TreeBuilder<>(codeLst, "0");
		return builder.build();		
	}

	public String codeName(String codeId, String codeValue)
	{
		return null;
	}

	
}
