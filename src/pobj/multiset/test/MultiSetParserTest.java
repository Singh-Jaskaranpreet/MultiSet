package pobj.multiset.test;

import pobj.multiset.HashMultiSet;
import pobj.multiset.InvalidMultiSetFormat;
import pobj.multiset.MultiSet;
import pobj.multiset.MultiSetParser;

public class MultiSetParserTest {
	
	public static void main(String[] arg) {
        MultiSet<String> hash =  new HashMultiSet<>();     


        try {
        	hash = MultiSetParser.parse("FichierParse.txt");
        	System.out.println(hash.toString());
            
            System.out.println("=== DONE ===");
        }
        catch (InvalidMultiSetFormat e) {
            System.out.println("\nException détectée : " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }
    }
}
