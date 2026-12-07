import java.util.Arrays;

/**
 * HackerRank — Greedy Florist.
 *
 * Enonce : n fleurs, prix c[i], k personnes. La x-ieme fleur
 * ACHETEE par une personne coute (x) * prix original
 * (0-based : 1er achat *1, 2e *2...). Minimiser le total.
 *
 * Greedy : trier les prix DESC, les plus cheres d'abord
 * (elles auront le plus petit multiplicateur).
 * multiplicateur = 1 + (rang / k)  ou rang = 0..n-1 dans l'ordre d'achat.
 *
 * O(n log n).
 *
 * Piege : trier ASC (les cheres prennent *grand). k=1 : tout s'additionne
 * 1*c0+2*c1+... donc cheres d'abord reste vrai.
 */
public class GreedyFlorist {

    public static int getMinimumCost(int k, int[] c) {
        Arrays.sort(c);
        int total = 0;
        int purchased = 0;
        for (int i = c.length - 1; i >= 0; i--) {
            int multiplier = 1 + purchased / k;
            total += multiplier * c[i];
            purchased++;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(getMinimumCost(3, new int[] { 2, 5, 6 }));       // 13
        System.out.println(getMinimumCost(2, new int[] { 2, 5, 6 }));       // 15
        System.out.println(getMinimumCost(3, new int[] { 1, 3, 5, 7, 9 })); // 29
    }
}
