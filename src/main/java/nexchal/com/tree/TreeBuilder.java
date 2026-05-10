package nexchal.com.tree;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 
 * @author tonig
 *
 */
public class TreeBuilder<T extends TreeNode>
{
	private List<T> list;	
	private String rootSeq;	
	
	
	private static final Logger logger = LoggerFactory.getLogger(TreeBuilder.class);
	
	/**
	 * 
	 * @param list
	 * @param rootSeq
	 */
	public TreeBuilder(List<T> list, String rootSeq)
	{
		this.list = list;
		this.rootSeq = rootSeq;
	}
	
	/**
	 * 
	 * @return
	 */
	public List<T> build()
	{
		if(list == null || list.size() == 0 ) return new ArrayList<T>();
		
		Iterator<T> itr = list.iterator();
		T firtChild = list.get(0);		
		T rootNode = firtChild.makeRootNode(rootSeq);
		
		List<T> ancestorLst = new ArrayList<T>();		
				
		ancestorLst.add(rootNode);		
		
		createListNode(ancestorLst, itr);
		
//		LOGGER.debug(ancestorLst.size()+"");
		
		List<T> children = rootNode.getChildren();
		
		return children;
	}
	
	
	/**
	 * 재귀 호출 하면서 구조화 된 리스트를 만든다.
	 * @param ancestorLst 
	 * @param itr
	 * @return
	 */
	public void createListNode(List<T> ancestorLst, Iterator<T> itr)
	{
		// 종료시 재귀 호출 종료
		if(!itr.hasNext()) return;		
		
		// iterator 패턴을 쓰면서 굳이 index 쓸 필요 없음		
		T self = itr.next();
//		LOGGER.debug("self added");
		
		// 부모노드의 자신의 값과 나의 부모노드의 값과 같을 시
		appendChild(ancestorLst, self);		
		
//		LOGGER.debug("self.isLeaf() : " + self.isLeaf());
		
		
		// 최하위 노드가 아닐 시 조상 리스트에 추가한다.
		if(self.isLeaf() == 0) {
			ancestorLst.add(self);		
//			LOGGER.debug("ancestor addded");
		}
		
		//재귀 함수로 호출 및 조상 부모 노드를 찾아가면서 노드를 추가한다. 
		createListNode(ancestorLst, itr);		
	}

	/**
	 * 조상노드들을 뒤져가면서 조상노드의 번호와 자기 부모의 노드의 값과 같을 시 자식에 추가한다. 
	 * @param ancestorLst
	 * @param self
	 */
	public void appendChild(List<T> ancestorLst, T self)
	{		
		for(T tmp : ancestorLst)
		{
//			LOGGER.debug("tmp.getId():" + tmp.getId());
//			LOGGER.debug("self.getParentId():" + self.getParentId());
			
			/*
			 * 조상 노드의 ID 값과 self 의 부모 ID값이 같다면 조상 노드의 속성값중 하나인 자식 노드를 추가한다.
			 */
			if(self.getParentId().equals(tmp.getId())) 
			{
				tmp.appendChildNode(self);
				
//				LOGGER.debug(tmp.toString());
//				LOGGER.debug(self.toString());
//				LOGGER.debug("appendChild called - child added");
			}
		}
	}
	
	
}
