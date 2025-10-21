package pobj.multiset;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Classe utilitaire pour parser un fichier et construire un {@link MultiSet} de chaînes.
 * 
 * Cette classe lit un fichier texte où chaque ligne doit avoir le format :
 * "élément:compteur". Elle ajoute ensuite chaque élément dans un {@link MultiSet},
 * en respectant le nombre d’occurrences indiqué.
 * 
 * Les lignes mal formées ou les valeurs incorrectes déclenchent des exceptions
 * de type {@link InvalidMultiSetFormat}.
 * 
 * Les doublons d’éléments sont automatiquement cumulés dans le MultiSet.
 * 
 */
public class MultiSetParser {

    /**
     * Parse un fichier et retourne un {@link MultiSet} contenant les éléments
     * et leur nombre d’occurrences.
     * 
     * Chaque ligne du fichier doit avoir le format "élément:compteur". Si une ligne
     * ne respecte pas ce format, une exception {@link InvalidMultiSetFormat} est levée.
     * 
     * @param fileName le chemin du fichier à parser
     * @return un {@link MultiSet} contenant les éléments du fichier
     * @throws InvalidMultiSetFormat si le fichier contient une ligne mal formée
     *         (absence de ':', plus de deux mots, compteur non numérique)
     */
    public static MultiSet<String> parse(String fileName) throws InvalidMultiSetFormat {

        MultiSet<String> multi = new MultiSetDecorator<>(new HashMultiSet<>());

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;
            String[] word;
            int nb = 0;

            while ((line = br.readLine()) != null) {
                if (!line.contains(":")) {
                    throw new InvalidMultiSetFormat("Ligne sans ':' " + line);
                }

                word = line.split(":");
                if (word.length != 2) {
                    throw new InvalidMultiSetFormat("Ligne ne contenant pas exactement 2 mots. Ligne concernée : " + line );
                }

                try {
                    nb = Integer.decode(word[1]);
                } catch (NumberFormatException e) {
                    System.out.println(new InvalidMultiSetFormat("Le deuxieme caractere n'est pas un nombre. Ligne concernée : " + line, e));
                }

                multi.add(word[0], nb);
            }

        } catch (IOException e) {
            System.out.println(new InvalidMultiSetFormat("Erreur I/O", e));
        } catch (IllegalArgumentException e) {
            System.out.println(new InvalidMultiSetFormat("Argument illégal", e));
        } catch (InternalError e) {
            System.out.println(new InvalidMultiSetFormat("Erreur interne", e));
        }

        return multi;
    }

}
