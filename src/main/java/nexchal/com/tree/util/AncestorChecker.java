package nexchal.com.tree.util;

import nexchal.com.tree.TreeNode;

/**
 * facade 패턴 
 * @author tonig
 *
 */
public class AncestorChecker implements AncestorCheck
{

	/**
	 * 조상노드를 찾아서 조상 노드를 루트 노드를 두고 자손 노드가 있는지 찾아낸다.
	 */
	@Override
	public boolean checkAncestor(String ancId, String decId, TreeNode tree)
	{
		// TODO Auto-generated method stub
		TreeTraverse traverse = new TreeTraverser();
		// 조상노드를 찾은 뒤
		TreeNode anc = traverse.traverse(tree, ancId);
		
		// 조상 노드가 루트 노드로 되어 다시 한번 순환 하여 자손노드를 찾는다.		
		TreeNode dec = traverse.traverse(anc, decId);
		
		// 자손노드가 찾아지면 바로 true로 반환한다.			
		return (dec != null);
	}


}
