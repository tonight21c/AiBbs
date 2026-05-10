package nexchal.com.tree.util;

import java.util.List;

import nexchal.com.tree.TreeNode;

/**
 * 트리노드를 돌면서 트리노드를 가져온다.
 * @author tonig
 *
 */
public class TreeTraverser implements TreeTraverse
{

	/**
	 * 트리구조를 순환하면서 노드의 아이디와 찾고자 하는 Id와 일치할 시 node를 리턴한다.
	 */
	@Override
	public TreeNode traverse(TreeNode tree, String nodeId)
	
	{
		// TODO Auto-generated method stub
		
		// 비어 있는 트리일 경우
		if(tree == null) return null;		
		
		// 자손노드와 상관없이 찾고자 하는 노드의 id와 같을 시 노드를 리턴한다.
		Object id = tree.getId();		
		if(id.equals(nodeId)) return tree;
		
		List<TreeNode> children = tree.getChildren();
		
		// 자손노드가 비어 있을 경우 null 로 리턴
		if(children == null || children.size() == 0) return null;	
		
		
		TreeNode dec = null;
		
		// 자손 노드를 순환하면서
		for(TreeNode child : children)
		{
			// 재귀 메소드를 호출한다.			
			dec = traverse(child, nodeId);			
		}
		
		if
		(
			dec != null // 자손노드가 null 아니고 
			&& dec.getId().equals(nodeId) // 순환 하면서 나온 자손 노드의 ID가 찾고자 하는 ID와 같을 시
		)
			return dec;
		
		return null; // 아무것도 해당 되지 않을 시 null 로 리턴한다.
	}
}
