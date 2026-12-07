import java.util.HashMap;
import java.util.Map;

/**
 * HackerRank — Hash Tables: Ransom Note (ctci-ransom-note).
 *
 * Enonce : magazine[] = mots dispo, note[] = mots a composer.
 * Chaque mot du magazine sert AU PLUS une fois (case-sensitive).
 * "Yes" si on peut ecrire la note, sinon "No".
 *
 * HashMap des comptes du magazine, puis on decremente pour la note.
 * Des qu'un compte passe sous 0 -> No.
 *
 * O(|magazine| + |note|) temps.
 *
 * Piege : case-sensitive ("two" != "Two"). Ne PAS tout lowercaser.
 * Un Set ne suffit pas : les doublons comptent (2x "the" dans la note
 * exiges 2x "the" dans le magazine).
 */
public class RansomNote {

    public static boolean checkMagazine(String[] magazine, String[] note) {
        Map<String, Integer> stock = new HashMap<>();
        for (String word : magazine) {
            stock.merge(word, 1, Integer::sum);
        }
        for (String word : note) {
            int left = stock.getOrDefault(word, 0) - 1;
            if (left < 0) {
                return false;
            }
            stock.put(word, left);
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(checkMagazine(
                new String[] { "give", "me", "one", "grand", "today", "night" },
                new String[] { "give", "one", "grand", "today" })); // true
        System.out.println(checkMagazine(
                new String[] { "two", "times", "three", "is", "not", "four" },
                new String[] { "two", "times", "two", "is", "four" })); // false
        System.out.println(checkMagazine(
                new String[] { "Ivellios", "two" },
                new String[] { "two", "Two" })); // false (case)
    }
}
