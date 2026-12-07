/**
 * HackerRank — Abbreviation. DP Interview Prep Kit.
 *
 * Enonce : a minuscules/majuscules, b UNIQUEMENT majuscules.
 * Operations sur a :
 *  - supprimer une minuscule
 *  - mettre une minuscule en majuscule
 *  - une majuscule de a ne peut PAS etre changee ni supprimee
 * Peut-on transformer a en b ?
 *
 * dp[i][j] = a[0..i) peut devenir b[0..j)
 * Transitions pour a[i-1] :
 *  - si majuscule : DOIT matcher b[j-1], sinon faux
 *  - si minuscule : (upper == b[j-1] ET dp[i-1][j-1]) OU dp[i-1][j] (delete)
 *
 * O(|a|*|b|) temps. Espace 2 lignes possible.
 *
 * Piege : "AbcDE" / "ABDE" = YES (b->B ou delete... wait A matches,
 * b can become B, c delete, DE match). "AbcDE"/"AFDE" = NO (c can't
 * become F, and C leftover isn't in b... actually C is lowercase so
 * can delete, but then we need F from somewhere - no).
 */
public class Abbreviation {

    public static String abbreviation(String a, String b) {
        int n = a.length();
        int m = b.length();
        boolean[][] dp = new boolean[n + 1][m + 1];
        dp[0][0] = true;
        for (int i = 1; i <= n; i++) {
            char ca = a.charAt(i - 1);
            dp[i][0] = dp[i - 1][0] && Character.isLowerCase(ca);
            for (int j = 1; j <= m; j++) {
                char cb = b.charAt(j - 1);
                if (Character.isUpperCase(ca)) {
                    dp[i][j] = ca == cb && dp[i - 1][j - 1];
                } else {
                    boolean consume = Character.toUpperCase(ca) == cb && dp[i - 1][j - 1];
                    boolean skip = dp[i - 1][j];
                    dp[i][j] = consume || skip;
                }
            }
        }
        return dp[n][m] ? "YES" : "NO";
    }

    public static void main(String[] args) {
        System.out.println(abbreviation("AbcDE", "ABDE")); // YES
        System.out.println(abbreviation("AbcDE", "AFDE")); // NO
        System.out.println(abbreviation("daBcd", "ABC"));  // YES
        System.out.println(abbreviation("KXzQ", "K"));     // NO (X et Q majuscules a coller)
    }
}
