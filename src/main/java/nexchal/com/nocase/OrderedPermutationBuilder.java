package nexchal.com.nocase;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * 순열을 이용하여 nP1 + nP2 ..... nPn 의 경우의 수를 따진다.
 * @author tonig
 *
 */
public abstract class OrderedPermutationBuilder implements OutcomBuilding
{

	public List<Set<String>> build(Collection<String> dataSet) throws Exception
	{
		// TODO Auto-generated method stub

		if (dataSet == null)
			return null;

		List<Set<String>> retSet = new ArrayList<Set<String>>();

		for (int i = 1; i <= dataSet.size()&& i < 5; i++)
		{
			System.out.println(dataSet.size() + "P" + i);
			System.out.println("=========================================");
			perm(dataSet, retSet, null, i);
			System.out.println("=========================================");
		}

		System.out.println("finalSize = " + retSet.size());
		
		return retSet;
	}

	/**
	 * 순열 경우의 수를 모두 추출한다.
	 * @param dataSet
	 * @param retSet
	 * @param innerSet
	 * @param cnt
	 */
	public void perm(Collection<String> dataSet, List<Set<String>> retSet, Set<String> innerSet, int cnt)
	{
//		if(innerSet!=null) System.out.println("innerSet.size() : " + innerSet.size());
//		System.out.println("cnt = " + cnt);

		if (dataSet == null) return; // 원본 소스가 비어 있으면 빠져나간다.
		if (cnt == 0) return; // 원본 소스가 비어 있으면 빠져나간다.
		if (innerSet != null && innerSet.size() >= cnt) return; // 원하는 만큼 모두 배열하면 재귀 호출에서 빠져나간다.

		Object[] ar = dataSet.toArray();

		int start = 0;

		for (int i = start; i < ar.length; i++) //
		{
			Set<String> orderedSet = new LinkedHashSet<String>(); // 순서 부분집합 맞춰야 함.

			if (innerSet != null) //
			{
				orderedSet.addAll(innerSet);
			}

//			System.out.println("i = " + i);

			if (orderedSet.contains(ar[i].toString()))
				continue;

			orderedSet.add(ar[i].toString());
			if (orderedSet.size() >= cnt)
			{
//				System.out.println(orderedSet);
				retSet.add(orderedSet);
			}

			// 문제는 교체를 하느냐 마느냐의 차이인데 -,.-

			// retSet.add( ar[i-1]);
			perm(dataSet, retSet, orderedSet, cnt);

		}

	}

}
