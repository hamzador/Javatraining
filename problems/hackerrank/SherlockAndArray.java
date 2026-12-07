/**
 * HackerRank — Sherlock and Array.
 *
 * Enonce : existe-t-il un indice i tel que somme a GAUCHE de i
 * == somme a DROITE de i ? (i exclus des deux cotes)
 * [1,2,3,3] -> YES (i du 2e 3 : 1+2+3=6? wait 1+2=3 droite=3). YES.
 *
 * Prefix : total, left = 0. Pour chaque i :
 *   right = total - left - a[i]
 *   si left == right return YES
 *   left += a[i]
 *
 * O(n). Tableau a 1 element : YES (0 == 0).
 *
 * Piege : inclure a[i] dans une des sommes. Off-by-one sur left.
 */
public class SherlockAndArray {

    public static String balancedSums(int[] arr) {
        long total = 0;
        for (int v : arr) {
            total += v;
        }
        long left = 0;
        for (int v : arr) {
            long right = total - left - v;
            if (left == right) {
                return "YES";
            }
            left += v;
        }
        return "NO";
    }

    public static void main(String[] args) {
        System.out.println(balancedSums(new int[] { 1, 2, 3 }));       // NO
        System.out.println(balancedSums(new int[] { 1, 2, 3, 3 }));    // YES
        System.out.println(balancedSums(new int[] { 1 }));             // YES
        System.out.println(balancedSums(new int[] { 2, 0, 0, 0 }));    // YES
    }
}
