package nexchal.com.dao.command;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;

import nexchal.com.dao.meta.vo.BoolExp;
import nexchal.com.dao.meta.vo.TblCudVO;
import nexchal.com.dao.meta.vo.OrderByExp;
import nexchal.com.dao.meta.vo.ParamKey;

public class CommandProps implements Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 3817944010773924597L;
	private String alias;
	private String tblName;
	private Collection<String> columnNameLst;
	private Collection<BoolExp> whereExpLst;
	private Collection<OrderByExp> orderLst;
	private String offsetCount;
	private HttpServletRequest request;
	private boolean distinct;

	/**
	 * select 시 - tb_meta_url_sql_mapper_param 에 저장되어 있는 데이터를 활용한다. update , delete
	 * 시 - tb_meta_url_tbl_cud_info 에 저장되어 잇는 데이터를 활용한다.
	 */
	private Collection<ParamKey> paramKeyLst;
	private String columnName;
	
	private Collection<TblCudVO> cudInfoLst;
	
	private Object paramObj;
	
	/**
	 * 페이징 데이터 쿼리 수행하기 위한 조치
	 */
	private PaginationInfo paginationInfo;
	
	

	private Map<String, Object> paramMap;

	public String getAlias()
	{
		return alias;
	}

	public CommandProps setAlias(String alias)
	{
		this.alias = alias;
		return this;
	}

	public String getTblName()
	{
		return tblName;
	}

	public CommandProps setTblName(String tblName)
	{
		this.tblName = tblName;
		return this;
	}

	public Collection<String> getColumnNameLst()
	{
		return columnNameLst;
	}

	public CommandProps setColumnNameLst(Collection<String> columnNameLst)
	{
		this.columnNameLst = columnNameLst;
		return this;
	}

	public Collection<BoolExp> getWhereExpLst()
	{
		return whereExpLst;
	}

	public CommandProps setWhereExpLst(Collection<BoolExp> whereExpLst)
	{
		this.whereExpLst = whereExpLst;
		return this;
	}

	public Collection<OrderByExp> getOrderLst()
	{
		return orderLst;
	}

	public CommandProps setOrderLst(Collection<OrderByExp> orderLst)
	{
		this.orderLst = orderLst;
		return this;
	}

	public String getOffsetCount()
	{
		return offsetCount;
	}

	public CommandProps setOffsetCount(String offsetCount)
	{
		this.offsetCount = offsetCount;
		return this;
	}

	public Collection<ParamKey> getParamKeyLst()
	{
		return paramKeyLst;
	}

	public CommandProps setParamKeyLst(Collection<ParamKey> paramKeyLst)
	{
		this.paramKeyLst = paramKeyLst;
		return this;
	}

	public String getColumnName()
	{
		return columnName;
	}

	public CommandProps setColumnName(String columnName)
	{
		this.columnName = columnName;
		return this;
	}

	public Collection<TblCudVO> getCudInfoLst()
	{
		return cudInfoLst;
	}

	public CommandProps setCudInfoLst(Collection<TblCudVO> cudInfoLst)
	{
		this.cudInfoLst = cudInfoLst;
		return this;
	}

	public Map<String, Object> getParamMap()
	{
		return paramMap;
	}

	public CommandProps setParamMap(Map<String, Object> paramMap)
	{
		this.paramMap = paramMap;
		return this;
	}

	public PaginationInfo getPaginationInfo()
	{
		return paginationInfo;
	}

	public CommandProps setPaginationInfo(PaginationInfo paginationInfo)
	{
		this.paginationInfo = paginationInfo;
		return this;
	}

	public Object getParamObj()
	{
		return paramObj;
	}

	public void setParamObj(Object paramObj)
	{
		this.paramObj = paramObj;
	}
	

	private Map<String, String> nextSequence;

	public Map<String, String> getNextSequence()
	{
		return nextSequence;
	}

	public CommandProps setNextSequence(Map<String, String> nextSequence)
	{
		this.nextSequence = nextSequence;
		return this;
	}

	public HttpServletRequest getRequest()
	{
		return request;
	}

	public CommandProps setRequest(HttpServletRequest request)
	{
		this.request = request;
		return this;
	}

	public boolean isDistinct()
	{
		return distinct;
	}

	public CommandProps setDistinct(boolean distinct)
	{
		this.distinct = distinct;
		return this;
	}

}
