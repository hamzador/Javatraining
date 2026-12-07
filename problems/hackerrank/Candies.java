/**
 * HackerRank — Candies. DP / greedy Interview Prep Kit.
 *
 * Enonce : n enfants en ligne, notes arr[i]. Distribuer des bonbons :
 *  - au moins 1 chacun
 *  - si note STRICTEMENT superieure a un voisin, STRICTEMENT plus de bonbons
 * Minimiser le total.
 *
 * Idee : 2 passes.
 *  Gauche -> droite : si arr[i] > arr[i-1], left[i] = left[i-1]+1 else 1
 *  Droite -> gauche : idem avec le voisin de droite
 *  Bonbons[i] = max(left[i], right[i])
 *
 * Pourquoi max : on satisfait la contrainte la plus exigeante des 2 cotes.
 * O(n) temps, O(n) espace (on peut fusionner en 1 tableau).
 *
 * Piege : notes EGALES -> pas de contrainte (chacun peut avoir 1).
 * [1,2,2] -> 1,2,1 total 4. PAS 1,2,2.
 */
public class Candies {

    public static long candies(int n, int[] arr) {
        int[] give = new int[n];
        give[0] = 1;
        for (int i = 1; i < n; i++) {
            give[i] = arr[i] > arr[i - 1] ? give[i - 1] + 1 : 1;
        }
        for (int i = n - 2; i >= 0; i--) {
            if (arr[i] > arr[i + 1]) {
                give[i] = Math.max(give[i], give[i + 1] + 1);
            }
        }
        long total = 0;
        for (int g : give) {
            total += g;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(candies(3, new int[] { 1, 2, 2 }));           // 4
        System.out.println(candies(10, new int[] { 2, 4, 2, 6, 1, 7, 8, 9, 2, 1 })); // 19
        System.out.println(candies(8, new int[] { 2, 4, 3, 5, 2, 6, 4, 5 })); // 12
    }
}
