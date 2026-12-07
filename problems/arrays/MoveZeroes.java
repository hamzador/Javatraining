import java.util.Arrays;

/**
 * Move Zeroes — two pointers in-place.
 *
 * Enonce : deplacer tous les 0 a la FIN, en conservant l'ordre
 * des autres elements. In-place.
 *
 * Idee : write = prochain emplacement "non-zero".
 * On copie chaque non-zero vers write, puis on remplit de 0.
 *
 * O(n) temps, O(1) espace.
 *
 * Piege : extra array. L'intervieweur veut in-place.
 * Swap a chaque non-zero marche aussi et preserve l'ordre.
 */
public class MoveZeroes {

    public static void moveZeroes(int[] nums) {
        int write = 0;
        for (int read = 0; read < nums.length; read++) {
            if (nums[read] != 0) {
                nums[write] = nums[read];
                write++;
            }
        }
        while (write < nums.length) {
            nums[write++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] nums = { 0, 1, 0, 3, 12 };
        moveZeroes(nums);
        System.out.println(Arrays.toString(nums)); // [1, 3, 12, 0, 0]
    }
}
