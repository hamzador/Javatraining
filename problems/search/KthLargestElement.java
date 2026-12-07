import java.util.PriorityQueue;
import java.util.Random;

/**
 * Kth Largest Element in an Array.
 *
 * Enonce : k-ieme plus GRAND element (pas le k-ieme distinct).
 * [3,2,1,5,6,4], k=2 -> 5
 *
 * 3 solutions a citer :
 *  1) Trier : O(n log n). Simple, souvent suffisant.
 *  2) Min-heap de taille k : O(n log k). Bon si k << n.
 *  3) Quickselect (partition de QuickSort) : O(n) moyen, O(n^2) pire.
 *     C'est l'OPTIMAL attendu si on pousse.
 *
 * Piege : k-ieme plus grand vs k-ieme plus petit.
 * Index cible en Quickselect = n - k (0-based).
 */
public class KthLargestElement {

    /** Heap : on garde les k plus grands, le sommet est le plus petit d'entre eux = k-ieme. */
    public static int findKthLargestHeap(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(k);
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        return minHeap.peek();
    }

    /** Quickselect avec pivot aleatoire pour eviter le pire cas trie. */
    public static int findKthLargest(int[] nums, int k) {
        int target = nums.length - k; // k-ieme plus grand = target-ieme plus petit
        int left = 0;
        int right = nums.length - 1;
        Random random = new Random();

        while (left <= right) {
            int pivotIndex = left + random.nextInt(right - left + 1);
            int partitionIndex = partition(nums, left, right, pivotIndex);
            if (partitionIndex == target) {
                return nums[partitionIndex];
            }
            if (partitionIndex < target) {
                left = partitionIndex + 1;
            } else {
                right = partitionIndex - 1;
            }
        }
        return nums[left];
    }

    /** Partition type Lomuto : tout ce qui est <= pivot a gauche. */
    private static int partition(int[] nums, int left, int right, int pivotIndex) {
        int pivot = nums[pivotIndex];
        swap(nums, pivotIndex, right);
        int store = left;
        for (int i = left; i < right; i++) {
            if (nums[i] < pivot) {
                swap(nums, store, i);
                store++;
            }
        }
        swap(nums, store, right);
        return store;
    }

    private static void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }

    public static void main(String[] args) {
        System.out.println(findKthLargestHeap(new int[] { 3, 2, 1, 5, 6, 4 }, 2)); // 5
        System.out.println(findKthLargest(new int[] { 3, 2, 3, 1, 2, 4, 5, 5, 6 }, 4)); // 4
    }
}
