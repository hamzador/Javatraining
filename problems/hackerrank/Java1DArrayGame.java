/**
 * HackerRank — Java 1D Array (Part 2). Le "jeu" de sauts.
 *
 * Enonce : tableau 0/1, leap. On part de l'indice 0.
 * Depuis i, si game[i]==0, on peut aller a i-1, i+1 ou i+leap
 * (si dans les bornes et case 0, ou DEPASSER n-1 = victoire).
 * Peut-on gagner ?
 *
 * DFS/BFS + visited (sinon boucle infinie i-1 / i+1).
 * O(n) : chaque indice visité au plus une fois.
 *
 * Piege : revenir en arriere SANS visited = stack overflow.
 * leap=0. game[0]==1 -> lose immediat (sauf n=0).
 * Atteindre i+leap >= n gagne meme si on "saute par-dessus" un 1.
 */
public class Java1DArrayGame {

    public static boolean canWin(int leap, int[] game) {
        return dfs(0, leap, game, new boolean[game.length]);
    }

    private static boolean dfs(int i, int leap, int[] game, boolean[] seen) {
        if (i >= game.length) {
            return true; // on a depasse la fin
        }
        if (i < 0 || game[i] == 1 || seen[i]) {
            return false;
        }
        seen[i] = true;
        return dfs(i + leap, leap, game, seen)
                || dfs(i + 1, leap, game, seen)
                || dfs(i - 1, leap, game, seen);
    }

    public static void main(String[] args) {
        System.out.println(canWin(3, new int[] { 0, 0, 0, 0, 0 })); // true
        System.out.println(canWin(5, new int[] { 0, 0, 0, 1, 1, 1 })); // true
        System.out.println(canWin(3, new int[] { 0, 0, 1, 1, 1, 0 })); // false
        System.out.println(canWin(1, new int[] { 0, 1, 0 })); // false
    }
}
