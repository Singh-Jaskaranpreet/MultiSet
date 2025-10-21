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
			int nb = 0;
			while ((line = br.readLine()) != null) { 
				if(!line.contains(":")) {
					throw new InvalidMultiSetFormat("Ligne sans ':' "+line);
				}
				
				word = line.split(":");
				if(word.length != 2) {
					throw new InvalidMultiSetFormat("Ligne ne contenant pas exactement 2 mots. Ligne concerne : "+line);
				}
				
				try {
					nb = Integer.decode(word[1]);
				} catch(NumberFormatException e) {
					System.out.println(new InvalidMultiSetFormat("Erreur I/O", e));
				}
				
				multi.add(word[0], nb);
			}
	
			
		} catch (IOException e) {
			System.out.println(new InvalidMultiSetFormat("Erreur I/O", e));
		} catch (IllegalArgumentException e) {
			System.out.println(new InvalidMultiSetFormat("Argument illegal", e));
		} catch (InternalError e) {
			System.out.println(new InvalidMultiSetFormat("Erreur interne", e));
		}

        return multi;
	}
	
}
