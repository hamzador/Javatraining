/**
 * CodinGame — Chuck Norris (code unaire).
 *
 * Enonce : chaque caractere -> 7 bits ASCII (PAS 8). Concatener.
 * Encoder par plages :
 *  - une plage de 1 : "0 " + autant de 0 que de bits
 *  - une plage de 0 : "00 " + autant de 0 que de bits
 * Les blocs separent par un espace. Pas d'espace final.
 *
 * "C" = 1000011 -> 0 0 00 0000 0 00
 *
 * Piege : 7 bits (char & 0x7F, pad left). Espace entre blocs, pas a la fin.
 * Ne pas encoder caractere par caractere (les plages TRAVERSENT
 * les caracteres).
 */
public class ChuckNorrisUnary {

    public static String encode(String message) {
        StringBuilder bits = new StringBuilder(message.length() * 7);
        for (int i = 0; i < message.length(); i++) {
            int value = message.charAt(i);
            for (int b = 6; b >= 0; b--) { // 7 bits, MSB first
                bits.append((value >> b) & 1);
            }
        }

        StringBuilder out = new StringBuilder();
        int i = 0;
        while (i < bits.length()) {
            char bit = bits.charAt(i);
            int j = i;
            while (j < bits.length() && bits.charAt(j) == bit) {
                j++;
            }
            if (out.length() > 0) {
                out.append(' ');
            }
            out.append(bit == '1' ? "0 " : "00 ");
            out.append("0".repeat(j - i));
            i = j;
        }
        return out.toString();
    }

    public static void main(String[] args) {
        System.out.println(encode("C"));
        // 0 0 00 0000 0 00
        System.out.println(encode("CC"));
        // 0 0 00 0000 0 000 00 0000 0 00  (les 1 du bord se fusionnent)
        System.out.println(encode("%"));
        // 00 0 0 0 00 00 0 0 00 0 0 0
    }
}
