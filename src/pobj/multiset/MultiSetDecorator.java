package pobj.multiset;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;

public class MultiSetDecorator<T> extends AbstractCollection<T> implements MultiSet<T>{
	
	private MultiSet<T> multi;
	
	@Override
	public int compare(T o1, T o2) {
		return multi.compare(o1, o2);
	}

	@Override
	public boolean add(T e, int count) {
		return multi.add(e, count);
	}

	@Override
	public boolean remove(Object e, int count) {
		return multi.remove(e, count);
	}

	@Override
	public int count(T o) {
		return multi.count(o);
	}

	@Override
	public int size() {
		return multi.size();
	}

	@Override
	public List<T> element() {
		return multi.element();
	}

	@Override
	public Iterator<T> iterator() {
		return multi.iterator();
	}

}
