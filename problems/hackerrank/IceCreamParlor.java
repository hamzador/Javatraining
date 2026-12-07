import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * HackerRank — Ice Cream Parlor (Two Sum IDs 1-based).
 *
 * Enonce : n glaces, couts[], argent m. EXACTEMENT 2 glaces dont
 * la somme des prix = m. Afficher les indices 1-based croissants.
 * Une seule solution, on ne prend pas 2 fois la meme glace.
 *
 * HashMap prix -> indice. Pour chaque i, chercher m - cout[i]
 * deja vu. O(n). (Le tri + two pointers marche aussi mais il faut
 * garder les indices d'origine.)
 *
 * Piege : indices 1-based, ordre croissant. Deux glaces au MEME prix
 * (m pair) : le map doit stocker l'indice, le 2e hit le trouve.
 */
public class IceCreamParlor {

    public static int[] icecreamParlor(int m, int[] cost) {
        Map<Integer, Integer> indexByCost = new HashMap<>();
        for (int i = 0; i < cost.length; i++) {
            int need = m - cost[i];
            if (indexByCost.containsKey(need)) {
                int a = indexByCost.get(need) + 1;
                int b = i + 1;
                return new int[] { Math.min(a, b), Math.max(a, b) };
            }
            indexByCost.put(cost[i], i);
        }
        throw new IllegalArgumentException("pas de paire");
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(icecreamParlor(4, new int[] { 1, 4, 5, 3, 2 }))); // [1, 4]
        System.out.println(Arrays.toString(icecreamParlor(4, new int[] { 2, 2, 4, 3 })));    // [1, 2]
    }
}
