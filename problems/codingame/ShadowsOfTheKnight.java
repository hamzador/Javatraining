/**
 * CodinGame — Shadows of the Knight - Episode 1.
 *
 * Enonce : grille W x H, batman en (x0,y0), une bombe cachee.
 * Chaque tour on recoit une direction (U, UR, R, DR, D, DL, L, UL)
 * = ou se trouve la bombe PAR RAPPORT a la position actuelle.
 * On doit se deplacer vers une nouvelle case. Trouver la bombe
 * avant que le nombre de sauts soit epuise.
 *
 * C'est un BINARY SEARCH 2D. On maintient le rectangle possible
 * [xMin, xMax] x [yMin, yMax] et on saute au MILIEU a chaque tour.
 *
 * - U : la bombe est strictement au-dessus -> yMax = y-1
 * - D : yMin = y+1
 * - L : xMax = x-1
 * - R : xMin = x+1
 * Diagonales = combinaison.
 *
 * Piege : mid = (min+max)/2 overflow (utiliser min+(max-min)/2).
 * Bornes INCLUSIVES. Si on fait yMax=y au lieu de y-1, on ne
 * reduit pas assez (TLE / hops epuises).
 * CodinGame envoie la direction en STDOUT loop : ici on simule.
 */
public class ShadowsOfTheKnight {

    public static final class Point {
        final int x;
        final int y;

        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return x + " " + y;
        }
    }

    /** Rectangle vivant et prochain saut. */
    public static final class Search {
        int xMin;
        int xMax;
        int yMin;
        int yMax;
        int x;
        int y;

        Search(int width, int height, int x0, int y0) {
            this.xMin = 0;
            this.xMax = width - 1;
            this.yMin = 0;
            this.yMax = height - 1;
            this.x = x0;
            this.y = y0;
        }

        public Point nextJump(String bombDir) {
            if (bombDir.contains("U")) {
                yMax = y - 1;
            } else if (bombDir.contains("D")) {
                yMin = y + 1;
            }
            if (bombDir.contains("L")) {
                xMax = x - 1;
            } else if (bombDir.contains("R")) {
                xMin = x + 1;
            }
            x = xMin + (xMax - xMin) / 2;
            y = yMin + (yMax - yMin) / 2;
            return new Point(x, y);
        }
    }

    /** Simule jusqu'a tomber sur (bombX, bombY). */
    public static int hopsToFind(int w, int h, int x0, int y0, int bombX, int bombY) {
        Search s = new Search(w, h, x0, y0);
        int hops = 0;
        while (s.x != bombX || s.y != bombY) {
            StringBuilder dir = new StringBuilder();
            if (bombY < s.y) {
                dir.append('U');
            } else if (bombY > s.y) {
                dir.append('D');
            }
            if (bombX < s.x) {
                dir.append('L');
            } else if (bombX > s.x) {
                dir.append('R');
            }
            s.nextJump(dir.toString());
            hops++;
            if (hops > 40) {
                throw new IllegalStateException("binary search mal borne");
            }
        }
        return hops;
    }

    public static void main(String[] args) {
        System.out.println(hopsToFind(4, 8, 2, 3, 0, 0)); // petit plateau
        Search demo = new Search(4, 8, 2, 3);
        System.out.println(demo.nextJump("UR")); // vers le haut-droite du rectangle restant
    }
}
