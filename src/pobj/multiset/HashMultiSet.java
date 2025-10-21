package pobj.multiset;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Implémentation d'un multi-ensemble (multi-set) basé sur une structure de données HashMap.
 * 
 * Un multiensemble est une collection où un élément peut apparaître plusieurs fois.
 * Cette classe associe à chaque élément un compteur d’occurrences.
 *
 * @param <T> le type des éléments stockés dans le multiensemble
 */
public class HashMultiSet<T> extends AbstractCollection<T> implements MultiSet<T>{
	
	/** Dictionnaire associant chaque élément à son nombre d’occurrences. */
	private HashMap<T,Integer> hash;
	
	/** Nombre total d’éléments (toutes occurrences confondues). */
	private int size = 0;
	
	
	/**
     * Construit un multiensemble vide.
     */
	public HashMultiSet() 
	{
		hash = new HashMap<T,Integer>();
	}
	
	
	
	
	/**
     * Construit un multiensemble contenant tous les éléments d’une collection donnée.
     *
     * @param obj la collection à copier
     */
	public HashMultiSet(Collection<T> obj) 
	{
		hash = new HashMap<T,Integer>();
		for(T o : obj) {
			this.add(o);
		}
	}
	
	
	
	/**
     * Ajoute plusieurs occurrences d’un élément au multiensemble.
     *
     * @param e     l’élément à ajouter
     * @param count le nombre d’occurrences à ajouter
     * @return {@code true} si le multiensemble a été modifié
     * @throws IllegalArgumentException si {@code count} est négatif
     */
	public boolean add(T e, int count) 
	{
		if(count < 0) throw new IllegalArgumentException();
		if(count == 0) {
			return false;
		}
		if(hash.containsKey(e)) {
			hash.put(e, hash.get(e) + count);
		} else {
			hash.put(e, count);
		}
		size += count;
		assert isConsistent();
		return true;
	}
	
	
	
	/**
     * Ajoute une seule occurrence d’un élément au multiensemble.
     *
     * @param e l’élément à ajouter
     * @return {@code true} si le multiensemble a été modifié
     */
	public boolean add(T e) 
	{
		if(hash.containsKey(e)) {
			hash.put(e, hash.get(e) + 1);
		} else {
			hash.put(e, 1);
		}
		size++;
		assert isConsistent();
		return true;
		
	}
	
	
	
	
	/**
     * Supprime une occurrence d’un élément du multiensemble.
     *
     * @param e l’élément à supprimer
     * @return {@code true} si l’élément était présent et a été supprimé, {@code false} sinon
     */
	public boolean remove(Object e) 
	{
		if(hash.containsKey(e)) {
			int nb = hash.get(e);
			size--;
			if(nb > 1) {
				hash.put((T)e, hash.get(e) - 1);
			} else {
				hash.remove(e);
			}
			assert isConsistent();
			return true;
		} 
		assert isConsistent();
		return false;
	}
	
	
	
	
	/**
     * Supprime un nombre donné d’occurrences d’un élément.
     *
     * @param e     l’élément à supprimer
     * @param count le nombre d’occurrences à retirer
     * @return {@code true} si le multiensemble a été modifié
     * @throws IllegalArgumentException si {@code count} est négatif
     */
	public boolean remove(Object e, int count) 
	{
		if(count < 0) throw new IllegalArgumentException();
		if(count == 0) return false;
		if(hash.containsKey(e)) {
			int nb = hash.get(e);
			if(nb > count) {
				hash.put((T)e, hash.get(e) - count);
				size -= count;
			} else {
				hash.remove(e);
				size -= nb;
			}
			assert isConsistent();
			return true;
		} 
		assert isConsistent();
		return false;
	}
	
	
	
	
	/**
     * Renvoie le nombre d’occurrences d’un élément donné.
     *
     * @param o l’élément à compter
     * @return le nombre d’occurrences de {@code o}, ou 0 s’il n’est pas présent
     */
	public int count(T o) 
	{
		if(hash.containsKey(o)) {
			return hash.get(o);
		}
		return 0;
	}
	
	
	/**
     * Supprime tous les éléments du multiensemble.
     */
	public void clear() 
	{
		hash.clear();
		size = 0;
		assert isConsistent();
	}
	
	
	/**
     * Renvoie le nombre total d’occurrences (tous éléments confondus).
     *
     * @return la taille totale du multiensemble
     */
	public int size() 
	{
		return size;
	}
	

	
	
	/**
     * Renvoie la liste des éléments distincts présents dans le multiensemble.
     *
     * @return une liste contenant chaque élément unique
     */
	public List<T> element()
	{
		return new ArrayList<>(hash.keySet());
	}
	
	
	
	/**
    * Compare deux éléments selon leur nombre d’occurrences dans le multiensemble.
    * Renvoie :
    * 
    * - 1 si {@code o1} apparaît moins souvent que {@code o2}
    * - 0 s’ils apparaissent autant de fois
    * - -1 si {@code o1} apparaît plus souvent que {@code o2}
    *
    * @param o1 premier élément
    * @param o2 second élément
    * @return un entier représentant l’ordre de comparaison
    */
	public int compare(T o1, T o2) 
	{
		if(hash.get(o1)<hash.get(o2)) return 1;
		if(hash.get(o1)==hash.get(o2)) return 0;
		return -1;
	}
	
	
	
	/**
     * Retourne une représentation textuelle du multiensemble.
     *
     * @return une chaîne du type {@code [elem1:count1; elem2:count2; ...]}
     */
	public String toString() 
	{
		StringBuilder res = new StringBuilder();
		res.append("[");
		int count = hash.keySet().size();
		for(T it : hash.keySet()) {
			if(count == 1) {
				res.append(it +":" + hash.get(it) + "]");
			} else {
				res.append(it +":" + hash.get(it) + "; ");
			}
			count--;
		}
		return res.toString();
	}
	
	
	
	/**
     * Vérifie la cohérence interne de la structure de données.
     * 
     * Cette méthode est utilisée dans des assertions pour s’assurer que
     * toutes les occurrences sont strictement positives et que la somme des
     * compteurs correspond bien à la taille globale.
     *
     * @return {@code true} si la structure est cohérente, {@code false} sinon
     */
	public boolean isConsistent() 
	{
		int count = 0;
		for(T it : hash.keySet()) 
		{
			if(hash.get(it)<1) 
				{
				return false;
				} // Vérifie que toutes les valeurs > 0
			
			
			count += hash.get(it);
		}
		return size == count;
	}
	
	
	/**
     * Retourne un itérateur sur tous les éléments du multiensemble,
     * incluant les doublons.
     *
     * @return un itérateur parcourant toutes les occurrences
     */
	@Override
	public Iterator<T> iterator() 
	{	
		return new HashMultiSetIterator();
	}
	
	
	
	
	/**
     * Classe interne gérant l’itération sur les éléments du multiensemble.
     * Chaque élément est renvoyé autant de fois que son nombre d’occurrences.
     */
	private class HashMultiSetIterator implements Iterator<T> 
	{
	    // Itérateur sur les entrées (clé + compteur)
	    private Iterator<Map.Entry<T, Integer>> it = hash.entrySet().iterator();

	    /** Compte combien d’occurrences restent à retourner pour l’élément courant. */
	    private int currentCount = 0;
        /** Élément actuellement en cours d’itération. */
	    private T currentElement = null;

	    /**
         * Vérifie s’il reste des éléments à parcourir.
         *
         * @return {@code true} s’il reste des éléments, {@code false} sinon
         */
	    @Override
	    public boolean hasNext() 
	    {

	        if (currentCount > 0)
	        {
	            return true;
	        }
	        
	        return it.hasNext();
	    }
	    
	    /**
         * Renvoie le prochain élément du multiensemble (en tenant compte des doublons).
         *
         * @return l’élément suivant
         */
	    @Override
	    public T next() 
	    {
	        // Si on n’a plus d’occurrence à retourner pour l’élément courant
	        if (currentCount == 0) {
	            Map.Entry<T, Integer> entry = it.next();
	            currentElement = entry.getKey();
	            currentCount = entry.getValue();
	        }

	        
	        currentCount--;
	        return currentElement;
	    }

	    
	}



}
