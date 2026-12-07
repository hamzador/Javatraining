/**
 * Unique Paths.
 *
 * Enonce : grille m x n. On part de (0,0) vers (m-1, n-1).
 * Uniquement DROITE ou BAS. Combien de chemins ?
 *
 * dp[i][j] = dp[i-1][j] + dp[i][j-1]
 * Premiere ligne / colonne = 1 (un seul chemin : tout droit).
 *
 * O(m*n) temps, O(n) espace (on ne garde que la ligne precedente).
 *
 * Combinatoire : C(m+n-2, m-1). Mentionner en entretien, mais
 * attention overflow et le calcul de factorielles.
 *
 * Unique Paths II : cases bloquees. dp = 0 sur obstacle,
 * et premiere ligne/colonne se "casse" apres le 1er obstacle.
 */
public class UniquePaths {

    public static int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        dp[0] = 1;
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (col > 0) {
                    dp[col] += dp[col - 1];
                }
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        System.out.println(uniquePaths(3, 7)); // 28
        System.out.println(uniquePaths(3, 2)); // 3
    }
}
