package pobj.multiset;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class WordCount
{
	
	public WordCount()
	{}
	
	
	public static void wordcount(MultiSet<String> ms) throws IOException 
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

	}
	
}