/**
 * HackerRank — Forming a Magic Square.
 *
 * Enonce : grille 3x3 de 1..9 distincts (presque). Un magic square
 * a toutes les lignes/cols/diags a 15. Cout = somme |s[i][j]-t[i][j]|
 * pour transformer s en un vrai magic square t. Minimiser.
 *
 * Il n'existe que 8 magic squares 3x3 (rotations/miroirs de
 *   8 1 6
 *   3 5 7
 *   4 9 2 ).
 * On brute-force les 8. O(1).
 *
 * Piege : chercher un algo "clever" 3x3. Enumerer 8 constantes
 * est LA solution attendue (et la plus fiable).
 */
public class FormingMagicSquare {

    private static final int[][][] MAGICS = {
            { { 8, 1, 6 }, { 3, 5, 7 }, { 4, 9, 2 } },
            { { 6, 1, 8 }, { 7, 5, 3 }, { 2, 9, 4 } },
            { { 4, 9, 2 }, { 3, 5, 7 }, { 8, 1, 6 } },
            { { 2, 9, 4 }, { 7, 5, 3 }, { 6, 1, 8 } },
            { { 8, 3, 4 }, { 1, 5, 9 }, { 6, 7, 2 } },
            { { 4, 3, 8 }, { 9, 5, 1 }, { 2, 7, 6 } },
            { { 6, 7, 2 }, { 1, 5, 9 }, { 8, 3, 4 } },
            { { 2, 7, 6 }, { 9, 5, 1 }, { 4, 3, 8 } }
    };

    public static int formingMagicSquare(int[][] s) {
        int best = Integer.MAX_VALUE;
        for (int[][] m : MAGICS) {
            int cost = 0;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    cost += Math.abs(s[i][j] - m[i][j]);
                }
            }
            best = Math.min(best, cost);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(formingMagicSquare(new int[][] {
                { 4, 9, 2 }, { 3, 5, 7 }, { 8, 1, 5 }
        })); // 1
        System.out.println(formingMagicSquare(new int[][] {
                { 4, 8, 2 }, { 4, 5, 7 }, { 6, 1, 6 }
        })); // 4
    }
}
