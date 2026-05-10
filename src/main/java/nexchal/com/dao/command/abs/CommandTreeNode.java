package nexchal.com.dao.command.abs;

import java.util.ArrayList;
import java.util.List;

import nexchal.com.tree.AbstractTreeNode;
import nexchal.com.tree.TreeNode;
import nexchal.com.var.MetaDataConf;

public class CommandTreeNode extends AbstractTreeNode
{
	private int isLeaf;
	private List<TreeNode> children;
	private String rootSeq;

	private String upper_url_tbl_tree_d_seq_no;
	private String url_tbl_tree_d_seq_no;

	private String modelMapKey;

	@Override
	public int isLeaf()
	{
		return isLeaf;
	}

	public CommandTreeNode setLeaf(int isLeaf)
	{
		this.isLeaf = isLeaf;	
		return this;
	}

	public List<TreeNode> getChildren()
	{
		return children;
	}

	public CommandTreeNode setChildren(List<TreeNode> children)
	{
		this.children = children;
		return this;
	}

	public String getRootSeq()
	{
		return rootSeq;
	}

	public CommandTreeNode setRootSeq(String rootSeq)
	{
		this.rootSeq = rootSeq;
		return this;
	}

	public Object getParentId()
	{
		return upper_url_tbl_tree_d_seq_no;
	}

	public CommandTreeNode setParentId(Object parentId)
	{
		if (parentId == null)
			return this;
		upper_url_tbl_tree_d_seq_no = parentId.toString();
		return this;
	}

	public CommandTreeNode setId(Object id)
	{
		if (id == null)
			return this;
		url_tbl_tree_d_seq_no = id.toString();
		return this;
	}

	public String getId()
	{
		return url_tbl_tree_d_seq_no;
	}

	public String getModelMapKey()
	{
		return modelMapKey;
	}

	public TreeNode setModelMapKey(String modelMapKey)
	{
		this.modelMapKey = modelMapKey;
		return this;
	}

	@Override
	public CommandTreeNode appendChildNode(TreeNode child)
	{
		// TODO Auto-generated method stub
		if (children == null)
			children = new ArrayList<TreeNode>();
		children.add(child);	
		return this;
	}

	@Override
	public CommandTreeNode makeRootNode(String rootSeq)
	{
		// TODO Auto-generated method stub
		CommandTreeNode rootNode = new CommandTreeNode();
		rootNode.setId(rootSeq);
		return rootNode;
	}
	
	public boolean isTopAncestor()
	{
		return MetaDataConf.TOP_ANCESTOR_SEQ_NO.equals(upper_url_tbl_tree_d_seq_no);
	}
}
