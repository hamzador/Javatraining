import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * HackerRank — Count Triplets. Interview Prep Kit MEDIUM.
 *
 * Enonce : tableau, raison r. Combien de triplets d'indices i < j < k
 * tels que arr[i], arr[j], arr[k] forment une suite geometrique de
 * raison r : arr[j] = arr[i]*r et arr[k] = arr[j]*r.
 *
 * Naif O(n^3) / O(n^2) TLE (n=10^5).
 *
 * Optimal : 2 HashMap.
 *  - left  : valeurs deja vues (potentiels arr[i])
 *  - right : valeurs pas encore visitées (potentiels arr[k])
 * On parcourt j du debut a la fin :
 *   si arr[j] % r == 0, add left[arr[j]/r] * right[arr[j]*r]
 *   puis left[arr[j]]++, right[arr[j]]--
 *
 * O(n) temps, O(n) espace. Utiliser long (triplets jusqu'a 10^5^3).
 *
 * Piege : r=1 (beaucoup de doublons, ex [1,1,1,1] = C(4,3)=4).
 * Overflow int sur arr[j]*r : caster en long.
 */
public class CountTriplets {

    public static long countTriplets(List<Long> arr, long r) {
        Map<Long, Long> left = new HashMap<>();
        Map<Long, Long> right = new HashMap<>();
        for (long v : arr) {
            right.merge(v, 1L, Long::sum);
        }

        long triplets = 0;
        for (long mid : arr) {
            right.merge(mid, -1L, Long::sum); // mid n'est plus "a droite"

            if (mid % r == 0) {
                long before = left.getOrDefault(mid / r, 0L);
                long after = right.getOrDefault(mid * r, 0L);
                triplets += before * after;
            }

            left.merge(mid, 1L, Long::sum);
        }
        return triplets;
    }

    public static void main(String[] args) {
        System.out.println(countTriplets(List.of(1L, 2L, 2L, 4L), 2)); // 2
        System.out.println(countTriplets(List.of(1L, 3L, 9L, 9L, 27L, 81L), 3)); // 6
        System.out.println(countTriplets(List.of(1L, 1L, 1L, 1L), 1)); // 4
    }
}
