import java.util.Arrays;

/**
 * CodinGame — Horse Racing Duals.
 *
 * Enonce : n chevaux, puissance pi. Trouver DEUX chevaux dont la
 * difference de puissance est MINIMALE. Afficher cette difference.
 *
 * Trier, puis min des ecarts consecutifs. O(n log n).
 * Naif O(n^2) TLE (n=50_000).
 *
 * Piege : la paire min n'est PAS forcement (min global, 2e min)
 * si les valeurs sont [1, 100, 101] : 100-1=99 vs 101-100=1.
 * D'ou le tri. Puissances pas uniques.
 */
public class HorseRacingDuals {

    public static int closestStrengths(int[] powers) {
        Arrays.sort(powers);
        int best = Integer.MAX_VALUE;
        for (int i = 1; i < powers.length; i++) {
            best = Math.min(best, powers[i] - powers[i - 1]);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(closestStrengths(new int[] { 5, 15, 17, 3, 8 })); // 2  (15-17)
        System.out.println(closestStrengths(new int[] { 10, 5, 15, 17, 3, 8, 11, 28, 6, 55, 7 })); // 1
    }
}
