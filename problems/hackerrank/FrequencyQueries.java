import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * HackerRank — Frequency Queries. Interview Prep Kit MEDIUM.
 *
 * Enonce : q operations
 *  1 x : inserer x
 *  2 y : supprimer UNE occurrence de y (no-op si absent)
 *  3 z : 1 si un element a EXACTEMENT la frequence z, sinon 0
 *
 * Naive "compter a chaque 3" = TLE.
 * Deux maps :
 *  valueToFreq : valeur -> son compte
 *  freqToCount : frequence -> combien de valeurs l'ont
 * Insert/delete mettent a jour les DEUX. Query 3 = O(1).
 *
 * Piege : delete d'une valeur absente. Frequence 0 ne doit PAS
 * rester dans freqToCount. Query z=0 est mal definie (en pratique 0).
 */
public class FrequencyQueries {

    public static List<Integer> freqQuery(List<int[]> queries) {
        Map<Integer, Integer> valueToFreq = new HashMap<>();
        Map<Integer, Integer> freqToCount = new HashMap<>();
        List<Integer> answers = new ArrayList<>();

        for (int[] q : queries) {
            int type = q[0];
            int x = q[1];
            if (type == 1) {
                int old = valueToFreq.getOrDefault(x, 0);
                bump(freqToCount, old, -1);
                valueToFreq.put(x, old + 1);
                bump(freqToCount, old + 1, +1);
            } else if (type == 2) {
                int old = valueToFreq.getOrDefault(x, 0);
                if (old == 0) {
                    continue;
                }
                bump(freqToCount, old, -1);
                valueToFreq.put(x, old - 1);
                bump(freqToCount, old - 1, +1);
            } else {
                answers.add(freqToCount.getOrDefault(x, 0) > 0 ? 1 : 0);
            }
        }
        return answers;
    }

    private static void bump(Map<Integer, Integer> freqToCount, int freq, int delta) {
        if (freq <= 0) {
            return; // frequence 0 = "n'existe plus"
        }
        int next = freqToCount.getOrDefault(freq, 0) + delta;
        if (next <= 0) {
            freqToCount.remove(freq);
        } else {
            freqToCount.put(freq, next);
        }
    }

    public static void main(String[] args) {
        List<int[]> queries = List.of(
                new int[] { 1, 5 },
                new int[] { 1, 6 },
                new int[] { 3, 2 },
                new int[] { 1, 10 },
                new int[] { 1, 10 },
                new int[] { 1, 6 },
                new int[] { 2, 5 },
                new int[] { 3, 2 }
        );
        System.out.println(freqQuery(queries)); // [0, 1]
    }
}
