package pobj.multiset.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pobj.multiset.HashMultiSet;
import pobj.multiset.MultiSet;
import pobj.multiset.MultiSetDecorator;
import pobj.multiset.NaiveMultiSet;

public class HashMultiSetTest2 {

	@Test
	public void testAdd1() {
		MultiSet<String> m = new HashMultiSet<>();
		m.add("a");
		m.add("a",5);
		assertEquals(m.count("a"), 6);
	}
	
	
	
	
	@Test
	public void testAdd2() {
		MultiSet<String> m = new HashMultiSet<>();
		m.add("a");
		assertThrows(IllegalArgumentException.class,() -> { m.add("a",-1); }
		);
	}
	
	
	
	
	@Test
	public void testRemove() {
		MultiSet<String> m = new HashMultiSet<>();
		m.add("a", 7);
		assertThrows(IllegalArgumentException.class,() -> { m.remove("a",-1); }
		);
	}
	
	
	
	
	@Test
	public void testSize() {
		MultiSet<String> m = new HashMultiSet<>();
		m.add("a");
		m.add("b", 12);
		assertEquals(m.size(), 13);
	}
	
	
	
	
	@Test
	public void testToString() {
		MultiSet<String> m = new HashMultiSet<>();
		m.add("a");
		m.add("b", 2);
		m.add("d");
		assertEquals(m.toString(), "[a:1; b:2; d:1]" );
	}
	
	
	
	
	@Test
	public void testClear() {
		MultiSet<String> m = new HashMultiSet<>();
		m.add("a");
		m.add("b", 2);
		m.add("d");
		m.add("y", 3);
		m.clear();
		assertEquals(m.size(), 0);
	}
	
	
	
	
	@Test
	public void testComplexe() {
		MultiSet<String> m = new HashMultiSet<>();
		m.add("h", 13);
		m.add("a");
		m.add("b", 2);
		m.remove("h", 4);
		m.add("d");
		m.remove("b");
		m.add("y", 3);

		assertEquals(m.size(), 15);
	}
	
	
	
	
	@Test
	public void testComplexe2() {
		MultiSet<String> m = new HashMultiSet<>();
		m.add("b", 2);
		m.add("h", 13);
		m.remove("h", 13);
		m.add("d");
		m.remove("b");
		m.add("y", 3);

		assertEquals(m.add("a", 0), false);
		assertEquals(m.remove("s", 0), false);
		assertEquals(m.count("ggsdgsfdg"), 0);
		
	}
	
	
	
	@Test
	public void testAddDecorator() 
	{
	    MultiSet<String> hash = new MultiSetDecorator<>(new HashMultiSet<>());
	    MultiSet<String> list = new MultiSetDecorator<>(new NaiveMultiSet<>());

	    // Test fonctionnalité
	    hash.add("a", 2);
	    list.add("a", 2);
	    assertEquals(2, hash.count("a"));
	    assertEquals(2, list.count("a"));

	    // Test exception
	    assertThrows(IllegalArgumentException.class, () -> {hash.add("b", -1);});
	    //assertThrows(IllegalArgumentException.class, () -> {list.add("b", -1);});
	}
	
}
