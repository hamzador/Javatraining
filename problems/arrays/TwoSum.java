import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Two Sum — LE probleme le plus pose en entretien.
 *
 * Enonce : etant donne un tableau d'entiers nums et une cible target,
 * retourner les indices de DEUX nombres dont la somme vaut target.
 * On suppose exactement une solution, et on ne peut pas utiliser le meme
 * element deux fois.
 *
 * Exemple : nums = [2, 7, 11, 15], target = 9  ->  [0, 1]  car 2 + 7 = 9
 *
 * Piege classique : "retourner les VALEURS" vs "retourner les INDICES".
 * Si on trie, on perd les indices d'origine (sauf a les stocker).
 *
 * Complexite optimale : O(n) temps, O(n) espace.
 */
public class TwoSum {

    /**
     * Solution optimale : une passe avec HashMap.
     *
     * Idee : pour chaque nums[i], le complementaire est target - nums[i].
     * Si on l'a deja vu, on a la paire. Sinon on mémorise (valeur -> indice).
     *
     * Pourquoi HashMap et pas deux boucles ?
     * La naivete est O(n^2). Le HashMap transforme "existe-t-il x ?" en O(1) amorti.
     */
    public static int[] twoSum(int[] nums, int target) {
        // valeur -> indice ou on l'a vue
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            // containsKey : O(1) amorti. On cherche le partenaire AVANT d'inserer
            // nums[i], ce qui garantit qu'on n'utilise pas le meme indice deux fois.
            if (seen.containsKey(complement)) {
                return new int[] { seen.get(complement), i };
            }

            seen.put(nums[i], i);
        }

        // Selon l'enonce, on n'arrive jamais ici.
        throw new IllegalArgumentException("Aucune paire ne somme a " + target);
    }

    /**
     * Variante "two pointers" : UNIQUEMENT si le tableau est deja trie
     * (Two Sum II) ou si on peut retourner les VALEURS, pas les indices.
     * O(n) temps apres tri O(n log n), O(1) espace.
     */
    public static int[] twoSumSorted(int[] sortedNums, int target) {
        int left = 0;
        int right = sortedNums.length - 1;
        while (left < right) {
            int sum = sortedNums[left] + sortedNums[right];
            if (sum == target) {
                return new int[] { left, right };
            }
            // Tableau trie : trop petit -> avancer a gauche, trop grand -> reculer a droite.
            if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        throw new IllegalArgumentException("Aucune paire");
    }

    public static void main(String[] args) {
        int[] nums = { 2, 7, 11, 15 };
        System.out.println(Arrays.toString(twoSum(nums, 9))); // [0, 1]

        int[] withNegatives = { 3, 2, 4 };
        System.out.println(Arrays.toString(twoSum(withNegatives, 6))); // [1, 2]
    }
}
