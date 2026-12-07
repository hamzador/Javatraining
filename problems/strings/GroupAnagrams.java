import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Group Anagrams.
 *
 * Enonce : regrouper les mots qui sont anagrammes les uns des autres.
 * ["eat","tea","tan","ate","nat","bat"]
 * -> [["eat","tea","ate"], ["tan","nat"], ["bat"]]
 *
 * Cle HashMap = version TRIE du mot. Tous les anagrammes partagent
 * la meme cle. Alternative O(n * k) : cle = signature de frequences
 * "a2b1c0..." (k = longueur du mot).
 *
 * O(n * k log k) avec tri, O(n * k) avec signature.
 *
 * Piege : utiliser un char[] comme cle de HashMap. Un tableau n'a pas
 * d'equals/hashCode par valeur -> chaque array est une cle unique. BUG.
 * Il faut new String(sorted) ou Arrays.toString(freq).
 */
public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String word : strs) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars); // String a un vrai equals/hashCode
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        System.out.println(groupAnagrams(new String[] { "eat", "tea", "tan", "ate", "nat", "bat" }));
    }
}
