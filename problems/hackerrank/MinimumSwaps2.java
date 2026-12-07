/**
 * HackerRank — Minimum Swaps 2. Interview Prep Kit arrays.
 *
 * Enonce : permutation de 1..n. Nombre MINIMAL de swaps pour trier.
 *
 * Idee : une permutation = cycles. Un cycle de longueur L se trie
 * en L-1 swaps. Total = n - nombreDeCycles (y compris les 1-cycles).
 *
 * On visite chaque cycle une fois. O(n) temps, O(n) si on clone
 * (ou O(1) si on a le droit de muter / boolean[] visited).
 *
 * Piege : selection sort O(n^2) passe les petits tests, TLE ensuite.
 * Les valeurs sont 1..n SANS TROU : arr[i] va a l'index arr[i]-1.
 */
public class MinimumSwaps2 {

    public static int minimumSwaps(int[] arr) {
        boolean[] visited = new boolean[arr.length];
        int swaps = 0;

        for (int i = 0; i < arr.length; i++) {
            if (visited[i] || arr[i] == i + 1) {
                continue; // deja place ou cycle deja compte
            }
            int cycle = 0;
            int j = i;
            while (!visited[j]) {
                visited[j] = true;
                j = arr[j] - 1; // ou la valeur actuelle DEVRAIT aller
                cycle++;
            }
            swaps += cycle - 1;
        }
        return swaps;
    }

    public static void main(String[] args) {
        System.out.println(minimumSwaps(new int[] { 4, 3, 1, 2 }));       // 3
        System.out.println(minimumSwaps(new int[] { 2, 3, 4, 1, 5 }));    // 3
        System.out.println(minimumSwaps(new int[] { 1, 3, 5, 2, 4, 6, 7 })); // 3
    }
}
