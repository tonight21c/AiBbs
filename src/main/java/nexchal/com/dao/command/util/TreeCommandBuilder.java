package nexchal.com.dao.command.util;

import java.util.List;

import nexchal.com.dao.command.abs.AbstractCommand;
import nexchal.com.tree.TreeBuilder;

public class TreeCommandBuilder
{
	private String rootNodeId;

	public TreeCommandBuilder(String rootNodeId)
	{
		// TODO Auto-generated constructor stub
		this.rootNodeId = rootNodeId;
	}

	/**
	 * 트리형태로 구성되어 있는 sql 구조를 순행하면서 sql을 만든 후 sql 을 신행한다.
	 * @param listTreeNode
	 * @param model
	 * @throws Exception
	 */
	public List<AbstractCommand> build(List<AbstractCommand> treeNodeList) throws Exception
	{
		TreeBuilder<AbstractCommand> builder = new TreeBuilder<>(treeNodeList, rootNodeId);

		List<AbstractCommand> treeList = builder.build();

		return treeList;
	}
}
