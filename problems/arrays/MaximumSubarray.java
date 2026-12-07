/**
 * Maximum Subarray — algorithme de Kadane.
 *
 * Enonce : sous-tableau CONTIGU de somme maximale.
 * [-2, 1, -3, 4, -1, 2, 1, -5, 4] -> [4, -1, 2, 1] somme 6
 *
 * Idee de Kadane : a chaque indice i, le meilleur sous-tableau
 * qui se TERMINE en i vaut soit nums[i] tout seul, soit
 * nums[i] + meilleur sous-tableau qui se terminait en i-1.
 *
 * On jette le prefixe des qu'il devient negatif (il ne peut
 * qu'empirer la suite).
 *
 * O(n) temps, O(1) espace. Divide & conquer O(n log n) existe
 * mais n'est PAS l'attendu en entretien (sauf si on le demande).
 *
 * Piege : tableau tout negatif. La reponse est le plus grand
 * element (un sous-tableau d'un seul element), PAS 0.
 * (Sauf si le probleme autorise le sous-tableau vide.)
 */
public class MaximumSubarray {

    public static int maxSubArray(int[] nums) {
        int current = nums[0];
        int best = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Soit on recommence ici, soit on prolonge.
            current = Math.max(nums[i], current + nums[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 })); // 6
        System.out.println(maxSubArray(new int[] { -3, -1, -2 })); // -1
    }
}
