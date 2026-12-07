import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Merge Intervals.
 *
 * Enonce : fusionner tous les intervals qui se chevauchent.
 * [[1,3],[2,6],[8,10],[15,18]] -> [[1,6],[8,10],[15,18]]
 *
 * Strategie : TRIER par debut, puis balayer.
 * Si l'interval courant commence AVANT ou EGAL a la fin du dernier
 * fusionne, on etend la fin. Sinon on en ouvre un nouveau.
 *
 * O(n log n) a cause du tri, O(n) espace (resultat).
 *
 * Piege : chevauchement vs adjacency. [1,4] et [4,5] se touchent :
 * en general on FUSIONNE (fin inclusive). Clarifier avec l'intervieweur.
 * Comparer les FINS avec Math.max (un interval peut etre contenu).
 */
public class MergeIntervals {

    public static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        List<int[]> merged = new ArrayList<>();

        for (int[] interval : intervals) {
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval);
            } else {
                int[] last = merged.get(merged.size() - 1);
                last[1] = Math.max(last[1], interval[1]);
            }
        }
        return merged.toArray(new int[merged.size()][]);
    }

    public static void main(String[] args) {
        int[][] result = merge(new int[][] { { 1, 3 }, { 2, 6 }, { 8, 10 }, { 15, 18 } });
        System.out.println(Arrays.deepToString(result)); // [[1, 6], [8, 10], [15, 18]]
        System.out.println(Arrays.deepToString(merge(new int[][] { { 1, 4 }, { 4, 5 } }))); // [[1, 5]]
    }
}
