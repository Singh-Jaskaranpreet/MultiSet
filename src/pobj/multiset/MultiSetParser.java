package pobj.multiset;

import java.io.BufferedReader;
import java.io.FileReader;

public class MultiSetParser {
	
	public static MultiSet<String> parse(String fileName){
		
		BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line;
        
        while ((line = br.readLine()) != null) 
        {
            
            for (String word : line.split(":\n")) 
            {
                
            }
        }
        
        
        
        br.close();
	}
	
}
