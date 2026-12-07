/**
 * HackerRank — 2D Array - DS (Hourglass). Interview Prep Kit arrays.
 *
 * Enonce : matrice 6x6. Un "sablier" de sommet (r, c) :
 *   a b c
 *     d
 *   e f g
 * Somme maximale parmi tous les sabliers possibles.
 *
 * Il y a 4x4 = 16 positions (r,c de 0 a 3). O(1) ici, O(n^2) en n x n.
 *
 * Piege : oublier le centre 'd', ou prendre un carre 3x3 complet
 * (les coins du milieu gauche/droit NE comptent PAS).
 * Valeurs negatives possibles : initialiser le max a Integer.MIN_VALUE,
 * PAS a 0.
 */
public class HourglassSum {

    public static int hourglassSum(int[][] arr) {
        int best = Integer.MIN_VALUE;
        for (int r = 0; r <= 3; r++) {
            for (int c = 0; c <= 3; c++) {
                int sum = arr[r][c] + arr[r][c + 1] + arr[r][c + 2]
                        + arr[r + 1][c + 1]
                        + arr[r + 2][c] + arr[r + 2][c + 1] + arr[r + 2][c + 2];
                best = Math.max(best, sum);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] arr = {
                { 1, 1, 1, 0, 0, 0 },
                { 0, 1, 0, 0, 0, 0 },
                { 1, 1, 1, 0, 0, 0 },
                { 0, 0, 2, 4, 4, 0 },
                { 0, 0, 0, 2, 0, 0 },
                { 0, 0, 1, 2, 4, 0 }
        };
        System.out.println(hourglassSum(arr)); // 19
    }
}
