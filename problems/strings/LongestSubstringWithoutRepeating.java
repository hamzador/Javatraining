import java.util.HashMap;
import java.util.Map;

/**
 * Longest Substring Without Repeating Characters — sliding window.
 *
 * Enonce : plus longue SOUS-CHAINE (contigue) sans caractere repete.
 * "abcabcbb" -> "abc" longueur 3.  "bbbbb" -> 1.  "pwwkew" -> "wke" = 3
 *
 * Fenetre [left, right] : on avance right. Si s[right] est deja dans
 * la fenetre, on saute left JUSTE APRES la precedente occurrence.
 *
 * HashMap char -> dernier indice vu. O(n) temps, O(min(n, alphabet)) espace.
 *
 * Piege : "abba". Si on fait left = lastIndex+1 SANS max(),
 * left peut RECULER et compter deux fois le meme caractere.
 * D'ou left = Math.max(left, lastIndex + 1).
 */
public class LongestSubstringWithoutRepeating {

    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        int left = 0;
        int best = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastIndex.containsKey(c)) {
                // On ne recule jamais left (cas "abba").
                left = Math.max(left, lastIndex.get(c) + 1);
            }
            lastIndex.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(lengthOfLongestSubstring("pwwkew"));   // 3
        System.out.println(lengthOfLongestSubstring("abba"));     // 2
    }
}
