/**
 * HackerRank — The Power Sum. Recursion.
 *
 * Enonce : nombre de facons d'ecrire X comme somme de puissances
 * N-iemes de naturels DISTINCTS positifs.
 * X=10, N=2 : 1^2+3^2 = 10  -> 1 facon.
 * X=100 N=2 : 3 facons (10^2 ; 6^2+8^2 ; 1^2+3^2+4^2+5^2+7^2).
 *
 * Backtracking : a partir de `from`, on essaie from^N, (from+1)^N...
 * tant que <= restant. Compte les chemins qui tombent a 0.
 *
 * Elagage : from^N > remaining -> stop.
 * O(2^{X^{1/N}}) petit car X<=1000.
 *
 * Piege : reutiliser le meme nombre. 0^N. Ordre (ensembles, pas
 * permutations) : en forcant from croissant on deduplique.
 */
public class PowerSum {

    public static int powerSum(int x, int n) {
        return dfs(x, n, 1);
    }

    private static int dfs(int remaining, int n, int from) {
        if (remaining == 0) {
            return 1;
        }
        int ways = 0;
        for (int i = from; ; i++) {
            long pow = 1;
            for (int k = 0; k < n; k++) {
                pow *= i;
                if (pow > remaining) {
                    break;
                }
            }
            if (pow > remaining) {
                break;
            }
            ways += dfs(remaining - (int) pow, n, i + 1);
        }
        return ways;
    }

    public static void main(String[] args) {
        System.out.println(powerSum(10, 2));  // 1
        System.out.println(powerSum(100, 2)); // 3  (10^2 ; 6^2+8^2 ; 1+3+4+5+7 ^2)
        System.out.println(powerSum(100, 3)); // 1
    }
}
