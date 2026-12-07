/**
 * Jump Game.
 *
 * Enonce : nums[i] = longueur de saut MAXIMALE depuis i.
 * Peut-on atteindre le dernier index depuis 0 ?
 *
 * Greedy : farthest = plus loin atteignable. Si i depasse farthest,
 * on est bloque. Si farthest >= last, true.
 *
 * O(n) temps, O(1) espace. DP O(n^2) est trop lent.
 *
 * Jump Game II = NOMBRE MINIMAL de sauts (autre greedy : fenetre).
 * Ne pas confondre.
 */
public class JumpGame {

    public static boolean canJump(int[] nums) {
        int farthest = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > farthest) {
                return false;
            }
            farthest = Math.max(farthest, i + nums[i]);
        }
        return true;
    }

    /** Nombre minimal de sauts (Jump Game II). */
    public static int jump(int[] nums) {
        int jumps = 0;
        int end = 0;
        int farthest = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);
            if (i == end) {
                jumps++;
                end = farthest;
            }
        }
        return jumps;
    }

    public static void main(String[] args) {
        System.out.println(canJump(new int[] { 2, 3, 1, 1, 4 })); // true
        System.out.println(canJump(new int[] { 3, 2, 1, 0, 4 })); // false
        System.out.println(jump(new int[] { 2, 3, 1, 1, 4 }));    // 2
    }
}
