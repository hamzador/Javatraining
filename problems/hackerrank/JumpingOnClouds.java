/**
 * HackerRank — Jumping on the Clouds. Interview Prep Kit warm-up.
 *
 * Enonce : clouds[i] = 0 cumulus (ok), 1 orage (interdit).
 * Depuis i on peut sauter a i+1 ou i+2 (si ce n'est pas un orage).
 * Nombre MINIMAL de sauts de 0 a n-1. Toujours possible.
 *
 * Greedy : a chaque fois on tente +2 si clouds[i+2]==0, sinon +1.
 * Preuve : un saut de 1 alors qu'un 2 est possible n'est jamais mieux
 * (on peut toujours "rattraper").
 *
 * O(n) temps, O(1) espace.
 *
 * Piege : Jumping on the Clouds REVISITED est un AUTRE probleme
 * (cercle, energie k, modulo). Ne pas confondre.
 */
public class JumpingOnClouds {

    public static int jumpingOnClouds(int[] clouds) {
        int jumps = 0;
        int i = 0;
        int n = clouds.length;
        while (i < n - 1) {
            if (i + 2 < n && clouds[i + 2] == 0) {
                i += 2;
            } else {
                i += 1;
            }
            jumps++;
        }
        return jumps;
    }

    public static void main(String[] args) {
        System.out.println(jumpingOnClouds(new int[] { 0, 0, 1, 0, 0, 1, 0 })); // 4
        System.out.println(jumpingOnClouds(new int[] { 0, 0, 0, 0, 1, 0 }));    // 3
        System.out.println(jumpingOnClouds(new int[] { 0, 0, 0, 1, 0, 0 }));    // 3
    }
}
