import java.util.Arrays;
import java.util.Comparator;

/**
 * HackerRank — Java Comparator.
 *
 * Enonce : trier des joueurs par score DESC, puis nom ASC si egalite.
 *
 * Comparator<Player>. Java 8 : Comparator.comparingInt(...).reversed()
 * .thenComparing(...)
 *
 * compare doit etre coherent avec equals pour TreeSet, pas exige ici.
 *
 * Piege : score ASC par erreur. compare(a,b) negatif si a AVANT b.
 * Pour DESC : Integer.compare(b.score, a.score).
 */
public class JavaComparator {

    public static final class Player {
        final String name;
        final int score;

        Player(String name, int score) {
            this.name = name;
            this.score = score;
        }

        @Override
        public String toString() {
            return name + " " + score;
        }
    }

    public static final Comparator<Player> BY_SCORE_THEN_NAME = Comparator
            .comparingInt((Player p) -> p.score).reversed()
            .thenComparing(p -> p.name);

    public static void main(String[] args) {
        Player[] players = {
                new Player("amy", 100),
                new Player("david", 100),
                new Player("heraldo", 50),
                new Player("aakansha", 75),
                new Player("aleksa", 150)
        };
        Arrays.sort(players, BY_SCORE_THEN_NAME);
        Arrays.stream(players).forEach(System.out::println);
        // aleksa 150, amy 100, david 100, aakansha 75, heraldo 50
    }
}
