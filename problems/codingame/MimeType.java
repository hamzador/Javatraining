import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * CodinGame — MIME Type.
 *
 * Enonce : table extension -> MIME. Pour chaque nom de fichier,
 * afficher le MIME ou "UNKNOWN".
 *
 * Casse insensitive sur l'extension. L'extension = apres le DERNIER point.
 * "a.b.c.txt" -> txt.  ".htaccess" -> htaccess ?  "png" sans point -> UNKNOWN.
 * "archive.tar.gz" -> gz.
 *
 * HashMap d'extensions en lower-case. O(n + f).
 *
 * Pieges :
 *  - pas de point, ou le point est le dernier char ("file.") -> UNKNOWN
 *  - casse mixte "PNG" vs table "png"
 *  - plusieurs points
 */
public class MimeType {

    public static String mimeOf(Map<String, String> table, String filename) {
        int dot = filename.lastIndexOf('.');
        if (dot < 0 || dot == filename.length() - 1) {
            return "UNKNOWN";
        }
        String ext = filename.substring(dot + 1).toLowerCase(Locale.ROOT);
        return table.getOrDefault(ext, "UNKNOWN");
    }

    public static void main(String[] args) {
        Map<String, String> table = new HashMap<>();
        table.put("html", "text/html");
        table.put("png", "image/png");
        table.put("gif", "image/gif");

        System.out.println(mimeOf(table, "index.html"));     // text/html
        System.out.println(mimeOf(table, "picture.PNG"));    // image/png
        System.out.println(mimeOf(table, "animated.gif"));   // image/gif
        System.out.println(mimeOf(table, "script.js"));      // UNKNOWN
        System.out.println(mimeOf(table, "file."));          // UNKNOWN
        System.out.println(mimeOf(table, "noextension"));    // UNKNOWN
        System.out.println(mimeOf(table, "a.b.html"));       // text/html
    }
}
