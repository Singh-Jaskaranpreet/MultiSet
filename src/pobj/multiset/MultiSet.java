package pobj.multiset;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/**
 * Interface définissant le contrat d’un multiensemble (MultiSet).
 *
 * Un multiensemble est une collection d’éléments pouvant contenir plusieurs occurrences
 * d’un même élément. Chaque élément est donc associé à un compteur d’occurrences,
 * représentant le nombre de fois où il apparaît dans la collection.
 *
 * Cette interface étend Collection et Comparator, afin de fournir :
 * - les opérations de base d’ajout, de suppression et de parcours,
 * - des opérations spécifiques aux multiensembles (compteurs, cohérence, etc.),
 * - et la possibilité de comparer deux éléments selon leur fréquence d’apparition.
 *
 * @param <T> le type des éléments contenus dans le multiensemble
 * @author TonNom
 * @version 1.0
 */
public interface MultiSet<T> extends Collection<T>, Comparator<T> {

    /**
     * Ajoute un nombre spécifié d’occurrences de l’élément e au multiensemble.
     *
     * @param e     l’élément à ajouter
     * @param count le nombre d’occurrences à ajouter (doit être >= 0)
     * @return true si le multiensemble a été modifié, false sinon
     * @throws IllegalArgumentException si count est négatif
     */
    boolean add(T e, int count);

    /**
     * Ajoute une seule occurrence de l’élément e au multiensemble.
     *
     * @param e l’élément à ajouter
     * @return true si le multiensemble a été modifié
     */
    boolean add(T e);

    /**
     * Supprime une seule occurrence de l’élément spécifié du multiensemble.
     * Si l’élément existe plusieurs fois, une seule occurrence est retirée.
     * Si l’élément n’est pas présent, aucune modification n’est effectuée.
     *
     * @param e l’élément à supprimer
     * @return true si une occurrence a été supprimée, false sinon
     */
    boolean remove(Object e);

    /**
     * Supprime un nombre spécifié d’occurrences de l’élément e.
     * Si le nombre demandé est supérieur au nombre d’occurrences existantes,
     * toutes les occurrences sont supprimées.
     *
     * @param e     l’élément à supprimer
     * @param count le nombre d’occurrences à retirer (doit être >= 0)
     * @return true si le multiensemble a été modifié, false sinon
     * @throws IllegalArgumentException si count est négatif
     */
    boolean remove(Object e, int count);

    /**
     * Retourne le nombre d’occurrences de l’élément o.
     *
     * @param o l’élément dont on souhaite connaître la fréquence
     * @return le nombre d’occurrences de o, ou 0 s’il n’est pas présent
     */
    int count(T o);

    /**
     * Supprime tous les éléments du multiensemble.
     * Après cet appel, le multiensemble est vide et sa taille vaut 0.
     */
    void clear();

    /**
     * Retourne le nombre total d’occurrences de tous les éléments.
     * Ce nombre peut être supérieur au nombre d’éléments distincts,
     * car chaque élément peut apparaître plusieurs fois.
     *
     * @return le nombre total d’occurrences dans le multiensemble
     */
    int size();

    /**
     * Retourne la liste des éléments distincts contenus dans le multiensemble.
     * Chaque élément apparaît une seule fois dans la liste, indépendamment
     * de son nombre d’occurrences.
     *
     * @return une liste contenant les éléments distincts du multiensemble
     */
    List<T> element();

    /**
     * Vérifie la cohérence interne du multiensemble.
     * Cette méthode est principalement utilisée pour le débogage et les tests.
     * Elle permet de s’assurer que :
     * - aucun élément n’a un compteur inférieur à 1,
     * - la somme des compteurs est égale à la taille totale du multiensemble.
     *
     * @return true si la structure interne est cohérente, false sinon
     */
	boolean isConsistent();
}
    
    