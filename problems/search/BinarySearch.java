/**
 * Binary Search — a savoir ecrire SANS bug, les yeux fermes.
 *
 * Enonce : tableau TRIE. Trouver l'indice de target, ou -1.
 *
 * Invariant : la reponse, si elle existe, est dans [left, right] inclus.
 * On prend mid = left + (right - left) / 2  et PAS (left+right)/2
 * pour eviter l'overflow (piege classique Java/C++).
 *
 * O(log n) temps, O(1) espace.
 *
 * Pieges :
 *  - boucle while (left <= right) vs left < right : selon l'invariant
 *  - right = mid vs mid-1 : si tu ne reduis pas l'intervalle -> boucle infinie
 *  - tableau non trie : binary search est FAUX (le dire a l'intervieweur)
 */
public class BinarySearch {

    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2; // anti-overflow
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                left = mid + 1; // target est a droite
            } else {
                right = mid - 1; // target est a gauche
            }
        }
        return -1;
    }

    /**
     * Borne gauche : premier indice ou nums[i] >= target (lower bound).
     * Tres utile pour "insert position" (Search Insert Position).
     */
    public static int lowerBound(int[] nums, int target) {
        int left = 0;
        int right = nums.length; // sentinelle : peut valoir n
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static void main(String[] args) {
        int[] nums = { -1, 0, 3, 5, 9, 12 };
        System.out.println(search(nums, 9));  // 4
        System.out.println(search(nums, 2));  // -1
        System.out.println(lowerBound(nums, 4)); // 3 (devant le 5)
    }
}
