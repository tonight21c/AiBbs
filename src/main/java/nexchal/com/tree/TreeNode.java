package nexchal.com.tree;

import java.util.List;

/**
 * Composite 패턴을 활용한, 트리 노드
 * @author tonig
 */
public interface TreeNode extends Cloneable {

	public abstract <T> T getChildren();

	public abstract int isLeaf();	

	public abstract TreeNode setLeaf(int isLeaf);

	public abstract Object getParentId();

	public abstract Object getId();	

	public TreeNode appendChildNode(TreeNode self);
	
	public <T extends TreeNode> T makeRootNode(String rootSeq);
}
