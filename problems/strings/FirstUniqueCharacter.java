/**
 * First Unique Character in a String.
 *
 * Enonce : indice du premier caractere qui n'apparait QU'UNE fois.
 * "leetcode" -> 0 ('l'). "loveleetcode" -> 2 ('v'). "aabb" -> -1
 *
 * Deux passes : 1) compter  2) premier dont le compte vaut 1.
 * Alphabet anglais => int[26], O(n) temps, O(1) espace.
 *
 * Piege : une seule passe avec LinkedHashMap (ordre d'insertion)
 * marche aussi. LinkedHashMap des comptes, puis premiere entree a 1.
 * Ne PAS renvoyer le caractere si on demande l'INDICE.
 */
public class FirstUniqueCharacter {

    public static int firstUniqChar(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(firstUniqChar("leetcode"));     // 0
        System.out.println(firstUniqChar("loveleetcode")); // 2
        System.out.println(firstUniqChar("aabb"));         // -1
    }
}
