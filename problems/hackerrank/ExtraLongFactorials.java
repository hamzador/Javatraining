import java.math.BigInteger;

/**
 * HackerRank — Extra Long Factorials / Java BigInteger.
 *
 * Enonce : n! pour n jusqu'a 100. 100! a 158 digits -> long overflow.
 * BigInteger obligatoire.
 *
 * n! = 1*2*...*n. Boucle. Ne PAS recurer (n=100, ok en rec mais
 * BigInteger en rec n'aide pas).
 *
 * Piege : utiliser long. 20! rentre encore, 21! overflow silencieux.
 * En entretien "extra long" = BigInteger, point.
 */
public class ExtraLongFactorials {

    public static BigInteger extraLongFactorials(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(extraLongFactorials(25));
        // 15511210043330985984000000
        System.out.println(extraLongFactorials(10)); // 3628800
    }
}
