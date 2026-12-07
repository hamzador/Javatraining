/**
 * Best Time to Buy and Sell Stock (1 transaction).
 *
 * Enonce : prices[i] = prix du jour i. Une seule achat + une seule vente
 * (vente APRES achat). Maximise le profit. 0 si aucun profit possible.
 *
 * Exemple : [7, 1, 5, 3, 6, 4] -> acheter a 1, vendre a 6 -> profit 5
 *
 * Solution : un seul parcours. On retient le min vu jusqu'ici
 * et le meilleur profit = prix_actuel - min.
 *
 * O(n) temps, O(1) espace. Kadane "deguise" (le profit journalier).
 *
 * Piege : vendre avant d'acheter. Interdit par construction ici
 * car minPrice est toujours un jour ANTERIEUR ou egal.
 * Variante II (plusieurs transactions) est un AUTRE probleme.
 */
public class BestTimeToBuySellStock {

    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price; // meilleur jour d'achat vu jusqu'ici
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[] { 7, 1, 5, 3, 6, 4 })); // 5
        System.out.println(maxProfit(new int[] { 7, 6, 4, 3, 1 }));    // 0
    }
}
