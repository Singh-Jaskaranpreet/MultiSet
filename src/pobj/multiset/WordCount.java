package pobj.multiset;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import pobj.util.Chrono;

public class WordCount
{
    public WordCount() {}

    public static void wordcount(MultiSet<String> ms) throws IOException
    {
        String file = "MonFichier.txt";
        System.out.println("Ouverture du fichier : " + file);
        BufferedReader br = new BufferedReader(new FileReader(file));
        String line;

        
        while ((line = br.readLine()) != null) 
        {
            
            for (String word : line.split("\\P{L}+")) 
            {
                if (word.equals("")) continue; // ignore les mots vides
                ms.add(word);
            }
        }
        br.close();

        List<String> l1 = ms.element();
        System.out.println("Tri des mots...");
        l1.sort(ms);

        System.out.println("10 premiers mots :");
        for(int i = 0; i<10 && i<l1.size(); i++) {
            System.out.println((i+1) + ": " + l1.get(i) + " (" + ms.count(l1.get(i)) + ")");
        }
        System.out.println("\n");
    }
    
    
    
    
    
    public static void main(String[] arg) {
        MultiSet<String> hash =  new HashMultiSet<>();
        MultiSet<String> list =  new NaiveMultiSet<>();
        
       
        MultiSet<String> checked_hash = new MultiSetDecorator<>(new HashMultiSet<>());
        MultiSet<String> checked_list = new MultiSetDecorator<>(new NaiveMultiSet<>());

        try {
            System.out.println("=== Traitement HashMultiSet simple ===");
            Chrono c1 = new Chrono();
            WordCount.wordcount(hash);
            c1.stop();
            System.out.println("Fin HashMultiSet simple\n");

            System.out.println("=== Traitement NaiveMultiSet simple ===");
            Chrono c2 = new Chrono();
            WordCount.wordcount(list);
            c2.stop();
            System.out.println("Fin NaiveMultiSet simple\n");

            System.out.println("=== Traitement HashMultiSet avec décorateur ===");
            WordCount.wordcount(checked_hash);
            System.out.println("Fin HashMultiSet décoré\n");

            
            
            
            System.out.println("=== Traitement NaiveMultiSet avec décorateur ===");
            WordCount.wordcount(checked_list);
            System.out.println("Fin NaiveMultiSet décoré\n");


            
            System.out.println("=== DONE ===");
        } 
        catch (IOException | IllegalArgumentException  | InternalError e) {
            System.out.println("\nException détectée : " + e.getClass().getSimpleName() + " -> " + e.getMessage());
        }
    }
}
