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
	
	
	public static void wordcount(MultiSet<String> ms) throws IOException,IllegalArgumentException,InternalError
	{
		 String file = "MonFichier.txt";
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
		 System.out.println("\n");
	}
	
	public static void main(String[] arg) {
		MultiSet<String> hash =  new HashMultiSet<>();
		MultiSet<String> list =  new NaiveMultiSet<>();
		
		MultiSet<String> unchecked_hash = new HashMultiSet<>();
		MultiSet<String> checked_hash = new MultiSetDecorator<>(new HashMultiSet<>());
		
		MultiSet<String> unchecked_list = new NaiveMultiSet<>();
		MultiSet<String> checked_list = new MultiSetDecorator<>(new NaiveMultiSet<>());
	

		
		
		try {

		Chrono c1 = new Chrono();
		WordCount.wordcount(hash);
		c1.stop();
		System.out.println("\n");
		
		
		Chrono c2 = new Chrono();
		WordCount.wordcount(list);
		c2.stop(); 
		System.out.println("\n");
		
		
	
		
		/**
		WordCount.wordcount(checked_hash);
		WordCount.wordcount(checked_list);
		
		
		WordCount.wordcount(unchecked_hash);
		WordCount.wordcount(unchecked_list);

		**/
		
		System.out.println("done");
		
		}
		
		catch (IOException | IllegalArgumentException  | InternalError e) {
			System.out.println("\nthe message of remove apple -1  is  " + e.getMessage()+" ....");
		}
		

		
	}
}
