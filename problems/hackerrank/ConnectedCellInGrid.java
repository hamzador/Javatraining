/**
 * HackerRank — DFS: Connected Cell in a Grid.
 *
 * Enonce : grille 0/1. Une region = 1 connectes en 8 directions
 * (y compris DIAGONALES). Taille de la PLUS GRANDE region.
 *
 * DFS/BFS, marquer visite. O(n*m).
 *
 * Piege : 8-connectivity, PAS 4 (contrairement a Number of Islands
 * LeetCode). Toujours demander.
 */
public class ConnectedCellInGrid {

    private static final int[] DR = { -1, -1, -1, 0, 0, 1, 1, 1 };
    private static final int[] DC = { -1, 0, 1, -1, 1, -1, 0, 1 };

    public static int maxRegion(int[][] grid) {
        int best = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == 1) {
                    best = Math.max(best, dfs(grid, r, c));
                }
            }
        }
        return best;
    }

    private static int dfs(int[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] != 1) {
            return 0;
        }
        grid[r][c] = 0;
        int size = 1;
        for (int k = 0; k < 8; k++) {
            size += dfs(grid, r + DR[k], c + DC[k]);
        }
        return size;
    }

    public static void main(String[] args) {
        int[][] grid = {
                { 1, 1, 0, 0 },
                { 0, 1, 1, 0 },
                { 0, 0, 1, 0 },
                { 1, 0, 0, 0 }
        };
        System.out.println(maxRegion(grid)); // 5
    }
}
