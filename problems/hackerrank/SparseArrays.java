import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * HackerRank — Sparse Arrays.
 *
 * Enonce : strings[], queries[]. Pour chaque query, combien de fois
 * apparait-elle EXACTEMENT dans strings (egalite complete).
 *
 * HashMap string -> count, puis lookup. O(n + q).
 *
 * Piege : startsWith / contains au lieu d'equals. "ab" ne compte
 * pas dans "abc". Construction de map a chaque query = TLE.
 */
public class SparseArrays {

    public static int[] matchingStrings(String[] strings, String[] queries) {
        Map<String, Integer> freq = new HashMap<>();
        for (String s : strings) {
            freq.merge(s, 1, Integer::sum);
        }
        int[] result = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            result[i] = freq.getOrDefault(queries[i], 0);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(matchingStrings(
                new String[] { "aba", "baba", "aba", "xzxb" },
                new String[] { "aba", "xzxb", "ab" }))); // [2, 1, 0]
    }
}
