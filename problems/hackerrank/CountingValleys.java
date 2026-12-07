/**
 * HackerRank — Counting Valleys. Interview Prep Kit warm-up.
 *
 * Enonce : un randonneur part de l'altitude 0.
 * 'U' = +1, 'D' = -1. Une VALLEE = sequence sous 0 qui REVIENT a 0.
 *
 * Exemple : DDUUUUDD
 *   0 -> -1 -> -2 -> -1 -> 0  <= 1 vallee
 *     -> 1 -> 2 -> 1 -> 0     <= une montagne, pas une vallee
 *
 * Optimal : un compteur d'altitude. On incremente les vallees
 * UNIQUEMENT quand on fait un U qui ramene a 0.
 *
 * Pieges :
 *  - compter les 'D' depuis 0 (ca compte les entrees, pas les sorties :
 *    ca marche AUSSI, c'est equivalent). Les deux sont justes.
 *  - compter les montagnes en plus (pas demande)
 *  - n est la longueur, pas le nombre de vallees
 */
public class CountingValleys {

    public static int countingValleys(int steps, String path) {
        int altitude = 0;
        int valleys = 0;
        for (int i = 0; i < steps; i++) {
            char step = path.charAt(i);
            if (step == 'U') {
                altitude++;
                if (altitude == 0) {
                    valleys++; // on vient de remonter au niveau de la mer
                }
            } else {
                altitude--;
            }
        }
        return valleys;
    }

    public static void main(String[] args) {
        System.out.println(countingValleys(8, "UDDDUDUU")); // 1
        System.out.println(countingValleys(8, "DDUUUUDD")); // 1
        System.out.println(countingValleys(12, "DDUUDDUDUUUD")); // 2
    }
}
