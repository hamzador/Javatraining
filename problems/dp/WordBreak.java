import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Word Break.
 *
 * Enonce : s peut-elle etre concatenee a partir des mots de wordDict ?
 * s = "leetcode", dict = ["leet","code"] -> true
 *
 * dp[i] = true si s[0..i) est segmentable.
 * dp[0] = true (prefixe vide).
 * Pour chaque i, on teste un j < i tel que dp[j] et s[j..i) est dans le dict.
 *
 * O(n^2 * k) naive avec substring, n = |s|.
 * Optim : HashSet du dict + maxLen pour borner la fenetre.
 *
 * Piege : greedy (prendre le plus long mot possible) echoue
 * ("aaaaaaa" vs ["aaaa","aaa"]). Il FAUT du DP ou du backtracking + memo.
 */
public class WordBreak {

    public static boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        int maxLen = 0;
        for (String w : wordDict) {
            maxLen = Math.max(maxLen, w.length());
        }

        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;

        for (int i = 1; i <= s.length(); i++) {
            int start = Math.max(0, i - maxLen);
            for (int j = start; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }

    public static void main(String[] args) {
        System.out.println(wordBreak("leetcode", List.of("leet", "code"))); // true
        System.out.println(wordBreak("applepenapple", List.of("apple", "pen"))); // true
        System.out.println(wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat"))); // false
        System.out.println(wordBreak("aaaaaaa", List.of("aaaa", "aaa"))); // true
    }
}
