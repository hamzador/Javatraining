/**
 * HackerRank — Alternating Characters.
 *
 * Enonce : chaine de A et B. Nombre MINIMAL de suppressions pour
 * qu'il n'y ait plus deux lettres identiques consecutives.
 * "AABAAB" -> 2 (les 2e A de chaque groupe) -> "ABAB"
 *
 * Optimal : on parcourt, chaque fois que s[i]==s[i-1] on compte 1.
 * C'est exactement le nombre a supprimer (on garde 1 par groupe).
 *
 * O(n) temps, O(1) espace. PAS besoin de reconstruire la chaine.
 */
public class AlternatingCharacters {

    public static int alternatingCharacters(String s) {
        int deletions = 0;
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                deletions++;
            }
        }
        return deletions;
    }

    public static void main(String[] args) {
        System.out.println(alternatingCharacters("AAAA"));    // 3
        System.out.println(alternatingCharacters("BBBBB"));   // 4
        System.out.println(alternatingCharacters("ABABABAB")); // 0
        System.out.println(alternatingCharacters("BABABA"));  // 0
        System.out.println(alternatingCharacters("AAABBB"));  // 4
    }
}
