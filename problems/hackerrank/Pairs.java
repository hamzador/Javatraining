import java.util.HashSet;
import java.util.Set;

/**
 * HackerRank — Pairs. Search.
 *
 * Enonce : nombre de paires (i, j) i < j telles que |arr[i]-arr[j]| = k.
 *
 * HashSet : pour chaque x, si x+k deja vu (ou x-k), +1.
 * Chaque paire est comptee une fois si on ne cherche que x+k
 * APRES avoir insere, ou seulement x-k en parcourant.
 *
 * Plus simple : tout inserer, puis pour chaque x tester x+k dans le set.
 * Chaque paire {x, x+k} une seule fois. O(n).
 *
 * Piege : k=0 -> paires de doublons. L'enonce HackerRank a des uniques
 * en general. Si doublons, il faut un Map de comptes.
 */
public class Pairs {

    public static int pairs(int k, int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int x : arr) {
            set.add(x);
        }
        int count = 0;
        for (int x : set) {
            if (set.contains(x + k)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(pairs(2, new int[] { 1, 5, 3, 4, 2 })); // 3  (1,3)(2,4)(3,5)
        System.out.println(pairs(1, new int[] { 1, 2, 3, 4 }));    // 3
    }
}
