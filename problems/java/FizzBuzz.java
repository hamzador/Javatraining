import java.util.ArrayList;
import java.util.List;

/**
 * FizzBuzz — souvent un "warm-up" pour voir le style, pas l'algo.
 *
 * Enonce : pour i de 1 a n :
 *  - multiple de 3 ET 5 -> "FizzBuzz"
 *  - multiple de 3 -> "Fizz"
 *  - multiple de 5 -> "Buzz"
 *  - sinon -> String.valueOf(i)
 *
 * Pieges (ils regardent CA) :
 *  - tester %3 avant %15 : 15 donnerait "Fizz" et on ne verrait jamais Buzz
 *    => toujours le cas le plus SPECIFIQUE d'abord (15 avant 3 et 5)
 *  - concatenation "Fizz"+"Buzz" si on veut eviter le %15 (elegant)
 *  - i % 3 == 0, PAS i / 3 == 0
 */
public class FizzBuzz {

    public static List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<>(n);
        for (int i = 1; i <= n; i++) {
            StringBuilder sb = new StringBuilder();
            if (i % 3 == 0) {
                sb.append("Fizz");
            }
            if (i % 5 == 0) {
                sb.append("Buzz");
            }
            result.add(sb.length() == 0 ? String.valueOf(i) : sb.toString());
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(fizzBuzz(15));
        // 1,2,Fizz,4,Buzz,Fizz,7,8,Fizz,Buzz,11,Fizz,13,14,FizzBuzz
    }
}
