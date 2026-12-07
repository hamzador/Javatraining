import java.util.Arrays;

/**
 * HackerRank — Java String Tokens.
 *
 * Enonce : decouper une chaine sur [A-Za-z]+ (tokens = mots lettres).
 * Separateurs = tout le reste (espace, ' ! , ? . _ @).
 * Afficher le nombre puis chaque token. Chaine vide / que separateur -> 0.
 *
 * split("[^A-Za-z]+")  PUIS attention : si s commence par un
 * separateur, split produit un PREMIER token vide "".
 * Il faut le filtrer.
 *
 * Piege : split(" ") ne marche pas (plusieurs types de seps).
 * s.trim().isEmpty() -> 0 tokens, pas 1 token vide.
 */
public class JavaStringTokens {

    public static String[] tokens(String s) {
        s = s.trim();
        if (s.isEmpty()) {
            return new String[0];
        }
        return Arrays.stream(s.split("[^A-Za-z]+"))
                .filter(t -> !t.isEmpty())
                .toArray(String[]::new);
    }

    public static void main(String[] args) {
        String[] t = tokens("He is a very very good boy, isn't he?");
        System.out.println(t.length); // 10
        System.out.println(Arrays.toString(t));
        System.out.println(tokens("           ").length); // 0
        System.out.println(Arrays.toString(tokens("Hello,World")));
    }
}
