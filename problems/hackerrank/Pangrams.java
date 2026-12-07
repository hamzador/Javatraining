/**
 * HackerRank — Pangrams.
 *
 * Enonce : une pangramme contient les 26 lettres (casse ignoree,
 * espaces ignores). "pangram" ou "not pangram".
 *
 * boolean[26] ou un bitset int (26 bits). O(n).
 *
 * Piege : ne compter que 'a'..'z' apres toLowerCase.
 * "We promptly judged antique ivory buckles for the next prize" = pangram.
 */
public class Pangrams {

    public static String pangrams(String s) {
        boolean[] seen = new boolean[26];
        int remaining = 26;
        for (int i = 0; i < s.length(); i++) {
            char c = Character.toLowerCase(s.charAt(i));
            if (c >= 'a' && c <= 'z' && !seen[c - 'a']) {
                seen[c - 'a'] = true;
                remaining--;
                if (remaining == 0) {
                    return "pangram";
                }
            }
        }
        return "not pangram";
    }

    public static void main(String[] args) {
        System.out.println(pangrams("We promptly judged antique ivory buckles for the next prize"));
        // pangram
        System.out.println(pangrams("We promptly judged antique ivory buckles for the prize"));
        // not pangram (manque x)
    }
}
