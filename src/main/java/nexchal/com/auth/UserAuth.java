package nexchal.com.auth;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.builder.ToStringBuilder;

import nexchal.com.tree.TreeNode;

public class UserAuth implements TreeNode, Serializable
{	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7864728056805416987L;
	
	private String parentAuthorCode;
	
	
	private String ordr;
	private String authorNm;
	private String isLeaf;
	
	
	private String text;
	private String authorCode;
	private String authorDc;
	private String authorCreatDe;
	private String lvl;
	private String icon;
	
	public void setId(String id)
	{
		this.authorCode = id;
	}

	private List<TreeNode> children;

	@Override
	public List<TreeNode> getChildren()
	{
		// TODO Auto-generated method stub
		return children;
	}

	@Override
	public int isLeaf()
	{
		// TODO Auto-generated method stub		
		return Integer.parseInt(isLeaf);
	}

	@Override
	public TreeNode setLeaf(int iIsLeaf)
	{
		// TODO Auto-generated method stub
		isLeaf = String.valueOf(iIsLeaf);
		return this;
	}

	@Override
	public String getParentId()
	{
		// TODO Auto-generated method stub		
		return parentAuthorCode;
	}

	@Override
	public String getId()
	{
		// TODO Auto-generated method stub
		return authorCode;
	}

	@Override
	public UserAuth appendChildNode(TreeNode self)
	{
		// TODO Auto-generated method stub
		if (children == null)
			children = new ArrayList<TreeNode>();
		children.add(self);		
		return this;
	}

	public String getIs_leaf()
	{
		return isLeaf;
	}

	public void setIs_leaf(String is_leaf)
	{
		this.isLeaf = is_leaf;
	}

	public String getCode_order()
	{
		return ordr;
	}

	public void setCode_order(String code_order)
	{
		this.ordr = code_order;
	}



	public String toString()
	{
		return ToStringBuilder.reflectionToString(this);
	}

	public String getText()
	{
		return text;
	}

	public void setText(String text)
	{
		this.text = text;
	}

	public String getIcon() {
		return icon;
	}

	public void setIcon(String icon) {
		this.icon = icon;
	}
	
	@Override
	public boolean equals(Object obj)
	{
		// TODO Auto-generated method stub		
		if(obj instanceof TreeNode) 
			return isEqualsByTreeNode((TreeNode)obj);
		
		if(obj instanceof String) 
			return isEqualsByString((String)obj);	
		
		return false;
	}
	
	public boolean isEqualsByTreeNode(TreeNode objNode)
	{
		if(objNode == null) return false;
				
		Object srcId = objNode.getId();
		
		if(srcId == null) return false;
		
		return srcId.toString().equals(authorCode);
	}
	
	public boolean isEqualsByString(String srcId)
	{
		if(srcId == null) return false;
		return srcId.equals(authorCode);
	}

	/**
	 * @return the authorNm
	 */
	public String getAuthorNm()
	{
		return authorNm;
	}

	/**
	 * @param authorNm the authorNm to set
	 */
	public void setAuthorNm(String authorNm)
	{
		this.authorNm = authorNm;
	}

	/**
	 * @return the authorDc
	 */
	public String getAuthorDc()
	{
		return authorDc;
	}

	/**
	 * @param authorDc the authorDc to set
	 */
	public void setAuthorDc(String authorDc)
	{
		this.authorDc = authorDc;
	}

	/**
	 * @return the lvl
	 */
	public String getLvl()
	{
		return lvl;
	}

	/**
	 * @param lvl the lvl to set
	 */
	public void setLvl(String lvl)
	{
		this.lvl = lvl;
	}

	/**
	 * @return the authorCreatDe
	 */
	public String getAuthorCreatDe()
	{
		return authorCreatDe;
	}

	/**
	 * @param authorCreatDe the authorCreatDe to set
	 */
	public void setAuthorCreatDe(String authorCreatDe)
	{
		this.authorCreatDe = authorCreatDe;
	}

	@Override
	public UserAuth makeRootNode(String rootSeq)
	{
		// TODO Auto-generated method stub
		UserAuth node = new UserAuth();
		node.setId(rootSeq);
		return node;
	}
}
