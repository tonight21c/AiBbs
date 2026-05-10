package nexchal.com.code;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.builder.ToStringBuilder;

import nexchal.com.tree.TreeNode;

public class Code implements TreeNode, Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1910451889324000230L;
	private String code_tree_seq_no;
	private String parent_code_tree_seq_no;
	private String code_id;
	private String code;
	private String code_ordr;
	private String kor_name;
	private String is_leaf;
	private String ins_url;
	private String upd_url;
	private String text;
	private String id;
	private String icon;	
	
	public void setId(String id)
	{
		this.id = id;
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
		return Integer.parseInt(is_leaf);
	}

	@Override
	public TreeNode setLeaf(int isLeaf)
	{
		// TODO Auto-generated method stub
		is_leaf = String.valueOf(isLeaf);
		return this;
	}

	@Override
	public String getParentId()
	{
		// TODO Auto-generated method stub		
		return parent_code_tree_seq_no;
	}

	@Override
	public String getId()
	{
		// TODO Auto-generated method stub
		return id;
	}

	@Override
	public TreeNode appendChildNode(TreeNode self)
	{
		// TODO Auto-generated method stub
		if (children == null)
			children = new ArrayList<TreeNode>();
		children.add(self);		
		return this;
	}

	public String getIns_url()
	{
		return ins_url;
	}

	public void setIns_url(String ins_url)
	{
		this.ins_url = ins_url;
	}

	public String getUpd_url()
	{
		return upd_url;
	}

	public void setUpd_url(String upd_url)
	{
		this.upd_url = upd_url;
	}

	public String getIs_leaf()
	{
		return is_leaf;
	}

	public void setIs_leaf(String is_leaf)
	{
		this.is_leaf = is_leaf;
	}

	public String getKor_name()
	{
		return kor_name;
	}

	public void setKor_name(String kor_name)
	{
		this.kor_name = kor_name;
	}

	public String getCode_order()
	{
		return code_ordr;
	}

	public void setCode_order(String code_order)
	{
		this.code_ordr = code_order;
	}

	public String getCode()
	{
		return code;
	}

	public void setCode(String code)
	{
		this.code = code;
	}

	public String getCode_id()
	{
		return code_id;
	}

	public void setCode_id(String code_id)
	{
		this.code_id = code_id;
	}

	public String getParent_code_tree_seq_no()
	{
		return parent_code_tree_seq_no;
	}

	public void setParent_code_tree_seq_no(String parent_code_tree_seq_no)
	{
		this.parent_code_tree_seq_no = parent_code_tree_seq_no;
	}

	public String getCode_tree_seq_no()
	{
		return code_tree_seq_no;
	}

	public void setCode_tree_seq_no(String code_tree_seq_no)
	{
		this.code_tree_seq_no = code_tree_seq_no;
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
	public Code makeRootNode(String rootSeq)
	{
		// TODO Auto-generated method stub
		Code rootNode = new Code();
		rootNode.setId(rootSeq);
		return rootNode;
	}
}
