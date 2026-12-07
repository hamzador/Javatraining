import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 3Sum — extension de Two Sum, tres demandee.
 *
 * Enonce : tous les triplets uniques (i, j, k) distincts tels que
 * nums[i] + nums[j] + nums[k] == 0.
 *
 * Strategie : trier, fixer nums[i], puis two pointers sur le reste.
 * Le tri permet 1) two pointers O(n)  2) de skipper les doublons.
 *
 * O(n^2) temps, O(1) espace extra (hors resultat).
 * HashSet de triplets marche mais est plus sale (et plus de memoire).
 *
 * Pieges :
 *  - triplets dupliques : skipper nums[i] == nums[i-1], idem left/right
 *  - overflow : en Java, int suffit souvent ; en theorie utiliser long
 *  - i, left, right doivent etre 3 indices DIFFERENTS
 */
public class ThreeSum {

    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue; // meme "ancre" que le tour precedent
            }
            // Petit elagage : si le plus petit restant est deja > 0, stop.
            if (nums[i] > 0) {
                break;
            }

            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(List.of(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++; // skip doublons
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(threeSum(new int[] { -1, 0, 1, 2, -1, -4 }));
        // [[-1, -1, 2], [-1, 0, 1]]
        System.out.println(threeSum(new int[] { 0, 1, 1 })); // []
        System.out.println(threeSum(new int[] { 0, 0, 0 })); // [[0, 0, 0]]
    }
}
