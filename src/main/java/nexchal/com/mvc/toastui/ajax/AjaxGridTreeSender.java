package nexchal.com.mvc.toastui.ajax;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import nexchal.com.api.DtlJsonServletWriter;
import nexchal.com.auth.vo.GroupVO;
import nexchal.com.dao.NcAbstractDAO;
import nexchal.com.mvc.cntlr.CntlrCom;

import nexchal.com.mvc.data.DataProcess;
import nexchal.com.mvc.data.ReadingCommandResultBuilder;
import nexchal.com.mvc.data.ReadingMapperResultBuilder;
import nexchal.com.mvc.data.SqlRunResult;
import nexchal.com.toast.grid.vo.ToastGridData;
import nexchal.com.toast.grid.vo.ToastGridPagination;
import nexchal.com.toast.grid.vo.ToastGridResult;
import nexchal.com.tree.TreeBuilder;
import nexchal.com.tree.TreeNode;

public class AjaxGridTreeSender extends DataProcess 
{
	private static final Logger logger = LoggerFactory.getLogger(AjaxGridTreeSender.class);
	/**
	 * 
	 * @param controller
	 */
	public AjaxGridTreeSender(CntlrCom controller)
	{
		super(controller);
	
	}
	
	
	/**
	 * json 데이터를 만들어서 보낸다.
	 * @param retData json 으로 인코딩할 실 데이터 목록(list나 다양한 collection 으로 보내면 자동으로 json 인코딩 한다.
	 * @param pageIndex 페이징 인덱스
	 * @param totalData 총 데이터 갯수(Integer 로 되어 이어 바로 파싱 할 수 있다.
	 */
	public void send(Map<String, Object> paramMap) throws Exception	
	{			
		logger.info( this.getClass() + "::send run");		
		HttpServletResponse response = controller.getResponse();
		
		
		ReadingMapperResultBuilder builder1 = new ReadingMapperResultBuilder(this);		
		List<SqlRunResult> resultLst = builder1.build(paramMap);
		
		ReadingCommandResultBuilder builder2 = new ReadingCommandResultBuilder(this);		
		resultLst.addAll(builder2.build(paramMap));
		
		
		
		
		DtlJsonServletWriter dtlWriter = new DtlJsonServletWriter();

		// 해당 url 에 맞는 tbl 목록을 가져와서 반복하여 데이터를 가져온다.
		if (resultLst != null) // 쿼리결과가 없을 경우
		{
			for (SqlRunResult tmp : resultLst) // 쿼리 결과별로 한번씩 돌아가면서 수행을 한다.
			{								
				List<TreeNode> data = (List<TreeNode>)tmp.getData();
								
				TreeBuilder<TreeNode> builder = new  TreeBuilder<>(data, "0");
				List<? extends TreeNode> treeLst =  builder.build();
				
				System.out.println("treeLst : " + treeLst);
				
				
				ToastGridData gridData = new ToastGridData(treeLst, null);
				ToastGridResult result = new ToastGridResult(true, "R", gridData);
				
				dtlWriter.write(result, response);
			}
		}
		logger.info( this.getClass() + "::send end");
	}

}
