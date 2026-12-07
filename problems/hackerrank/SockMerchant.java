import java.util.HashMap;
import java.util.Map;

/**
 * HackerRank — Sales by Match (Sock Merchant). Interview Prep Kit warm-up.
 *
 * Enonce : un tableau de couleurs de chaussettes. Une paire = 2 chaussettes
 * de la MEME couleur. Combien de paires peut-on former ?
 *
 * Exemple : [10, 20, 20, 10, 10, 30, 50, 10, 20]
 *   10 apparait 4 fois -> 2 paires
 *   20 apparait 3 fois -> 1 paire (il reste 1)
 *   30 et 50 : 0  => total 3
 *
 * Optimal : HashMap des comptes, puis count / 2. O(n) temps, O(k) couleurs.
 * Piege : faire des nested loops O(n^2) ou "retirer" des elements d'une liste.
 */
public class SockMerchant {

    public static int sockMerchant(int n, int[] ar) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int color : ar) {
            freq.merge(color, 1, Integer::sum);
        }
        int pairs = 0;
        for (int count : freq.values()) {
            pairs += count / 2; // division entiere : le reste 1 est ignore
        }
        return pairs;
    }

    /** Variante encore plus courte : on compte a la volee. */
    public static int sockMerchantStreaming(int[] ar) {
        Map<Integer, Integer> odd = new HashMap<>();
        int pairs = 0;
        for (int color : ar) {
            int next = odd.getOrDefault(color, 0) + 1;
            if (next == 2) {
                pairs++;
                odd.put(color, 0); // on "ferme" la paire
            } else {
                odd.put(color, next);
            }
        }
        return pairs;
    }

    public static void main(String[] args) {
        int[] ar = { 10, 20, 20, 10, 10, 30, 50, 10, 20 };
        System.out.println(sockMerchant(9, ar));           // 3
        System.out.println(sockMerchantStreaming(ar));     // 3
    }
}
