import java.util.HashSet;
import java.util.Set;

/**
 * Contains Duplicate.
 *
 * Enonce : true s'il existe au moins une valeur en double.
 *
 * HashSet : O(n) temps, O(n) espace. OPTIMAL en temps moyen.
 * Trier puis comparer voisins : O(n log n) temps, O(1) espace extra
 * (si on a le droit de muter le tableau). Mentionner les DEUX.
 *
 * Piege : Integer overflow n'est pas un sujet ici, mais
 * "duplicate adjacent after sort" vs HashSet selon la contrainte memoire.
 */
public class ContainsDuplicate {

    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            // add renvoie false si l'element etait deja present
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[] { 1, 2, 3, 1 })); // true
        System.out.println(containsDuplicate(new int[] { 1, 2, 3, 4 })); // false
    }
}
