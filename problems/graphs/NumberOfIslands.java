/**
 * Number of Islands — DFS / BFS sur grille. Classique graphe.
 *
 * Enonce : grille '1' = terre, '0' = eau. Une ile = terres 4-connectees
 * (haut/bas/gauche/droite, PAS les diagonales sauf si on le dit).
 *
 * Idee : a chaque '1' non visite, on a une nouvelle ile.
 * On "noie" (marque visité) toute l'ile en DFS/BFS pour ne pas la recompter.
 *
 * O(N*M) temps, O(N*M) pile dans le pire cas (toute la grille est terre).
 * BFS iteratif evite le StackOverflowError sur une enorme ile.
 *
 * Piege : 8-connectivity vs 4. Toujours demander. Et muter la grille
 * vs tableau visited (muter est plus simple, parfois interdit).
 */
public class NumberOfIslands {

    private static final int[][] DIRS = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };

    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }
        int islands = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    islands++;
                    dfs(grid, r, c);
                }
            }
        }
        return islands;
    }

    private static void dfs(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] != '1') {
            return;
        }
        grid[r][c] = '0'; // marque visite / noie la terre
        for (int[] d : DIRS) {
            dfs(grid, r + d[0], c + d[1]);
        }
    }

    public static void main(String[] args) {
        char[][] grid = {
                { '1', '1', '0', '0', '0' },
                { '1', '1', '0', '0', '0' },
                { '0', '0', '1', '0', '0' },
                { '0', '0', '0', '1', '1' }
        };
        System.out.println(numIslands(grid)); // 3
    }
}
