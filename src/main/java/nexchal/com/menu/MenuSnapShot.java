package nexchal.com.menu;

import nexchal.com.storage.Snapshot;

/**
 * 메뉴를 매번 불러오게 되면 사이트 성능이 저하된다.
 * 성능저하를 해결하기 위하여 메뉴를 임시저장하는 SnapShot 기능을 구현한다.
 * Singleton 으로 구현하여, 메모리 절약한다. 
 * @author tonig
 *
 * @param <E>
 */
public class MenuSnapShot<E> implements Snapshot<E>
{
	private E menu;
	
	private static MenuSnapShot<MenuMap> obj;
	
	private MenuSnapShot()
	{
		
	}
	
	public static MenuSnapShot<MenuMap> getInstance()
	{
		if(obj == null) obj = new MenuSnapShot<MenuMap>();
		
		return obj;
	}

	@Override
	public void store(E obj)
	{
		// TODO Auto-generated method stub
		
		// 메뉴맵이 생성되어 있을 때
		//if(menuMap != null)		
		
		menu = obj;
	}

	@Override
	public E load()
	{
		// TODO Auto-generated method stub
		return menu;
	}



}
