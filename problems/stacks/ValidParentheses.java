import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/**
 * Valid Parentheses — LE probleme pile (stack).
 *
 * Enonce : une chaine ne contenant que () [] {} est valide si :
 *  - chaque ouvrant a un fermant du MEME type
 *  - ils sont correctement imbriques : "([)]" est INVALIDE
 *
 * Idee : empiler les ouvrants. Un fermant doit matcher le sommet.
 * A la fin la pile doit etre vide (tout a ete ferme).
 *
 * O(n) temps, O(n) espace.
 *
 * Pieges :
 *  - "]" des le debut (pile vide)
 *  - "(" jamais ferme (pile non vide a la fin)
 *  - "([)]" : l'ordre d'imbrication compte, pas seulement les comptes
 */
public class ValidParentheses {

    private static final Map<Character, Character> CLOSING_TO_OPENING = Map.of(
            ')', '(',
            ']', '[',
            '}', '{'
    );

    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (CLOSING_TO_OPENING.containsKey(c)) {
                // Fermant : le sommet DOIT etre le ouvrant correspondant.
                // pollFirst() sur pile vide renvoie null (pas d'exception).
                Character top = stack.pollFirst();
                if (top == null || top != CLOSING_TO_OPENING.get(c)) {
                    return false;
                }
            } else {
                stack.addFirst(c); // ouvrant
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()[]{}")); // true
        System.out.println(isValid("([)]"));   // false
        System.out.println(isValid("{[]}"));   // true
        System.out.println(isValid("]"));      // false
        System.out.println(isValid("("));      // false
    }
}
