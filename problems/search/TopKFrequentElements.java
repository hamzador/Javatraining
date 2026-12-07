import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * Top K Frequent Elements.
 *
 * Enonce : les k nombres les plus frequents. Ordre du resultat indifferent.
 *
 * 1) HashMap des frequences, puis min-heap de taille k : O(n log k)
 * 2) Bucket sort : tableau indexe par frequence (0..n). O(n) OPTIMAL.
 *
 * Piege : "top k distinct" vs frequence. Un nombre unique de freq 1000
 * bat 999 nombres de freq 1. Heap sur les VALEURS au lieu des FREQ = bug.
 */
public class TopKFrequentElements {

    public static int[] topKFrequentHeap(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.merge(num, 1, Integer::sum);
        }

        // Min-heap sur la frequence : on evince les moins frequents.
        PriorityQueue<Map.Entry<Integer, Integer>> heap =
                new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());

        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            heap.offer(e);
            if (heap.size() > k) {
                heap.poll();
            }
        }

        int[] result = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            result[i] = heap.poll().getKey();
        }
        return result;
    }

    /** Bucket : buckets[f] = liste des nombres qui apparaissent f fois. */
    @SuppressWarnings("unchecked")
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.merge(num, 1, Integer::sum);
        }

        java.util.List<Integer>[] buckets = new java.util.List[nums.length + 1];
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            int f = e.getValue();
            if (buckets[f] == null) {
                buckets[f] = new java.util.ArrayList<>();
            }
            buckets[f].add(e.getKey());
        }

        int[] result = new int[k];
        int filled = 0;
        for (int f = buckets.length - 1; f >= 0 && filled < k; f--) {
            if (buckets[f] == null) {
                continue;
            }
            for (int value : buckets[f]) {
                result[filled++] = value;
                if (filled == k) {
                    break;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(topKFrequent(new int[] { 1, 1, 1, 2, 2, 3 }, 2)));
        // [1, 2]
        System.out.println(Arrays.toString(topKFrequentHeap(new int[] { 1 }, 1))); // [1]
    }
}
