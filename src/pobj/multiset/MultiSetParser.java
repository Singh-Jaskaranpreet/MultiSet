package pobj.multiset;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MultiSetParser {
	
	public static MultiSet<String> parse(String fileName) throws InvalidMultiSetFormat{
	
        MultiSet<String> multi = new MultiSetDecorator<>(new HashMultiSet<>());
 
		try(BufferedReader br = new BufferedReader(new FileReader(fileName))) {
			
			String line;
			String[] word;
			String mot = "";
			int nb = 0;
			while ((line = br.readLine()) != null) { 
				if(!line.contains(":")) {
					throw new InvalidMultiSetFormat("Ligne sans ':' "+line);
				}
				word = line.split(":\n");
				if(word.length != 2) {
					throw new InvalidMultiSetFormat("Ligne  "+line);
				}
				
				
				multi.add(mot, nb);
			}
	
			
		} catch (IOException e) {
			System.out.println(new InvalidMultiSetFormat("Erreur I/O", e));
		}

        return multi;
	}
	
}
