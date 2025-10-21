package pobj.multiset;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NaiveMultiSet<T> extends AbstractCollection<T> implements MultiSet<T>{
	
	private List<T> list;	
	
	
	
	
	public NaiveMultiSet() 
	{
		list = new ArrayList<T>();
	}
	
	
	
	
	@Override
	public int compare(T o1, T o2) 
	{
		int c1 = this.count(o1);
		int c2 = this.count(o2);
		if(c2>c1) return 1;
		if(c2 == c1) return 0;
		return -1;
	}

	
	
	
	@Override
	public boolean add(T e) 
	{
		boolean test= list.add(e);
		assert this.isConsistent();
		return test;
	}
	
	
	
	
	@Override
	public boolean add(T e, int count) 
	{
		if(count < 0) throw new IllegalArgumentException();
		if(count == 0) {
			return false;
		}
		
		for(int i = 0; i<count; i++) {
			list.add(e);
		}
		assert this.isConsistent();
		return true;
	}

	
	
	
	@Override
	public boolean remove(Object e) 
	{
		boolean test= list.remove(e);
		assert this.isConsistent();
		return test;
	}
	
	
	
	
	@Override
	public boolean remove(Object e, int count) 
	{
		if(count < 0) throw new IllegalArgumentException();
		boolean t = list.remove(e);
		for(int i = 0; i<count - 1; i++) {
			list.remove(e);
		}
		assert this.isConsistent();
		return t;
	}

	
	
	
	@Override
	public int count(T o) {
		if(!list.contains(o)) return 0;
		int count = 0;
		for(int i = 0; i<list.size(); i++) {
			if(list.get(i).equals(o)) {
				count++;
			}
		}
		return count;
	}

	
	
	
	
	@Override
	public int size() 
	{
		return list.size();
	}

	
	
	
	@Override
	public List<T> element() {
		List<T> l = new ArrayList<T>();
		
		for(T t : list) {
			if(!l.contains(t)) l.add(t);
		}
		
		return l;
	}

	
	
	
	
	@Override
	public Iterator<T> iterator() {
		return list.iterator();
	}

	


	@Override
	public boolean isConsistent() {
		int size = 0;
		for(T e : element()) {
			if(count(e)<= 0) {
				return false;
			}
			size += count(e);
		}
		return this.size()==size;
	}

}
