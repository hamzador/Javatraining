/**
 * HackerRank — Sherlock and the Valid String. Interview Prep Kit.
 *
 * Enonce : une chaine est "valide" si toutes les lettres ont la MEME
 * frequence, OU si on peut la rendre telle en SUPPRIMANT exactement
 * 1 caractere (une occurrence, pas toute la lettre).
 *
 * "abc" -> oui (1,1,1)
 * "abcc" -> oui (on vire un c)
 * "abccc" -> non (virer 1 c laisse 1,1,2)
 * "aabbcd" -> non
 *
 * Strategie : histogramme des frequences de lettres, PUIS histogramme
 * de ces frequences (au plus 2 frequences distinctes).
 *
 * Cas OK :
 *  - 1 seule frequence
 *  - 2 frequences : soit une lettre apparait 1 fois (on la vire),
 *    soit la plus grande = plus petite + 1 ET une seule lettre a
 *    cette grande frequence (on vire une occurrence)
 *
 * Piege : "aabbcc" est deja valide (pas besoin de virer).
 * "aaaaabc" : 5 et 1 et 1 -> 3 frequences -> non.
 */
public class SherlockValidString {

    public static String isValid(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        int[] howManyHave = new int[s.length() + 1];
        int distinctFreq = 0;
        int minF = Integer.MAX_VALUE;
        int maxF = 0;
        for (int f : freq) {
            if (f == 0) {
                continue;
            }
            if (howManyHave[f] == 0) {
                distinctFreq++;
            }
            howManyHave[f]++;
            minF = Math.min(minF, f);
            maxF = Math.max(maxF, f);
        }

        if (distinctFreq == 1) {
            return "YES";
        }
        if (distinctFreq > 2) {
            return "NO";
        }
        // 2 frequences : minF et maxF
        boolean dropTheUniqueLetter = minF == 1 && howManyHave[minF] == 1;
        boolean dropOneFromTheHigh = maxF == minF + 1 && howManyHave[maxF] == 1;
        return (dropTheUniqueLetter || dropOneFromTheHigh) ? "YES" : "NO";
    }

    public static void main(String[] args) {
        System.out.println(isValid("abc"));      // YES
        System.out.println(isValid("abcc"));     // YES
        System.out.println(isValid("abccc"));    // NO
        System.out.println(isValid("aabbcd"));   // NO
        System.out.println(isValid("abcdefghhgfedecba")); // YES
        System.out.println(isValid("aaaabbcc")); // NO
    }
}
