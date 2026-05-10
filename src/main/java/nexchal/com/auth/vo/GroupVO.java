package nexchal.com.auth.vo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


import nexchal.com.data.vo.CommonDataVO;
import nexchal.com.tree.TreeNode;

public class GroupVO extends CommonDataVO implements Serializable, TreeNode
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2831692516908644244L;

	private String groupId;
	private String groupNm;
	private String groupCreatDe;
	private String groupDc;
	private String menuNo;
	private String upperGroupId;
	private int isLeaf;
	private String lvl;
	private String groupOrdr;
	
	private List<TreeNode> _children;

	public String getGroupId()
	{
		return groupId;
	}

	public void setGroupId(String groupId)
	{
		this.groupId = groupId;
	}

	public String getGroupNm()
	{
		return groupNm;
	}

	public void setGroupNm(String groupNm)
	{
		this.groupNm = groupNm;
	}

	public String getGroupCreatDe()
	{
		return groupCreatDe;
	}

	public void setGroupCreatDe(String groupCreatDe)
	{
		this.groupCreatDe = groupCreatDe;
	}

	public String getGroupDc()
	{
		return groupDc;
	}

	public void setGroupDc(String groupDc)
	{
		this.groupDc = groupDc;
	}

	public String getMenuNo()
	{
		return menuNo;
	}

	public void setMenuNo(String menuNo)
	{
		this.menuNo = menuNo;
	}

	public String getUpperGroupId()
	{
		return upperGroupId;
	}

	public void setUpperGroupId(String upperGroupId)
	{
		this.upperGroupId = upperGroupId;
	}

	@Override
	public List<TreeNode> getChildren()
	{
		// TODO Auto-generated method stub
		return _children;
	}

	@Override
	public int isLeaf()
	{
		// TODO Auto-generated method stub
		return getIsLeaf();
	}

	@Override
	public TreeNode setLeaf(int isLeaf)
	{
		// TODO Auto-generated method stub
		return setIsLeaf(isLeaf);
	}

	@Override
	public Object getParentId()
	{
		// TODO Auto-generated method stub
		return getUpperGroupId();
	}

	@Override
	public Object getId()
	{
		// TODO Auto-generated method stub
		return getGroupId();
	}

	@Override
	public TreeNode appendChildNode(TreeNode child)
	{
		// TODO Auto-generated method stub
		if (_children == null)
			_children = new ArrayList<TreeNode>();
		_children.add(child);	
		return this;
	}

	@Override
	public GroupVO makeRootNode(String rootSeq)
	{
		// TODO Auto-generated method stub
		GroupVO rootNode = new GroupVO();
		rootNode.setGroupId(rootSeq);
		return rootNode;
	}

	public int getIsLeaf()
	{
		return isLeaf;
	}

	public GroupVO setIsLeaf(int isLeaf)
	{
		this.isLeaf = isLeaf;
		return this;
	}

	public String getLvl()
	{
		return lvl;
	}

	public void setLvl(String lvl)
	{
		this.lvl = lvl;
	}

	public String getGroupOrdr()
	{
		return groupOrdr;
	}

	public void setGroupOrdr(String groupOrdr)
	{
		this.groupOrdr = groupOrdr;
	}
}
