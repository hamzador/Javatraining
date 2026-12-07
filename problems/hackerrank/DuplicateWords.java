import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * HackerRank — Java Regex 2: Duplicate Words.
 *
 * Enonce : supprimer les mots consecutifs dupliques, garder le 1er,
 * ignorer la casse. "Goodbye bye bye world world" -> "Goodbye bye world"
 *
 * Regex : \b(\\w+)(?:\\W+\\1\\b)+
 *  - \\b mot
 *  - (\\w+) capture le mot
 *  - (?:\\W+\\1\\b)+  un ou plus : separateur + MEME mot
 * Flags : CASE_INSENSITIVE + éventuellement UNICODE
 *
 * replaceAll("$1") : on garde le premier groupe.
 *
 * Piege : sans \\b, "the theme" matcherait "the" dans "theme".
 * greedy vs mots NON consecutifs : on ne vire QUE les consecutifs.
 * Pattern compile HORS de la boucle (sinon TLE).
 */
public class DuplicateWords {

    private static final Pattern DUPLICATE_WORDS = Pattern.compile(
            "\\b(\\w+)(?:\\W+\\1\\b)+",
            Pattern.CASE_INSENSITIVE
    );

    public static String removeDuplicates(String sentence) {
        Matcher matcher = DUPLICATE_WORDS.matcher(sentence);
        // On itere tant qu'il reste des doublons (replaceAll une fois
        // suffit en general car le + est greedy sur la sequence).
        return matcher.replaceAll("$1");
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicates("Goodbye bye bye world world world"));
        // Goodbye bye world
        System.out.println(removeDuplicates("Sam went went to to to his business"));
        // Sam went to his business
        System.out.println(removeDuplicates("Reya is is the the best player in eye eye game"));
        // Reya is the best player in eye game
        System.out.println(removeDuplicates("in inthe"));
        // in inthe   (pas un doublon)
    }
}
