import java.util.Arrays;

/**
 * Valid Anagram — version optimale du fichier "anagrams" a la racine.
 *
 * Enonce : deux chaines s et t sont des anagrammes si elles contiennent
 * exactement les memes caracteres avec les memes frequences
 * (ordre indifferent). "listen" et "silent" -> true.
 *
 * Comparaison des 3 approches qu'on voit en entretien :
 *
 * 1) Double boucle + suppression de caracteres (fichier racine checkAnagram)
 *    -> O(n^2) a cause des substring. A EVITER.
 * 2) Trier les deux tableaux de chars puis comparer
 *    -> O(n log n). Simple, acceptable si n est petit.
 * 3) Tableau de frequences (26 lettres) ou HashMap
 *    -> O(n) temps, O(1) espace si alphabet fixe. OPTIMAL.
 *
 * Piege : casse ("Listen" vs "silent"), espaces, unicode.
 * Toujours clarifier l'alphabet avec l'intervieweur.
 */
public class ValidAnagram {

    /**
     * Solution optimale pour un alphabet latin minuscule (a-z).
     * Un tableau de 26 compteurs : +1 pour s, -1 pour t.
     * Si tout est a 0 a la fin, ce sont des anagrammes.
     */
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false; // longueur differente => impossible
        }

        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Version universelle (unicode / casse mixte) : tri.
     * Plus lente (O(n log n)) mais sans hypothese sur l'alphabet.
     */
    public static boolean isAnagramBySort(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        char[] a = s.toLowerCase().toCharArray();
        char[] b = t.toLowerCase().toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a, b);
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("listen", "silent")); // true
        System.out.println(isAnagram("rat", "car"));       // false
        System.out.println(isAnagramBySort("Listen", "Silent")); // true
    }
}
