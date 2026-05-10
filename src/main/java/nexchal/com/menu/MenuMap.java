package nexchal.com.menu;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


import nexchal.com.tree.TreeNode;

/** 
 * 메뉴목록관리 처리를 위한 VO 클래스르를 정의한다
 * @author 개발환경 개발팀 이용
 * @since 2009.06.01
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *   
 *   수정일      수정자           수정내용
 *  -------    --------    ---------------------------
 *   2009.03.20  이  용          최초 생성
 *   2011.08.31  JJY            경량환경 템플릿 커스터마이징버전 생성 
 *
 * </pre>
 */

public class MenuMap extends HashMap<String,Object> implements TreeNode, Serializable, Cloneable
{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 8720159642225958629L;
	
	/**
	 * , MENU_NO as menuNo
			, MENU_ORDR as menuOrdr
			, PROGRM_FILE_NM as progrmFileNm
			, UPPER_MENU_NO as upperMenuNo
			, MENU_NM as menuNm
			, MENU_DC as menuDc
			, MENU_NM AS text
			, UPPER_MENU_NO as upperMenuId
			, DECODE(connect_by_isleaf, 0, '0', 1, '1' ) AS isLeaf
	 */
	
		
//	public MenuMap(String upperMenuNo, String menuNo, String menuOrder, String menuNm, int isLeaf )
//	{		
//		this.put("upperMenuNo", upperMenuNo);
//		this.put("menuNo", menuNo);
//		this.put("menuOrder", menuOrder);
//		this.put("menuNm", menuNm);
//		this.put("isLeaf", isLeaf);
//	}	
	
	@Override
	public MenuMap clone()
	{
		// TODO Auto-generated method stub
		return (MenuMap)super.clone();
	}

	@Override
	public List<MenuMap> getChildren() 
	{
		// TODO Auto-generated method stub		
		
		Object mapChildren = this.get("_children");
		
		return (mapChildren != null ? (List<MenuMap>)mapChildren : (new ArrayList<MenuMap>()) );
		
		
	}

	@Override
	public int isLeaf()
	{
		// TODO Auto-generated method stub		
		Object oIsLeaf = this.get("isLeaf");
		if(oIsLeaf == null) return 0;
		return Integer.parseInt(oIsLeaf.toString());
	}

	@Override
	public TreeNode setLeaf(int isLeaf)
	{
		// TODO Auto-generated method stub
		String sIsLeaf = String.valueOf(isLeaf);
		this.put("isLeaf", sIsLeaf);
		return this;
	}

	@Override
	public String getParentId()
	{
		// TODO Auto-generated method stub		
		Object upperMenuId = this.get("upperMenuNo");
		return String.valueOf(upperMenuId);
	}

	@Override
	public String getId()
	{
		// TODO Auto-generated method stub
		Object menuNo = this.get("menuNo");
		return String.valueOf(menuNo);
	}

	@Override
	public MenuMap appendChildNode(TreeNode self)
	{
		// TODO Auto-generated method stub
		Object _children = this.get("_children");
		List<TreeNode> _lChildren = null;
		
//		System.out.println("this obj : " + this);
		
		boolean hasNochildren = false;
		
		//System.out.println("_children: " + _children);
		
		if (_children == null)
		{
			hasNochildren = true;
			_lChildren = new ArrayList<TreeNode>();		
			//System.out.println("_lChildren initialized");
			//System.out.println("_lChildren : " + _lChildren);
			
		}
		else if (_children instanceof List)
		{
			//System.out.println("passed instanceof : " + _children);
			_lChildren = (List<TreeNode>)(_children);
		}
		
		//System.out.println("_lChildren : " + _lChildren);
			
		_lChildren.add(self);		
		if(hasNochildren) this.put("_children", _lChildren);
		return this;
	}

	@Override
	public MenuMap makeRootNode(String rootSeq)
	{
		// TODO Auto-generated method stub
		MenuMap rootNode= new MenuMap();
		rootNode.put("menuId", rootSeq);
		rootNode.put("menuNo", rootSeq);
		return rootNode;
	}

	

   /**
	 * 
	 */


 
	

	
}