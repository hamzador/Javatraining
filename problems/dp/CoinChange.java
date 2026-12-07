import java.util.Arrays;

/**
 * Coin Change — DP unbounded knapsack.
 *
 * Enonce : pieces de valeurs coins[], montant amount.
 * Nombre MINIMAL de pieces pour faire exactement amount. -1 si impossible.
 * Pieces illimitees (unbounded).
 *
 * dp[x] = min pieces pour faire x.
 * dp[0] = 0. dp[x] = 1 + min(dp[x - coin]) pour chaque coin <= x.
 *
 * O(amount * coins) temps, O(amount) espace.
 *
 * Pieges :
 *  - Coin Change II = nombre de COMBINAISONS, pas le min de pieces
 *  - greedy (toujours la plus grosse piece) est FAUX en general
 *    (coins = [1, 3, 4], amount = 6 : greedy 4+1+1=3, optimal 3+3=2)
 *  - initialiser dp a amount+1 (sentinelle "impossible"), PAS Integer.MAX_VALUE
 *    (sinon +1 overflow en negatif)
 */
public class CoinChange {

    public static int coinChange(int[] coins, int amount) {
        int inf = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, inf);
        dp[0] = 0;

        for (int x = 1; x <= amount; x++) {
            for (int coin : coins) {
                if (coin <= x) {
                    dp[x] = Math.min(dp[x], dp[x - coin] + 1);
                }
            }
        }
        return dp[amount] >= inf ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        System.out.println(coinChange(new int[] { 1, 2, 5 }, 11)); // 3  (5+5+1)
        System.out.println(coinChange(new int[] { 2 }, 3));         // -1
        System.out.println(coinChange(new int[] { 1, 3, 4 }, 6));   // 2  (3+3)
    }
}
