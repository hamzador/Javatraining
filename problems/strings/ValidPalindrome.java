/**
 * Palindrome — version optimale du fichier "palindrome" a la racine.
 *
 * Enonce : une chaine est un palindrome si elle se lit identiquement
 * de gauche a droite et de droite a gauche.
 *
 * Deux variantes d'entretien :
 *  A) Mot simple, uniquement alphanumerique deja normalise : "aba"
 *  B) Phrase : ignorer casse, espaces et ponctuation
 *     "A man, a plan, a canal: Panama" -> true
 *
 * Solution : deux pointeurs. O(n) temps, O(1) espace.
 * PAS besoin de construire la chaine inversee (coute O(n) memoire
 * et alloue un nouvel objet String).
 *
 * Piege du fichier racine : compter les egalites puis comparer
 * cmpt == length/2 marche, mais un return false des le premier
 * mismatch est plus clair et plus rapide (short-circuit).
 */
public class ValidPalindrome {

    /** Variante A : mot deja propre. */
    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /** Variante B : phrase, on saute tout ce qui n'est pas lettre/chiffre. */
    public static boolean isPalindromePhrase(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Palindrome d'un entier (sans le convertir en String — piege d'entretien).
     * On reconstruit l'envers mathematiquement.
     * Attention : overflow si on reconstitue tout ; on s'arrete a la moitie.
     */
    public static boolean isPalindromeNumber(int x) {
        // Negatif : le '-' casse le palindrome. Fini par 0 mais pas 0 : ex 10.
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }
        int reversedHalf = 0;
        while (x > reversedHalf) {
            reversedHalf = reversedHalf * 10 + x % 10;
            x /= 10;
        }
        // Pair : x == reversedHalf. Impair : on ignore le chiffre du milieu.
        return x == reversedHalf || x == reversedHalf / 10;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("aba")); // true
        System.out.println(isPalindrome("abca")); // false
        System.out.println(isPalindromePhrase("A man, a plan, a canal: Panama")); // true
        System.out.println(isPalindromeNumber(121)); // true
        System.out.println(isPalindromeNumber(-121)); // false
        System.out.println(isPalindromeNumber(10)); // false
    }
}
