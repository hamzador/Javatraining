/**
 * Container With Most Water — two pointers.
 *
 * Enonce : height[i] = hauteur de la barre i. Choisir deux barres
 * pour former un seau. Aire = min(h[i], h[j]) * (j - i). Maximiser.
 *
 * Naif : toutes les paires O(n^2).
 * Optimal : i a gauche, j a droite. Aire calculee, puis on deplace
 * le pointeur de la PLUS PETITE barre (c'est elle qui limite).
 * Preuve : elargir le petit cote ne peut pas augmenter min(h),
 * donc on peut abandonner cette barre.
 *
 * O(n) temps, O(1) espace.
 *
 * Piege : deplacer les DEUX pointeurs, ou deplacer le plus grand.
 * Il faut deplacer le plus PETIT.
 */
public class ContainerWithMostWater {

    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int best = 0;

        while (left < right) {
            int width = right - left;
            int h = Math.min(height[left], height[right]);
            best = Math.max(best, h * width);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(maxArea(new int[] { 1, 8, 6, 2, 5, 4, 8, 3, 7 })); // 49
        System.out.println(maxArea(new int[] { 1, 1 })); // 1
    }
}
