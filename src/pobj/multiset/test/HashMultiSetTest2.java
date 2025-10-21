package pobj.multiset.test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import pobj.multiset.HashMultiSet;
import pobj.multiset.MultiSet;
import pobj.multiset.MultiSetDecorator;

public class HashMultiSetTest2 {

    private MultiSet<String> m;

    @BeforeEach
    public void setUp() 
    {
        // Tu peux choisir HashMultiSet ou le décorateur
        m = new HashMultiSet<>();
    }

    
    
    
    
    @Test
    public void testAdd1() 
    {
        m.add("a");
        m.add("a", 5);
        assertEquals(6, m.count("a"));
    }

    
    
    
    @Test
    public void testAdd2() 
    {
        m.add("a");
        assertThrows(IllegalArgumentException.class, () -> {
            m.add("a", -1);
        });
    }

    
    
    @Test
    public void testRemove() 
    {
        m.add("a", 7);
        assertThrows(IllegalArgumentException.class, () -> {
            m.remove("a", -1);
        });
    }

    
    
    
    @Test
    public void testSize() 
    {
        m.add("a");
        m.add("b", 12);
        assertEquals(13, m.size());
    }

    
    
    
    @Test
    public void testToString()
    {
        m.add("a");
        m.add("b", 2);
        m.add("d");
        assertEquals("[a:1; b:2; d:1]", m.toString());
    }

    
    
    
    @Test
    public void testClear() 
    {
        m.add("a");
        m.add("b", 2);
        m.add("d");
        m.add("y", 3);
        m.clear();
        assertEquals(0, m.size());
    }

    @Test
    public void testComplexe() 
    {
        m.add("h", 13);
        m.add("a");
        m.add("b", 2);
        m.remove("h", 4);
        m.add("d");
        m.remove("b");
        m.add("y", 3);
        assertEquals(15, m.size());
    }

    
    
    @Test
    public void testComplexe2() 
    {
        m.add("b", 2);
        m.add("h", 13);
        m.remove("h", 13);
        m.add("d");
        m.remove("b");
        m.add("y", 3);

        assertFalse(m.add("a", 0));
        assertFalse(m.remove("s", 0));
        assertEquals(0, m.count("ggsdgsfdg"));
    }

    
    
    @Test
    public void testAddDecorator() 
    {
        MultiSet<String> hash = new MultiSetDecorator<>(m);

        hash.add("a", 2);
        assertEquals(2, hash.count("a"));

        assertThrows(IllegalArgumentException.class, () -> {hash.add("b", -1);});
    }
}
