import java.util.Arrays;

/**
 * HackerRank — Arrays: Left Rotation (ctci-array-left-rotation).
 *
 * Enonce : tourner le tableau de d positions VERS LA GAUCHE.
 * [1,2,3,4,5], d=2 -> [3,4,5,1,2]
 *
 * d peut etre >= n : on prend d % n.
 *
 * 3 solutions a citer :
 *  1) nouveau tableau : a[(i+d)%n] -> O(n) temps / O(n) espace. Simple.
 *  2) reverse 3 fois (Bentley) : reverse(0,d-1), reverse(d,n-1), reverse(0,n-1)
 *     -> O(n) temps, O(1) espace. C'est l'OPTIMAL in-place. Pour LEFT rotate.
 *  3) Juggling / cycles de gcd : O(n)/O(1) mais plus bug-prone.
 *
 * Piege : Left vs Right. Right de d = Left de (n-d).
 * Off-by-one sur les bornes du reverse.
 */
public class LeftRotation {

    public static int[] rotLeft(int[] a, int d) {
        int n = a.length;
        d %= n;
        if (d == 0) {
            return a;
        }
        reverse(a, 0, d - 1);
        reverse(a, d, n - 1);
        reverse(a, 0, n - 1);
        return a;
    }

    private static void reverse(int[] a, int i, int j) {
        while (i < j) {
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(rotLeft(new int[] { 1, 2, 3, 4, 5 }, 2))); // [3, 4, 5, 1, 2]
        System.out.println(Arrays.toString(rotLeft(new int[] { 1, 2, 3, 4, 5 }, 4))); // [5, 1, 2, 3, 4]
    }
}
