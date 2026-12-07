import java.util.Arrays;

/**
 * Product of Array Except Self.
 *
 * Enonce : answer[i] = produit de tous les nums SAUF nums[i].
 * INTERDIT d'utiliser la division. O(n) temps.
 *
 * Idee : prefixe[i] = produit a GAUCHE de i
 *        suffixe[i] = produit a DROITE de i
 *        answer[i] = prefixe[i] * suffixe[i]
 *
 * Optimisation : un seul tableau reponse. 1ere passe = prefixe,
 * 2e passe de droite a gauche accumule le suffixe.
 *
 * O(n) temps, O(1) espace extra (le tableau reponse ne compte pas).
 *
 * Piege : "je divise le produit total par nums[i]" — interdit, et
 * casse avec les 0 (division par zero). Gerer 0/2 zeros est un piege
 * de la version AVEC division.
 */
public class ProductExceptSelf {

    public static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];

        // answer[i] = produit des elements STRICTEMENT a gauche
        answer[0] = 1;
        for (int i = 1; i < n; i++) {
            answer[i] = answer[i - 1] * nums[i - 1];
        }

        // right = produit des elements STRICTEMENT a droite
        int right = 1;
        for (int i = n - 1; i >= 0; i--) {
            answer[i] *= right;
            right *= nums[i];
        }
        return answer;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(productExceptSelf(new int[] { 1, 2, 3, 4 })));
        // [24, 12, 8, 6]
        System.out.println(Arrays.toString(productExceptSelf(new int[] { -1, 1, 0, -3, 3 })));
        // [0, 0, 9, 0, 0]
    }
}
