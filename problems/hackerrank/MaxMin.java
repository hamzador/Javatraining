import java.util.Arrays;

/**
 * HackerRank — Max Min (Unfairness). Greedy.
 *
 * Enonce : choisir k elements parmi arr. Unfairness = max - min
 * du sous-ensemble. Minimiser l'unfairness.
 *
 * Trier, puis fenetre glissante de taille k : arr[i+k-1] - arr[i].
 * Le min de ces differences est optimal (sous-ensemble contigu
 * dans le tableau trie = le plus "serre").
 *
 * O(n log n).
 *
 * Piege : tester tous les C(n,k) = impossible. k=n -> max-min global.
 */
public class MaxMin {

    public static int maxMin(int k, int[] arr) {
        Arrays.sort(arr);
        int best = Integer.MAX_VALUE;
        for (int i = 0; i + k - 1 < arr.length; i++) {
            best = Math.min(best, arr[i + k - 1] - arr[i]);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxMin(2, new int[] { 1, 4, 7, 2 })); // 1  (1,2)
        System.out.println(maxMin(3, new int[] { 10, 100, 300, 200, 1000, 20, 30 })); // 20 (10,20,30)
        System.out.println(maxMin(4, new int[] { 1, 2, 3, 4, 10, 20, 30, 40, 100, 200 })); // 3
    }
}
