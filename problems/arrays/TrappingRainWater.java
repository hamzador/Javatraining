/**
 * Trapping Rain Water — hard classique, souvent pose en fin d'entretien.
 *
 * Enonce : height[i] = barre. Combien d'eau est piegee apres la pluie ?
 * L'eau au-dessus de i = min(maxGauche, maxDroite) - height[i] (si > 0).
 *
 * 1) Deux tableaux maxL / maxR : O(n) temps / O(n) espace. Correct.
 * 2) Two pointers : O(n) temps / O(1) espace. OPTIMAL.
 *
 * Idee two pointers : le cote dont le max est le plus PETIT limite l'eau.
 * Si maxLeft <= maxRight, l'eau en left est decidee par maxLeft
 * (car le vrai min(maxL, maxR) >= maxLeft). On avance ce cote.
 *
 * Piege : l'eau ne peut pas etre negative (barre plus haute que les max).
 * Les bords (i=0 et i=n-1) ne retiennent jamais d'eau.
 */
public class TrappingRainWater {

    public static int trap(int[] height) {
        if (height.length == 0) {
            return 0;
        }
        int left = 0;
        int right = height.length - 1;
        int maxLeft = 0;
        int maxRight = 0;
        int water = 0;

        while (left < right) {
            if (height[left] <= height[right]) {
                if (height[left] >= maxLeft) {
                    maxLeft = height[left]; // nouvelle barre max : 0 eau
                } else {
                    water += maxLeft - height[left];
                }
                left++;
            } else {
                if (height[right] >= maxRight) {
                    maxRight = height[right];
                } else {
                    water += maxRight - height[right];
                }
                right--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        System.out.println(trap(new int[] { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 })); // 6
        System.out.println(trap(new int[] { 4, 2, 0, 3, 2, 5 })); // 9
    }
}
