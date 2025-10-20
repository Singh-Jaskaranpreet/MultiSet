package pobj.multiset;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;


public class MultiSetDecorator<T> extends AbstractCollection<T> implements MultiSet<T>
{

	private final  MultiSet<T> decorator;
	
	
	public MultiSetDecorator(MultiSet<T> dec) 
	{
        this.decorator = dec;
    }
	
	
	
	@Override
	public int compare(T o1, T o2) 
	{
		return decorator.compare(o1, o2);
	}
	
	

	@Override
	public boolean add(T e, int count) 
	{
		return decorator.add(e, count);
	}
	
	

	@Override
	public boolean remove(Object e, int count) 
	{
		return decorator.remove(e, count);
	}
	
	
	

	@Override
	public int count(T o) 
	{
		return decorator.count(o);
	}

	
	
	@Override
	public int size() 
	{
		return decorator.size();
	}

	
	
	@Override
	public List<T> element() 
	{
		return decorator.element();
	}



	@Override
	public Iterator<T> iterator() 
	{
		return decorator.iterator();
	}


	@Override
	public boolean add(T e)
	{
		boolean res = decorator.add(e);
		if(!decorator.isConsistent())
		{
			throw new InternalError("MultiSet problem strcuture plus stable apres un add");
		}
		return res;
		
	}
	
	
	@Override
	public boolean remove(Object e) 
	{
		boolean res = decorator.remove(e);
		if(!decorator.isConsistent())
		{
			throw new InternalError("MultiSet problem strcuture plus stable apres un remove"); // c'est une exceptiond e type ERROR donc on declare pas throws dans remove ou add
		}
		return res;
	}
	
	@Override
	public void clear() 
	{
		decorator.clear();
	}



	@Override
	public boolean isConsistent() 
	{
		return decorator.isConsistent();
	}

	
	
	
	
	

}

