package pobj.multiset;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class HashMultiSet<T> extends AbstractCollection<T> implements MultiSet<T>, Comparator<T>{
	
	private HashMap<T,Integer> hash;
	private int size = 0;
	
	public HashMultiSet() {
		hash = new HashMap<T,Integer>();
	}
	
	public HashMultiSet(Collection<T> obj) {
		hash = new HashMap<T,Integer>();
		for(T o : obj) {
			this.add(o);
		}
	}
	
	public boolean add(T e, int count) {
		if(count == 0) {
			return false;
		}
		if(hash.containsKey(e)) {
			hash.put(e, hash.get(e) + count);
		} else {
			hash.put(e, count);
		}
		size += count;
		return true;
	}
	public boolean add(T e) {
		if(hash.containsKey(e)) {
			hash.put(e, hash.get(e) + 1);
		} else {
			hash.put(e, 1);
		}
		size++;
		return true;
		
	}
	public boolean remove(Object e) {
		if(hash.containsKey(e)) {
			int nb = hash.get(e);
			size--;
			if(nb > 1) {
				hash.put((T)e, hash.get(e) - 1);
			} else {
				hash.remove(e);
			}
			return true;
		} 
		return false;
	}
	public boolean remove(Object e, int count) {
		if(hash.containsKey(e)) {
			int nb = hash.get(e);
			if(nb > count) {
				hash.put((T)e, hash.get(e) - count);
				size -= count;
			} else {
				hash.remove(e);
				size -= nb;
			}
			return true;
		} 
		return false;
	}
	public int count(T o) {
		if(hash.containsKey(o)) {
			return hash.get(o);
		}
		return 0;
	}
	public void clear() {
		hash.clear();
		size = 0;
	}
	public int size() {
		return size;
	}
	

	public List<T> element()
	{
		return new ArrayList<>(hash.keySet());
	}
	
	public int compare(T o1, T o2) {
		if(hash.get(o1)>hash.get(o2)) {
			return 1;
		}
		if(hash.get(o1)==hash.get(o2)) {
			return 0;
		}
		return -1;
	}
	
	@Override
	public Iterator<T> iterator() {	
		return new HashMultiSetIterator();
	}
	
	private class HashMultiSetIterator implements Iterator<T> {
	    // Itérateur sur les entrées (clé + compteur)
	    private Iterator<Map.Entry<T, Integer>> it = hash.entrySet().iterator();

	   
	    private int currentCount = 0;
	    private T currentElement = null;

	    @Override
	    public boolean hasNext() {

	        if (currentCount > 0) {
	            return true;
	        }
	        
	        return it.hasNext();
	    }
	    @Override
	    public T next() {
	        // Si on n’a plus d’occurrence à retourner pour l’élément courant
	        if (currentCount == 0) {
	            Map.Entry<T, Integer> entry = it.next();
	            currentElement = entry.getKey();
	            currentCount = entry.getValue();
	        }

	        
	        currentCount--;
	        return currentElement;
	    }

	}



}
