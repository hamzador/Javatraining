import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * HackerRank — Tag Content Extractor.
 *
 * Enonce : extraire le contenu des tags XML/HTML valides
 * <tag>contenu</tag> ouvrant = fermant, contenu NON vide, pas de
 * sous-tags dans le contenu (None sinon).
 *
 * Regex : <(.+)>([^<]+)</\\1>
 *  - (.+) nom du tag
 *  - ([^<]+) contenu sans '<'  => refuse le nested
 *  - </\\1>  meme nom
 *
 * Plusieurs matchs par ligne. Si aucun : "None".
 *
 * Piege : greedy (.+) sur "<h1><h1>text</h1></h1>" : le [^<]+
 * empeche de matcher le outer. On extrait "text".
 * Tags mal fermes -> None.
 */
public class TagContentExtractor {

    private static final Pattern TAG = Pattern.compile("<(.+)>([^<]+)</\\1>");

    public static List<String> extract(String line) {
        Matcher m = TAG.matcher(line);
        List<String> found = new ArrayList<>();
        while (m.find()) {
            found.add(m.group(2));
        }
        if (found.isEmpty()) {
            found.add("None");
        }
        return found;
    }

    public static void main(String[] args) {
        System.out.println(extract("<h1>Nayeem loves counseling</h1>"));
        // [Nayeem loves counseling]
        System.out.println(extract("<h1><h1>Sanjay has no watch</h1></h1><par>So wait for a while</par>"));
        // [Sanjay has no watch, So wait for a while]
        System.out.println(extract("<Amee>safat codes like a ninja</amee>"));
        // [None]  (Amee != amee)
        System.out.println(extract("<SA premium>Imtiaz has a secret crush</SA premium>"));
        // [Imtiaz has a secret crush]
    }
}
