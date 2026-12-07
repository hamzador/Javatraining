/**
 * HackerRank — Encryption.
 *
 * Enonce : retirer les espaces, poser le texte en grille
 * floor(sqrt(L)) lignes x ceil(sqrt(L)) colonnes, en augmentant
 * rows de 1 si rows*cols < L.
 * Lire PAR COLONNES, mots separes par un espace.
 *
 * "haveaniceday" L=12, sqrt~3.46 -> 3 x 4
 *  have
 *  anic
 *  eday
 *  -> hae and via ecy
 *
 * O(L).
 *
 * Piege : rows * cols doit etre >= L. Si floor*ceil < L, rows++.
 * Derniere colonne plus courte : ne PAS append de padding.
 */
public class Encryption {

    public static String encryption(String s) {
        s = s.replace(" ", "");
        int L = s.length();
        int rows = (int) Math.floor(Math.sqrt(L));
        int cols = (int) Math.ceil(Math.sqrt(L));
        if (rows * cols < L) {
            rows++;
        }
        StringBuilder out = new StringBuilder();
        for (int c = 0; c < cols; c++) {
            if (c > 0) {
                out.append(' ');
            }
            for (int r = 0; r < rows; r++) {
                int idx = r * cols + c;
                if (idx < L) {
                    out.append(s.charAt(idx));
                }
            }
        }
        return out.toString();
    }

    public static void main(String[] args) {
        System.out.println(encryption("have a nice day")); // hae and via ecy
        System.out.println(encryption("feedthedog"));      // fto ehg ee dd
        System.out.println(encryption("chillout"));        // clu hlt io
    }
}
