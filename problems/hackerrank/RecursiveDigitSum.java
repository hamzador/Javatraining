/**
 * HackerRank — Recursive Digit Sum.
 *
 * Enonce : superDigit(n) = n si 1 chiffre, sinon superDigit(somme des digits).
 * On nous donne n (en STRING, jusqu'a 10^5 digits) et k.
 * superDigit(n repete k fois).
 *
 * Cle : superDigit = n mod 9, avec 9 -> 9 (sauf 0).
 * digital root = 1 + (n-1)%9  pour n>0.
 *
 * n repete k fois a pour somme de digits : k * sommeDigits(n),
 * donc digital root de (k * sommeDigits(n)).
 *
 * O(|n|) temps. PAS de BigInteger, PAS de recursion profonde.
 *
 * Piege : construire la chaine n*k -> TLE/OOM. Recursion sur
 * BigInteger marche mais est overkill.
 */
public class RecursiveDigitSum {

    public static int superDigit(String n, int k) {
        long sum = 0;
        for (int i = 0; i < n.length(); i++) {
            sum += n.charAt(i) - '0';
        }
        return digitalRoot(sum * k);
    }

    private static int digitalRoot(long x) {
        if (x == 0) {
            return 0;
        }
        int mod = (int) (x % 9);
        return mod == 0 ? 9 : mod;
    }

    public static void main(String[] args) {
        System.out.println(superDigit("148", 3)); // 3   (148148148 -> ... -> 3)
        System.out.println(superDigit("9875", 4)); // 8
        System.out.println(superDigit("123", 3));  // 9
    }
}
