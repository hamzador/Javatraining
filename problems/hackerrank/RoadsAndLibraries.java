import java.util.ArrayList;
import java.util.List;

/**
 * HackerRank — Roads and Libraries. Graphs Interview Prep Kit.
 *
 * Enonce : n villes, bidirectionnelles. Cout d'une librairie cLib,
 * cout d'une route cRoad. Chaque ville doit avoir acces a une
 * librairie (elle-meme ou via des routes qu'ON construit, parmi
 * les routes possibles "cities").
 *
 * Minimiser le cout.
 *
 * Observation : dans une composante connexe de taille s,
 *  - soit 1 lib + (s-1) routes : cLib + (s-1)*cRoad
 *  - soit s libs, 0 route : s * cLib
 * On prend le min. Si cRoad >= cLib, TOUJOURS s libs.
 *
 * DFS/BFS ou Union-Find pour les composantes. O(n + m).
 *
 * Piege : villes isolees (pas dans "cities") = composantes de taille 1.
 * Indices 1-based. long pour le cout (n=10^5, c=10^9).
 */
public class RoadsAndLibraries {

    public static long roadsAndLibraries(int n, int cLib, int cRoad, int[][] cities) {
        if (cRoad >= cLib) {
            return (long) n * cLib;
        }
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] e : cities) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }

        boolean[] seen = new boolean[n + 1];
        long cost = 0;
        for (int v = 1; v <= n; v++) {
            if (seen[v]) {
                continue;
            }
            int size = dfs(v, graph, seen);
            cost += cLib + (long) (size - 1) * cRoad;
        }
        return cost;
    }

    private static int dfs(int v, List<List<Integer>> graph, boolean[] seen) {
        seen[v] = true;
        int size = 1;
        for (int w : graph.get(v)) {
            if (!seen[w]) {
                size += dfs(w, graph, seen);
            }
        }
        return size;
    }

    public static void main(String[] args) {
        int[][] cities = { { 1, 2 }, { 3, 1 }, { 2, 3 } };
        System.out.println(roadsAndLibraries(3, 2, 1, cities)); // 4
        System.out.println(roadsAndLibraries(6, 2, 5, new int[][] { { 1, 3 }, { 3, 4 }, { 2, 4 }, { 1, 2 }, { 2, 3 }, { 5, 6 } })); // 12
    }
}
