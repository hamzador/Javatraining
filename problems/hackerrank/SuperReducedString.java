import java.util.ArrayDeque;
import java.util.Deque;

/**
 * HackerRank — Super Reduced String.
 *
 * Enonce : tant que deux lettres adjacentes sont egales, on les vire.
 * Repeter jusqu'a ce que ce soit impossible. Si vide -> "Empty String".
 * "aaabccddd" -> "abd"
 *
 * Stack : chaque lettre, si le sommet est identique on pop (on vire
 * la paire), sinon on push. Une passe. O(n).
 *
 * Piege : "baab" -> "bb" -> ""  (la reduction peut creer de nouvelles paires).
 * La stack gere ca automatiquement (le 2e 'b' rencontre le 1er).
 * Un simple replace en boucle est O(n^2) et peut TLE.
 */
public class SuperReducedString {

    public static String superReducedString(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!stack.isEmpty() && stack.peekFirst() == c) {
                stack.removeFirst();
            } else {
                stack.addFirst(c);
            }
        }
        if (stack.isEmpty()) {
            return "Empty String";
        }
        StringBuilder sb = new StringBuilder(stack.size());
        while (!stack.isEmpty()) {
            sb.append(stack.removeLast()); // on a empile en tete : on relit a l'envers
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(superReducedString("aaabccddd")); // abd
        System.out.println(superReducedString("aa"));        // Empty String
        System.out.println(superReducedString("baab"));      // Empty String
        System.out.println(superReducedString("abba"));      // Empty String
    }
}
