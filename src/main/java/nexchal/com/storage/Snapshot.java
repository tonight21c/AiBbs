package nexchal.com.storage;

public interface Snapshot<E>
{
	public void store(E obj);
	public E load();
}
