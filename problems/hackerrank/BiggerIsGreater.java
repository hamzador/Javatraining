/**
 * HackerRank — Bigger is Greater.
 *
 * Enonce : plus petite permutation de w STRICTEMENT superieure a w
 * en ordre lexicographique. Sinon "no answer".
 *
 * C'est next_permutation :
 *  1) i = plus a droite tel que w[i] < w[i+1]  (pivot). Sinon deja max.
 *  2) j = plus a droite tel que w[j] > w[i]
 *  3) swap i, j
 *  4) reverse i+1 .. fin (le suffixe etait decroissant)
 *
 * O(n).
 *
 * Piege : "dkhc" -> "hcdk" pas "hcdk" wait: dkhc
 *  pivot k < h? no; d < k yes i=0. Plus a droite > d : h. swap hkhc? 
 *  w=d k h c. i : k>h? no, d<k yes i=0. j from right > d : c no, h yes j=2.
 *  swap -> h k d c, reverse suffix kdc -> hcdk. Oui "hcdk".
 */
public class BiggerIsGreater {

    public static String biggerIsGreater(String w) {
        char[] a = w.toCharArray();
        int i = a.length - 2;
        while (i >= 0 && a[i] >= a[i + 1]) {
            i--;
        }
        if (i < 0) {
            return "no answer";
        }
        int j = a.length - 1;
        while (a[j] <= a[i]) {
            j--;
        }
        swap(a, i, j);
        reverse(a, i + 1, a.length - 1);
        return new String(a);
    }

    private static void swap(char[] a, int i, int j) {
        char t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    private static void reverse(char[] a, int i, int j) {
        while (i < j) {
            swap(a, i++, j--);
        }
    }

    public static void main(String[] args) {
        System.out.println(biggerIsGreater("ab"));    // ba
        System.out.println(biggerIsGreater("bb"));    // no answer
        System.out.println(biggerIsGreater("hefg"));  // hegf
        System.out.println(biggerIsGreater("dhck"));  // dhkc
        System.out.println(biggerIsGreater("dkhc"));  // hcdk
    }
}
