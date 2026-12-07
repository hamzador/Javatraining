import java.util.ArrayDeque;
import java.util.Deque;

/**
 * HackerRank — Largest Rectangle (histogramme). Interview Prep Kit HARD.
 *
 * Enonce : barres de hauteurs h[i], largeur 1. Plus grande aire
 * rectangle (plusieurs barres contigues, hauteur = min du range).
 *
 * Stack des indices de hauteurs STRICTEMENT croissantes.
 * Quand h[i] < h[stack.top], on "ferme" le rectangle de hauteur
 * h[pop] : largeur = i - nouvel_top - 1.
 *
 * Sentinelle hauteur 0 a la fin pour vider la stack.
 * O(n) temps, O(n) espace.
 *
 * Piege : largeur quand la stack est vide = i (tout depuis 0).
 * C'est le meme algo que "Largest Rectangle in Histogram" LeetCode 84.
 */
public class LargestRectangle {

    public static long largestRectangle(int[] h) {
        int n = h.length;
        Deque<Integer> stack = new ArrayDeque<>();
        long best = 0;

        for (int i = 0; i <= n; i++) {
            int height = (i == n) ? 0 : h[i]; // sentinelle
            while (!stack.isEmpty() && height < h[stack.peekFirst()]) {
                int bar = h[stack.removeFirst()];
                int width = stack.isEmpty() ? i : i - stack.peekFirst() - 1;
                best = Math.max(best, (long) bar * width);
            }
            stack.addFirst(i);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(largestRectangle(new int[] { 1, 2, 3, 4, 5 })); // 9
        System.out.println(largestRectangle(new int[] { 1, 3, 5, 3, 2, 4, 1 })); // 9  ([3,5,3] hauteur 3)
        System.out.println(largestRectangle(new int[] { 2, 1, 5, 6, 2, 3 })); // 10
    }
}
