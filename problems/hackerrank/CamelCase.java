/**
 * HackerRank — CamelCase.
 *
 * Enonce : un identifiant camelCase (1er mot minuscule, suivants
 * avec une majuscule). Combien de mots ?
 * "saveChangesInTheEditor" -> 5
 *
 * 1 + nombre de majuscules. O(n).
 *
 * Piege : chaine vide (contrainte HR : au moins 1). "word" -> 1.
 */
public class CamelCase {

    public static int camelcase(String s) {
        int words = 1;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isUpperCase(s.charAt(i))) {
                words++;
            }
        }
        return words;
    }

    public static void main(String[] args) {
        System.out.println(camelcase("saveChangesInTheEditor")); // 5
        System.out.println(camelcase("one")); // 1
    }
}
