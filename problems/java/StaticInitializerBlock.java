import java.util.Scanner;

/**
 * Java Static Initializer Block — HackerRank.
 * C'est l'exercice incomplet du fichier racine "java.lang.Exception".
 *
 * Enonce : lire B (breadth) et H (height). Si les deux sont > 0,
 * afficher l'aire B*H. Sinon lever :
 *   java.lang.Exception: Breadth and height must be positive
 *
 * Pourquoi un bloc static ?
 * B, H et flag sont static : ils doivent etre initialises AVANT main,
 * au chargement de la classe. Le bloc static s'execute une fois,
 * dans l'ordre d'apparition, apres les initialisations inline.
 *
 * Pieges :
 *  - if (B < 0 || H < 0) oublie le 0. L'enonce dit "positive" => > 0
 *  - throw new Exception(...) dans un static block : on PEUT,
 *    mais l'exception est enveloppee en ExceptionInInitializerError
 *    sauf si on la catch. HackerRank accepte SOIT throw, SOIT flag=false
 *    + println du message (le squelette original utilise flag).
 *  - Scanner dans main trop tard : B et H sont deja utilises.
 */
public class StaticInitializerBlock {

    static int B;
    static int H;
    static boolean flag = true;

    static {
        Scanner sc = new Scanner(System.in);
        B = sc.nextInt();
        H = sc.nextInt();
        sc.close();

        if (B <= 0 || H <= 0) {
            flag = false;
            System.out.println("java.lang.Exception: Breadth and height must be positive");
        }
    }

    public static void main(String[] args) {
        if (flag) {
            int area = B * H;
            System.out.print(area);
        }
    }
}
