package pobj.multiset;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;

/**
 * Décorateur abstrait pour la structure {@link MultiSet}.
 * <p>
 * Cette classe implémente le <em>Design Pattern Decorator</em> : elle encapsule un autre
 * {@link MultiSet} et redirige tous les appels vers celui-ci.  
 * Les sous-classes peuvent redéfinir certaines méthodes afin d’ajouter des comportements
 * supplémentaires (par exemple : journalisation, immuabilité, vérification, filtrage, etc.).
 * </p>
 *
 * <p>
 * Par défaut, ce décorateur se contente de déléguer toutes les opérations à l’objet
 * {@code decorator}.  
 * Il inclut également une vérification de cohérence après les opérations {@link #add(Object)}
 * et {@link #remove(Object)}.
 * </p>
 *
 * @param <T> le type des éléments contenus dans le multiensemble
 */
public class MultiSetDecorator<T> extends AbstractCollection<T> implements MultiSet<T> {

    /** Le multiensemble décoré, vers lequel toutes les opérations sont déléguées. */
    private final MultiSet<T> decorator;

    /**
     * Construit un décorateur autour d’un multiensemble existant.
     *
     * @param dec le multiensemble à décorer (non {@code null})
     */
    public MultiSetDecorator(MultiSet<T> dec) {
        this.decorator = dec;
    }

    /**
     * Compare deux éléments selon la méthode du multiensemble décoré.
     *
     * @param o1 premier élément à comparer
     * @param o2 second élément à comparer
     * @return le résultat de la comparaison déléguée
     */
    @Override
    public int compare(T o1, T o2) {
        return decorator.compare(o1, o2);
    }

    /**
     * Ajoute un nombre donné d’occurrences d’un élément.
     * <p>Appelle directement {@link MultiSet#add(Object, int)} sur le décoré.</p>
     *
     * @param e     l’élément à ajouter
     * @param count le nombre d’occurrences à ajouter
     * @return {@code true} si le multiensemble a été modifié
     */
    @Override
    public boolean add(T e, int count) {
        return decorator.add(e, count);
    }

    /**
     * Supprime un nombre donné d’occurrences d’un élément.
     * <p>Appelle directement {@link MultiSet#remove(Object, int)} sur le décoré.</p>
     *
     * @param e     l’élément à supprimer
     * @param count le nombre d’occurrences à retirer
     * @return {@code true} si le multiensemble a été modifié
     */
    @Override
    public boolean remove(Object e, int count) {
        return decorator.remove(e, count);
    }

    /**
     * Renvoie le nombre d’occurrences d’un élément dans le multiensemble décoré.
     *
     * @param o l’élément à compter
     * @return le nombre d’occurrences
     */
    @Override
    public int count(T o) {
        return decorator.count(o);
    }

    /**
     * Renvoie le nombre total d’éléments (avec répétitions).
     *
     * @return la taille totale du multiensemble décoré
     */
    @Override
    public int size() {
        return decorator.size();
    }

    /**
     * Renvoie la liste des éléments distincts contenus dans le multiensemble décoré.
     *
     * @return la liste des éléments uniques
     */
    @Override
    public List<T> element() {
        return decorator.element();
    }

    /**
     * Renvoie un itérateur sur les éléments du multiensemble décoré.
     *
     * @return un itérateur sur les éléments (y compris doublons)
     */
    @Override
    public Iterator<T> iterator() {
        return decorator.iterator();
    }

    /**
     * Ajoute une occurrence d’un élément au multiensemble, puis vérifie la cohérence
     * de la structure.
     *
     * @param e l’élément à ajouter
     * @return {@code true} si l’ajout a modifié le multiensemble
     * @throws InternalError si la structure interne devient incohérente
     */
    @Override
    public boolean add(T e) {
        boolean res = decorator.add(e);
        if (!decorator.isConsistent()) {
            throw new InternalError("MultiSet: structure incohérente après un add()");
        }
        return res;
    }

    /**
     * Supprime une occurrence d’un élément du multiensemble, puis vérifie la cohérence
     * de la structure.
     *
     * @param e l’élément à supprimer
     * @return {@code true} si une occurrence a été supprimée
     * @throws InternalError si la structure interne devient incohérente
     */
    @Override
    public boolean remove(Object e) {
        boolean res = decorator.remove(e);
        if (!decorator.isConsistent()) {
            throw new InternalError("MultiSet: structure incohérente après un remove()");
        }
        return res;
    }

    /**
     * Supprime tous les éléments du multiensemble décoré.
     */
    @Override
    public void clear() {
        decorator.clear();
    }

    /**
     * Retourne une représentation textuelle du multiensemble décoré.
     *
     * @return la chaîne renvoyée par {@link MultiSet#toString()}
     */
    @Override
    public String toString() {
        return decorator.toString();
    }

    /**
     * Vérifie la cohérence du multiensemble décoré.
     *
     * @return {@code true} si le multiensemble décoré est cohérent
     */
    @Override
    public boolean isConsistent() {
        return decorator.isConsistent();
    }
}
