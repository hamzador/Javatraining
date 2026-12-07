import java.util.ArrayList;
import java.util.List;

/**
 * HackerRank — Journey to the Moon. Graphs (composantes).
 *
 * Enonce : n astronautes 0..n-1. pairs = "meme pays".
 * Un equipage de 2 astronautes de pays DIFFERENTS. Combien d'equipages ?
 *
 * Composantes = pays. Si tailles s0, s1, ... :
 *   total = C(n,2) - sum C(si, 2)
 * ou incremental : on parcourt les composantes, pairs += size_composante * deja_vus
 *
 * O(n + m). long obligatoire (n=10^5, C ~ 10^10).
 *
 * Piege : astronautes isoles = pays de 1. n pas forcement = max id + ?
 * Les ids vont de 0 a n-1.
 */
public class JourneyToTheMoon {

    public static long journeyToMoon(int n, int[][] astronaut) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] p : astronaut) {
            graph.get(p[0]).add(p[1]);
            graph.get(p[1]).add(p[0]);
        }
        boolean[] seen = new boolean[n];
        long pairs = 0;
        long seenPeople = 0;
        for (int i = 0; i < n; i++) {
            if (seen[i]) {
                continue;
            }
            int size = dfs(i, graph, seen);
            pairs += size * seenPeople;
            seenPeople += size;
        }
        return pairs;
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
        System.out.println(journeyToMoon(5, new int[][] { { 0, 1 }, { 2, 3 }, { 0, 4 } })); // 6
        System.out.println(journeyToMoon(4, new int[][] { { 0, 2 } })); // 5
    }
}
