/**
 * Climbing Stairs — intro classique a la programmation dynamique.
 *
 * Enonce : un escalier de n marches. A chaque pas tu montes 1 ou 2 marches.
 * Combien de facons DISTINCTES d'arriver en haut ?
 *
 * Recurrence : ways(n) = ways(n-1) + ways(n-2)
 *   - dernier pas = 1 marche  => il restait n-1
 *   - dernier pas = 2 marches => il restait n-2
 * C'est Fibonacci. ways(1)=1, ways(2)=2.
 *
 * Recursif naif : O(2^n) — a ne JAMAIS proposer comme solution finale.
 * DP tableau : O(n) temps / O(n) espace.
 * Optimisation : on n'a besoin que des 2 precedents -> O(1) espace.
 *
 * Piege : n=1. Beaucoup de gens ecrivent dp[2] sans gerer n < 2.
 */
public class ClimbingStairs {

    public static int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }
        int twoBack = 1; // ways(1)
        int oneBack = 2; // ways(2)
        for (int i = 3; i <= n; i++) {
            int current = oneBack + twoBack;
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(2)); // 2  : 1+1, 2
        System.out.println(climbStairs(3)); // 3  : 1+1+1, 1+2, 2+1
        System.out.println(climbStairs(5)); // 8
    }
}
