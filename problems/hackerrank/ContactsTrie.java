import java.util.ArrayList;
import java.util.List;

/**
 * HackerRank — Contacts (Trie). Trees / Tries.
 *
 * Enonce : operations
 *  add word
 *  find prefix  -> combien de mots AJOUTES commencent par prefix
 *
 * Naive : liste + startsWith = TLE (n=10^5).
 *
 * Trie : chaque noeud a 26 enfants + un compteur "combien de mots
 * passent par ici". add incremente le chemin. find = compteur du
 * noeud prefixe, 0 s'il n'existe pas.
 *
 * O(|word|) par operation.
 *
 * Piege : "find" compte les mots, pas les noeuds. Un mot egal au
 * prefixe COMPTE (prefixe de lui-meme).
 */
public class ContactsTrie {

    private static class Node {
        final Node[] next = new Node[26];
        int wordsThrough;
    }

    private final Node root = new Node();

    public void add(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (node.next[idx] == null) {
                node.next[idx] = new Node();
            }
            node = node.next[idx];
            node.wordsThrough++;
        }
    }

    public int find(String prefix) {
        Node node = root;
        for (int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';
            if (node.next[idx] == null) {
                return 0;
            }
            node = node.next[idx];
        }
        return node.wordsThrough;
    }

    public static List<Integer> contacts(List<String[]> queries) {
        ContactsTrie trie = new ContactsTrie();
        List<Integer> result = new ArrayList<>();
        for (String[] q : queries) {
            if ("add".equals(q[0])) {
                trie.add(q[1]);
            } else {
                result.add(trie.find(q[1]));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<String[]> queries = List.of(
                new String[] { "add", "hack" },
                new String[] { "add", "hackerrank" },
                new String[] { "find", "hac" },
                new String[] { "find", "hak" }
        );
        System.out.println(contacts(queries)); // [2, 0]
    }
}
