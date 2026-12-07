/**
 * House Robber — DP 1D classique.
 *
 * Enonce : maisons en ligne, nums[i] = butin. On ne peut pas voler
 * deux maisons ADJACENTES. Maximiser le butin.
 *
 * Recurrence : rob(i) = max( nums[i] + rob(i-2) , rob(i-1) )
 *   - je vole i  => je ne peux pas i-1
 *   - je saute i => je prends le meilleur jusqu'a i-1
 *
 * O(n) temps, O(1) espace (2 variables).
 *
 * Piege : House Robber II = maisons en CERCLE (premiere et derniere
 * adjacentes). On resout 2 sous-problemes : sans la premiere, sans
 * la derniere, puis max des deux.
 */
public class HouseRobber {

    public static int rob(int[] nums) {
        int prev2 = 0; // meilleur jusqu'a i-2
        int prev1 = 0; // meilleur jusqu'a i-1
        for (int money : nums) {
            int current = Math.max(prev1, prev2 + money);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    /** Maisons en cercle. */
    public static int robCircle(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        return Math.max(
                robRange(nums, 0, nums.length - 2),
                robRange(nums, 1, nums.length - 1)
        );
    }

    private static int robRange(int[] nums, int start, int endInclusive) {
        int prev2 = 0;
        int prev1 = 0;
        for (int i = start; i <= endInclusive; i++) {
            int current = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[] { 1, 2, 3, 1 }));       // 4
        System.out.println(rob(new int[] { 2, 7, 9, 3, 1 }));    // 12
        System.out.println(robCircle(new int[] { 2, 3, 2 }));    // 3
        System.out.println(robCircle(new int[] { 1, 2, 3, 1 })); // 4
    }
}
