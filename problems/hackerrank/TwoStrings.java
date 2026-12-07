import java.util.HashSet;
import java.util.Set;

/**
 * HackerRank — Two Strings. Interview Prep Kit dictionaries.
 *
 * Enonce : deux chaines s1, s2. Partagent-elles au moins UNE
 * sous-chaine non vide ? (sous-chaine = contigue)
 *
 * Piege d'enonce : "substring" ici se reduit a "au moins une LETTRE
 * en commun". Pourquoi ? Toute sous-chaine de longueur 1 est une
 * sous-chaine. Donc il suffit d'un caractere partage.
 *
 * Set des chars de s1, puis un parcours de s2. O(|s1|+|s2|).
 *
 * Si on avait demande une sous-chaine de longueur >= 2, ce serait
 * un autre probleme (suffix array / rolling hash).
 */
public class TwoStrings {

    public static boolean twoStrings(String s1, String s2) {
        Set<Character> seen = new HashSet<>();
        for (int i = 0; i < s1.length(); i++) {
            seen.add(s1.charAt(i));
        }
        for (int i = 0; i < s2.length(); i++) {
            if (seen.contains(s2.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(twoStrings("hello", "world")); // true  ('o'/'l')
        System.out.println(twoStrings("hi", "world"));    // false
        System.out.println(twoStrings("wouldyoulikefries", "abcabcabcabcabcabc")); // false
    }
}
