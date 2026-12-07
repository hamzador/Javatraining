import java.util.Arrays;

/**
 * HackerRank — Non-Divisible Subset. Implementation MEDIUM.
 *
 * Enonce : plus grand sous-ensemble tel qu'AUCUNE paire n'a une
 * somme divisible par k.
 *
 * Cle : (a+b) % k == 0 <=> a%k + b%k == 0 ou k.
 * On groupe par reste r = S[i] % k.
 *  - reste 0 : AU PLUS 1 element (deux 0-mod somment a 0 mod k)
 *  - reste k/2 si k pair : AU PLUS 1
 *  - pour r et k-r : on prend le PLUS GROS des deux groupes
 *
 * O(n + k).
 *
 * Piege : prendre tous les restes sans gerer r vs k-r.
 * k=1 : tout somme est divisible -> reponse 1.
 */
public class NonDivisibleSubset {

    public static int nonDivisibleSubset(int k, int[] s) {
        int[] remainder = new int[k];
        for (int value : s) {
            remainder[value % k]++;
        }
        int size = Math.min(remainder[0], 1);
        for (int r = 1; r <= k / 2; r++) {
            if (r == k - r) { // k pair, r = k/2
                size += Math.min(remainder[r], 1);
            } else {
                size += Math.max(remainder[r], remainder[k - r]);
            }
        }
        return size;
    }

    public static void main(String[] args) {
        System.out.println(nonDivisibleSubset(3, new int[] { 1, 7, 2, 4 })); // 3
        System.out.println(nonDivisibleSubset(4, new int[] { 19, 10, 12, 10, 24, 25, 22 })); // 3
        System.out.println(nonDivisibleSubset(1, new int[] { 1, 2, 3 })); // 1
        System.out.println(Arrays.toString(new int[] { nonDivisibleSubset(7, new int[] { 278, 576, 496, 727, 410, 31, 265, 560, 191, 167 }) }));
    }
}
