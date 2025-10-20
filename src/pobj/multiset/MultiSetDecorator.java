package pobj.multiset;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;

public class MultiSetDecorator<T> extends AbstractCollection<T> implements MultiSet<T>{
	
	private MultiSet<T> decorator;
	
	@Override
	public int compare(T o1, T o2) {
		return decorator.compare(o1, o2);
	}

	@Override
	public boolean add(T e, int count) {
		return decorator.add(e, count);
	}

	@Override
	public boolean remove(Object e, int count) {
		return decorator.remove(e, count);
	}

	@Override
	public int count(T o) {
		return decorator.count(o);
	}

	@Override
	public int size() {
		return decorator.size();
	}

	@Override
	public List<T> element() {
		return decorator.element();
	}

	@Override
	public Iterator<T> iterator() {
		return decorator.iterator();
	}

}
