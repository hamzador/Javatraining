import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * HackerRank — Java Dequeue.
 *
 * Enonce : n entiers, fenetre de taille m. Pour chaque fenetre
 * consecutive, nombre d'entiers DISTINCTS. Afficher le MAXIMUM.
 *
 * Sliding window + HashMap des comptes + Deque des valeurs.
 * Quand la fenetre avance : + nouveau, - ancien (si compte 0, remove key).
 * size() du map = nb distincts. O(n).
 *
 * Piege : Set de la sous-liste a chaque i = O(n*m) TLE (n=10^5, m=10^5).
 * subList + HashSet recréé = trop lent.
 */
public class JavaDequeue {

    public static int maxUniqueInWindow(int[] arr, int m) {
        Map<Integer, Integer> freq = new HashMap<>();
        Deque<Integer> window = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i < arr.length; i++) {
            window.addLast(arr[i]);
            freq.merge(arr[i], 1, Integer::sum);
            if (window.size() > m) {
                int old = window.removeFirst();
                int left = freq.get(old) - 1;
                if (left == 0) {
                    freq.remove(old);
                } else {
                    freq.put(old, left);
                }
            }
            if (window.size() == m) {
                best = Math.max(best, freq.size());
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxUniqueInWindow(new int[] { 5, 3, 5, 2, 3, 2 }, 3)); // 3
        System.out.println(maxUniqueInWindow(new int[] { 1, 2, 3, 4, 5 }, 2));    // 2
        System.out.println(maxUniqueInWindow(new int[] { 1, 1, 1, 1 }, 2));       // 1
    }
}
