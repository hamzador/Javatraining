/**
 * HackerRank — Strings: Making Anagrams.
 *
 * Enonce : nombre MINIMAL de suppressions pour que a et b
 * deviennent anagrammes (meme frequence de lettres).
 *
 * Pour chaque lettre, on doit garder min(freqA, freqB) des deux cotes.
 * Suppressions = |a| + |b| - 2 * sum(min).
 * Equivalent : sum |freqA[c] - freqB[c]| sur 26 lettres.
 *
 * O(|a|+|b|) temps, O(1) espace.
 *
 * Piege : "Anagram" HackerRank (couper la chaine en 2) est un AUTRE
 * probleme. Ici on supprime dans DEUX chaines separees.
 */
public class MakingAnagrams {

    public static int makeAnagram(String a, String b) {
        int[] freq = new int[26];
        for (int i = 0; i < a.length(); i++) {
            freq[a.charAt(i) - 'a']++;
        }
        for (int i = 0; i < b.length(); i++) {
            freq[b.charAt(i) - 'a']--;
        }
        int deletions = 0;
        for (int c : freq) {
            deletions += Math.abs(c);
        }
        return deletions;
    }

    public static void main(String[] args) {
        System.out.println(makeAnagram("cde", "abc"));     // 4
        System.out.println(makeAnagram("fcrxzwscanmligyympgf", "jxwtrhvujlmrpdoqbisbwhmgpmeoke")); // 30
        System.out.println(makeAnagram("showman", "woman")); // 2
    }
}
