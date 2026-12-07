import java.util.Arrays;

/**
 * HackerRank — Climbing the Leaderboard. Implementation MEDIUM.
 *
 * Enonce : scores du classement (deja tries DESC), dense rank
 * (ex-aequo = meme rang, pas de trou). player[i] = scores d'un joueur
 * dans l'ordre CHRONOLOGIQUE (croissants). Pour chaque score, son rang.
 *
 * n et m jusqu'a 10^5. Pour chaque player, binary search dans
 * les scores UNIQUES decroissants. Le rang = index + 1, ou
 * "juste apres" si strictement plus petit.
 *
 * On peut aussi deux pointeurs : player croissant, unique decroissant,
 * on ne recule jamais. O(n+m).
 *
 * Piege : ranking dense. [100,100,50,40,40,20,10] uniques =
 * [100,50,40,20,10] rangs 1..5. Score 5 -> rang 6.
 * Rechercher dans le tableau AVEC doublons sans unique = rang faux.
 */
public class ClimbingTheLeaderboard {

    public static int[] climbingLeaderboard(int[] ranked, int[] player) {
        int[] unique = Arrays.stream(ranked).distinct().toArray(); // deja DESC
        int[] result = new int[player.length];
        int i = unique.length - 1; // plus petit unique
        for (int p = 0; p < player.length; p++) {
            int score = player[p];
            while (i >= 0 && score >= unique[i]) {
                i--;
            }
            result[p] = i + 2; // i=-1 -> rang 1 ; i=last too small -> unique.length+1
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(climbingLeaderboard(
                new int[] { 100, 100, 50, 40, 40, 20, 10 },
                new int[] { 5, 25, 50, 120 }))); // [6, 4, 2, 1]
        System.out.println(Arrays.toString(climbingLeaderboard(
                new int[] { 100, 90, 90, 80, 75, 60 },
                new int[] { 50, 65, 77, 90, 102 }))); // [6, 5, 4, 2, 1]
    }
}
