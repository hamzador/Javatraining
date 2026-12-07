/**
 * HackerRank — New Year Chaos. Interview Prep Kit arrays (MEDIUM).
 *
 * Enonce : une file 1..n. Une personne peut avancer d'AU PLUS 2 places
 * (bribes). Etat final = q. Afficher le nombre MINIMAL de bribes,
 * ou "Too chaotic" si quelqu'un a avance de plus de 2.
 *
 * Idee : q[i] (1-based value) a sa position d'origine value-1.
 * Si (value-1) - i > 2 -> Too chaotic.
 *
 * Compter les bribes : pour chaque position i, les gens STRICTEMENT
 * plus grands devant i ont force un swap. Naif O(n^2).
 * Optimal : comme on n'a avance que de 2, il suffit de scanner
 * max(0, q[i]-2) .. i-1  (seulement 2 voisins possibles). O(n).
 *
 * Piege : compter q[i] - (i+1) et sommer : FAUX
 * (une personne peut etre reculee par PLUSIEURS bribes, ce n'est
 * pas le nombre de bribes). Exemple [2,1,5,3,4] = 3, pas 2.
 */
public class NewYearChaos {

    public static void minimumBribes(int[] q) {
        int bribes = 0;
        for (int i = 0; i < q.length; i++) {
            int originalIndex = q[i] - 1; // valeurs 1-based
            if (originalIndex - i > 2) {
                System.out.println("Too chaotic");
                return;
            }
            // Qui plus grand s'est glisse devant q[i] ?
            int start = Math.max(0, q[i] - 2);
            for (int j = start; j < i; j++) {
                if (q[j] > q[i]) {
                    bribes++;
                }
            }
        }
        System.out.println(bribes);
    }

    public static void main(String[] args) {
        minimumBribes(new int[] { 2, 1, 5, 3, 4 }); // 3
        minimumBribes(new int[] { 2, 5, 1, 3, 4 }); // Too chaotic
        minimumBribes(new int[] { 1, 2, 5, 3, 7, 8, 6, 4 }); // 7
    }
}
