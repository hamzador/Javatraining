/**
 * HackerRank — Array Manipulation. Interview Prep Kit HARD.
 *
 * Enonce : tableau de n zeros (n jusqu'a 10^7). m operations
 * "ajouter k a tous les indices de a a b" (1-based inclus).
 * Retourner la valeur MAXIMALE finale.
 *
 * Naif : boucler a..b a chaque query -> O(n*m) = 10^7 * 10^5 = TLE.
 *
 * Difference array (prefix) :
 *   diff[a]   += k
 *   diff[b+1] -= k   (si b+1 <= n)
 * Un parcours prefixe reconstitue le tableau. Le max pendant ce
 * parcours est la reponse.
 *
 * O(m + n) temps, O(n) espace. CLASSIC trick HackerRank.
 *
 * Piege : indices 1-based. Utiliser long : n*k peut depasser int
 * (10^7 * 10^9).
 */
public class ArrayManipulation {

    public static long arrayManipulation(int n, int[][] queries) {
        long[] diff = new long[n + 2]; // 1-based + sentinelle b+1
        for (int[] q : queries) {
            int a = q[0];
            int b = q[1];
            int k = q[2];
            diff[a] += k;
            diff[b + 1] -= k;
        }
        long current = 0;
        long max = 0;
        for (int i = 1; i <= n; i++) {
            current += diff[i];
            if (current > max) {
                max = current;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[][] queries = {
                { 1, 2, 100 },
                { 2, 5, 100 },
                { 3, 4, 100 }
        };
        System.out.println(arrayManipulation(5, queries)); // 200
        int[][] q2 = { { 1, 5, 3 }, { 4, 8, 7 }, { 6, 9, 1 } };
        System.out.println(arrayManipulation(10, q2)); // 10
    }
}
