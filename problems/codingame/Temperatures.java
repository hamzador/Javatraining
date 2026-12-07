/**
 * CodinGame — Temperatures (tutoriel + epreuves de selection).
 *
 * Enonce : n temperatures (peuvent etre negatives). Afficher celle
 * la plus proche de 0. En cas d'egalite |t|, garder la POSITIVE.
 * n=0 -> 0.
 *
 * Un parcours, O(n).
 *
 * Pieges CodinGame (ils testent CA) :
 *  - tableau vide
 *  - -5 et 5 : reponse 5, PAS -5
 *  - -2 et 3 : -2 (plus proche)
 *  - comparer avec Math.abs, tie-break t > 0
 *  - ne pas initialiser best=0 (0 pourrait ne pas etre dans la liste)
 */
public class Temperatures {

    public static int closestToZero(int[] temps) {
        if (temps.length == 0) {
            return 0;
        }
        int best = temps[0];
        for (int i = 1; i < temps.length; i++) {
            int t = temps[i];
            int absT = Math.abs(t);
            int absBest = Math.abs(best);
            if (absT < absBest || (absT == absBest && t > best)) {
                best = t;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(closestToZero(new int[] { 1, -2, -8, 4, 5 })); // 1
        System.out.println(closestToZero(new int[] { -5, 5 }));           // 5
        System.out.println(closestToZero(new int[] { -12, -5, -137 }));    // -5
        System.out.println(closestToZero(new int[] {}));                  // 0
        System.out.println(closestToZero(new int[] { -1, 0, 1 }));        // 0
    }
}
