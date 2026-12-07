/**
 * HackerRank — Time Complexity: Primality.
 *
 * Enonce : n jusqu'a 2*10^9, "Prime" ou "Not prime".
 *
 * Trial division jusqu'a sqrt(n). O(sqrt(n)) par query.
 * Skip pairs after 2,3 : i+=2.
 *
 * Piege : 1 n'est PAS premier. 2 et 3 le sont.
 * i*i <= n overflow si i est int et n proche de 2^31 :
 *   utiliser i <= n/i  ou (long) i*i.
 * Miller-Rabin overkill ici (n pas cryptographique).
 */
public class Primality {

    public static String primality(int n) {
        if (n < 2) {
            return "Not prime";
        }
        if (n == 2 || n == 3) {
            return "Prime";
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return "Not prime";
        }
        for (int i = 5; (long) i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return "Not prime";
            }
        }
        return "Prime";
    }

    public static void main(String[] args) {
        System.out.println(primality(1));  // Not prime
        System.out.println(primality(2));  // Prime
        System.out.println(primality(7));  // Prime
        System.out.println(primality(9));  // Not prime
        System.out.println(primality(12)); // Not prime
        System.out.println(primality(1_000_000_007)); // Prime
    }
}
