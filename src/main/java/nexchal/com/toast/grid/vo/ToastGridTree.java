package nexchal.com.toast.grid.vo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import nexchal.com.tree.TreeNode;

public class ToastGridTree extends HashMap<String,Object> implements TreeNode, Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1489034916826495643L;

	@Override
	public List<ToastGridTree> getChildren()
	{
		// TODO Auto-generated method stub
		Object mapChildren = this.get("_children");
		
		return (mapChildren != null ? (List<ToastGridTree>)mapChildren : (new ArrayList<ToastGridTree>()) );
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
	public Object getParentId()
	{
		// TODO Auto-generated method stub
		Object parentId = this.get("upperId");
		return String.valueOf(parentId);
	}

	@Override
	public Object getId()
	{
		// TODO Auto-generated method stub
		Object id = this.get("id");
		return String.valueOf(id);
	}

	@Override
	public ToastGridTree appendChildNode(TreeNode self)
	{
		// TODO Auto-generated method stub
		Object _children = this.get("_children");
		List<ToastGridTree> _lChildren = null;
		
//		System.out.println("this obj : " + this);
		
		boolean hasNochildren = false;
		
		//System.out.println("_children: " + _children);
		
		if (_children == null)
		{
			hasNochildren = true;
			_lChildren = new ArrayList<ToastGridTree>();		
			//System.out.println("_lChildren initialized");
			//System.out.println("_lChildren : " + _lChildren);
			
		}
		else if (_children instanceof List)
		{
			//System.out.println("passed instanceof : " + _children);
			_lChildren = (List<ToastGridTree>)(_children);
		}
		
		//System.out.println("_lChildren : " + _lChildren);
			
		_lChildren.add((ToastGridTree)self);		
		if(hasNochildren) this.put("_children", _lChildren);
		return this;
	}

	@Override
	public ToastGridTree makeRootNode(String rootSeq)
	{
		// TODO Auto-generated method stub
		ToastGridTree rootNode= new ToastGridTree();
		rootNode.put("id", rootSeq);		
		return rootNode;
	}
	
}
