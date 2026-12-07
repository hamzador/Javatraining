import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * HackerRank — Sherlock and Anagrams. Interview Prep Kit MEDIUM.
 *
 * Enonce : nombre de paires de sous-chaines (contiguës, indices
 * differents) qui sont anagrammes l'une de l'autre.
 * "abba" -> 4  : [a,a], [b,b], [ab,ba], [abb,bba]
 *
 * Idee : deux chaines sont anagrammes <=> meme signature triee.
 * On genere TOUTES les sous-chaines O(n^2), on trie chacune O(n),
 * on compte les signatures. Pour une signature vue c fois,
 * C(c, 2) = c*(c-1)/2 paires.
 *
 * O(n^2 * n log n) avec tri, n <= 100 donc OK.
 * Plus propre : signature int[26] convertie en String / Arrays.toString.
 *
 * Piege : sous-chaines de positions differentes, meme si overlap.
 * "kkkk" a BEAUCOUP de paires (toutes les paires de meme longueur).
 */
public class SherlockAndAnagrams {

    public static int sherlockAndAnagrams(String s) {
        Map<String, Integer> freq = new HashMap<>();
        int n = s.length();
        for (int i = 0; i < n; i++) {
            int[] count = new int[26];
            for (int j = i; j < n; j++) {
                count[s.charAt(j) - 'a']++;
                String sig = Arrays.toString(count); // cle stable
                freq.merge(sig, 1, Integer::sum);
            }
        }
        int pairs = 0;
        for (int c : freq.values()) {
            pairs += c * (c - 1) / 2;
        }
        return pairs;
    }

    public static void main(String[] args) {
        System.out.println(sherlockAndAnagrams("abba"));     // 4
        System.out.println(sherlockAndAnagrams("abcd"));     // 0
        System.out.println(sherlockAndAnagrams("ifailuhkqq")); // 3
        System.out.println(sherlockAndAnagrams("kkkk"));     // 10
    }
}
