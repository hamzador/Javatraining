/**
 * Reverse Integer.
 *
 * Enonce : inverser les chiffres d'un int 32 bits signe.
 * 123 -> 321.  -123 -> -321.  120 -> 21.
 * Si le resultat overflow un int, renvoyer 0.
 *
 * On construit reversed = reversed * 10 + digit.
 * AVANT de multiplier, on verifie qu'on ne va pas depasser
 * Integer.MAX_VALUE / 10 (ou MIN_VALUE).
 *
 * Pieges :
 *  - Math.abs(Integer.MIN_VALUE) overflow (reste negatif)
 *  - convertir en String : accepte en warm-up, mais on attend
 *    la version arithmetique + gestion overflow
 *  - le signe : x % 10 sur negatif en Java reste negatif
 *    (-123 % 10 == -3), donc ca marche sans extraire le signe
 */
public class ReverseInteger {

    public static int reverse(int x) {
        int reversed = 0;
        while (x != 0) {
            int digit = x % 10;
            x /= 10;

            if (reversed > Integer.MAX_VALUE / 10
                    || (reversed == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }
            if (reversed < Integer.MIN_VALUE / 10
                    || (reversed == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }
            reversed = reversed * 10 + digit;
        }
        return reversed;
    }

    public static void main(String[] args) {
        System.out.println(reverse(123));           // 321
        System.out.println(reverse(-123));          // -321
        System.out.println(reverse(120));           // 21
        System.out.println(reverse(1534236469));    // 0  (overflow)
    }
}
