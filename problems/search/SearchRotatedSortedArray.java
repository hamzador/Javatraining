/**
 * Search in Rotated Sorted Array.
 *
 * Enonce : tableau TRIÉ puis pivote a un index inconnu (ex: [4,5,6,7,0,1,2]).
 * Chercher target en O(log n). Pas de doublons dans la version I.
 *
 * Idee : une des deux moities [left, mid] ou [mid, right] est encore triee.
 * On identifie laquelle, puis on decide si target est DANS cette moitie.
 *
 * O(log n) temps, O(1) espace.
 *
 * Pieges :
 *  - version II avec doublons : nums[left]==nums[mid]==nums[right]
 *    on ne peut plus savoir, il faut left++ / right-- -> O(n) pire cas
 *  - Find Minimum in Rotated Sorted Array est le meme pattern
 *    (on cherche le "coude", pas une valeur)
 */
public class SearchRotatedSortedArray {

    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[mid]) {
                // Moitie gauche triee
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                // Moitie droite triee
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    /** Index du minimum = nombre de rotations. */
    public static int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                left = mid + 1; // le min est a droite
            } else {
                right = mid;    // mid peut etre le min
            }
        }
        return nums[left];
    }

    public static void main(String[] args) {
        int[] nums = { 4, 5, 6, 7, 0, 1, 2 };
        System.out.println(search(nums, 0)); // 4
        System.out.println(search(nums, 3)); // -1
        System.out.println(findMin(nums));   // 0
    }
}
