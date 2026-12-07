/**
 * HackerRank — Common Child. Interview Prep Kit HARD (LCS).
 *
 * Enonce : "child" = sous-sequence (pas forcement contigue) obtenue
 * en supprimant 0..n caracteres SANS changer l'ordre.
 * Plus longue child COMMUNE a s1 et s2. |s| jusqu'a 5000.
 *
 * C'est le LCS (Longest Common Subsequence).
 * dp[i][j] = LCS de s1[0..i) et s2[0..j)
 *   si s1[i-1]==s2[j-1] : 1 + dp[i-1][j-1]
 *   sinon : max(dp[i-1][j], dp[i][j-1])
 *
 * O(n*m) temps. Espace O(n*m) trop gros ? On garde 2 lignes -> O(min).
 *
 * Piege : ce n'est PAS la plus longue sous-CHAINE commune (contigue).
 * "ABCD" / "ABDC" -> "ABD" ou "ABC" = 3, pas 2.
 * Recursif naif 2^n = TLE.
 */
public class CommonChild {

    public static int commonChild(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        int[] prev = new int[m + 1];
        int[] curr = new int[m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    curr[j] = prev[j - 1] + 1;
                } else {
                    curr[j] = Math.max(prev[j], curr[j - 1]);
                }
            }
            int[] tmp = prev;
            prev = curr;
            curr = tmp;
            // curr va etre ecrase ; pas besoin de fill 0 car col 0 reste 0
            curr[0] = 0;
        }
        return prev[m];
    }

    public static void main(String[] args) {
        System.out.println(commonChild("HARRY", "SALLY"));     // 2  (AY)
        System.out.println(commonChild("AA", "BB"));           // 0
        System.out.println(commonChild("SHINCHAN", "NOHARAAA")); // 3 (NHA)
        System.out.println(commonChild("ABCDEF", "FBDAMN"));   // 2  (BD)
        System.out.println(commonChild("ABCD", "ABDC"));       // 3
    }
}
