import java.util.Arrays;

/**
 * HackerRank — Warm-up pack (les 6 premiers de "Solve Me First" / Warmup).
 * Regroupes car l'algo tient en 10 lignes, mais les PIEGES d'IO
 * et d'indices sont ceux qu'on rate en chronometre.
 *
 *  - Diagonal Difference : |diag principale - diag secondaire|
 *  - Plus Minus : ratios positifs / negatifs / zeros, 6 decimals
 *  - Mini-Max Sum : somme de 4 parmi 5 (min = total-max, max = total-min)
 *  - Birthday Cake Candles : combien de fois le max apparait
 *  - Time Conversion : 07:05:45PM -> 19:05:45  (12AM=00, 12PM=12)
 *  - Staircase : n lignes, espaces puis #
 *
 * Pieges :
 *  Mini-Max : overflow int (5 * 10^9) -> long
 *  Time Conversion : 12:xx:xxAM n'est PAS 12 en 24h, c'est 00
 *  Diagonal : secondaire = a[i][n-1-i], pas a[i][i] une 2e fois
 *  Plus Minus : division entiere Java -> (double) count / n
 */
public class Warmup {

    public static int diagonalDifference(int[][] a) {
        int n = a.length;
        int primary = 0;
        int secondary = 0;
        for (int i = 0; i < n; i++) {
            primary += a[i][i];
            secondary += a[i][n - 1 - i];
        }
        return Math.abs(primary - secondary);
    }

    public static void plusMinus(int[] arr) {
        int pos = 0;
        int neg = 0;
        int zero = 0;
        for (int v : arr) {
            if (v > 0) {
                pos++;
            } else if (v < 0) {
                neg++;
            } else {
                zero++;
            }
        }
        int n = arr.length;
        System.out.printf("%.6f%n%.6f%n%.6f%n", pos / (double) n, neg / (double) n, zero / (double) n);
    }

    public static long[] miniMaxSum(int[] arr) {
        long total = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int v : arr) {
            total += v;
            min = Math.min(min, v);
            max = Math.max(max, v);
        }
        return new long[] { total - max, total - min };
    }

    public static int birthdayCakeCandles(int[] candles) {
        int max = 0;
        int count = 0;
        for (int h : candles) {
            if (h > max) {
                max = h;
                count = 1;
            } else if (h == max) {
                count++;
            }
        }
        return count;
    }

    public static String timeConversion(String s) {
        String period = s.substring(s.length() - 2);
        int hour = Integer.parseInt(s.substring(0, 2));
        String rest = s.substring(2, 8); // :mm:ss
        if ("AM".equals(period)) {
            if (hour == 12) {
                hour = 0;
            }
        } else if (hour != 12) {
            hour += 12;
        }
        return String.format("%02d%s", hour, rest);
    }

    public static void staircase(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.println(" ".repeat(n - i) + "#".repeat(i));
        }
    }

    public static void main(String[] args) {
        System.out.println(diagonalDifference(new int[][] {
                { 11, 2, 4 }, { 4, 5, 6 }, { 10, 8, -12 }
        })); // 15
        plusMinus(new int[] { -4, 3, -9, 0, 4, 1 });
        System.out.println(Arrays.toString(miniMaxSum(new int[] { 1, 2, 3, 4, 5 }))); // [10, 14]
        System.out.println(birthdayCakeCandles(new int[] { 3, 2, 1, 3 })); // 2
        System.out.println(timeConversion("07:05:45PM")); // 19:05:45
        System.out.println(timeConversion("12:01:00AM")); // 00:01:00
        System.out.println(timeConversion("12:01:00PM")); // 12:01:00
        staircase(4);
    }
}
