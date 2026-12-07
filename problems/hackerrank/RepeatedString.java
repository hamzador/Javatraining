/**
 * HackerRank — Repeated String. Interview Prep Kit warm-up.
 *
 * Enonce : une chaine s infiniment repetee. Combien de 'a' dans
 * les n PREMIERS caracteres de cette repetition infinie ?
 *
 * Exemple : s = "aba", n = 10  -> abaabaabaa  -> 7 'a'
 *
 * Naif : construire la chaine (O(n), n jusqu'a 10^12) = TLE / OOM.
 * Optimal : compter les 'a' dans s, multiplier par (n / |s|),
 * puis ajouter le prefixe de longueur n % |s|.
 *
 * O(|s|) temps, O(1) espace. INDISPENSABLE pour passer les tests.
 *
 * Piege : n tient dans un long, PAS un int. Utiliser long partout.
 */
public class RepeatedString {

    public static long repeatedString(String s, long n) {
        long fullRepeats = n / s.length();
        int remainder = (int) (n % s.length());

        long aInS = 0;
        long aInPrefix = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'a') {
                aInS++;
                if (i < remainder) {
                    aInPrefix++;
                }
            }
        }
        return fullRepeats * aInS + aInPrefix;
    }

    public static void main(String[] args) {
        System.out.println(repeatedString("aba", 10));              // 7
        System.out.println(repeatedString("a", 1_000_000_000_000L)); // 1000000000000
        System.out.println(repeatedString("abcac", 10));            // 4
    }
}
