package pobj.multiset;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import pobj.util.Chrono;

public class WordCount
{
	
	public WordCount()
	{}
	
	
	public static void wordcount(MultiSet<String> ms) throws IOException 
	{
		 String file = "data/WarAndPeace.txt";
		 BufferedReader br = new BufferedReader(new FileReader(file));
		 String line;
		 
		 while ((line = br.readLine())!=null) 
		 {
		 for (String word : line.split("\\P{L}+")) 
		 	{
			 if (word.equals("")) continue; // ignore les mots vides
		 // TODO: traitement à faire pour le mot word	
			 ms.add(word);
			 }
		 }
		 br.close();
		 
		 List<String> l1 = ms.element();
		 l1.sort(ms);
		 
		 for(int i = 0; i<10; i++) {
			System.out.println(l1.get(i));
		 }
	}
	
	public static void main(String[] arg) {
		MultiSet<String> hash =  new HashMultiSet();
		MultiSet<String> list =  new NaiveMultiSet();
		
		try {

		Chrono c1 = new Chrono();
		WordCount.wordcount(hash);
		c1.stop();
		
		System.out.println(hash.toString());
		
		Chrono c2 = new Chrono();
		WordCount.wordcount(list);
		c2.stop(); 
		
		hash.remove("camion", -25);
		
		}
		catch( IOException e) {
			System.out.println(e.getMessage());
		}
		catch( IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}
}
