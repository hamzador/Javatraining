/**
 * HackerRank — Fraudulent Activity Notifications. Sorting MEDIUM.
 *
 * Enonce : depenses journalieres. Le jour i, si i >= d, on regarde
 * la MEDIANE des d jours PRECEDENTS. Notification si depense[i] >= 2*mediane.
 * Combien de notifications ?
 *
 * n=2*10^5, d=10^5 : trier a chaque fenetre = O(n d log d) TLE.
 *
 * Les depenses sont 0..200. Counting sort / histogramme de la fenetre.
 * Mediane = element d/2 (d impair) ou moyenne des 2 centres (d pair)
 * dans le counting. Sliding : -expenditure[i-d] +expenditure[i].
 *
 * O(n * 201) temps.
 *
 * Piege : mediane PAIR = moyenne des 2 valeurs centrales
 * (peut etre x.5). Comparer expenditure[i] >= 2 * median
 * <=> 2*expenditure[i] >= 2*(2*median) ... plus simple :
 * stocker 2*mediane en entier (2*a ou a+b) pour eviter les doubles.
 */
public class FraudulentActivityNotifications {

    public static int activityNotifications(int[] expenditure, int d) {
        int[] count = new int[201];
        for (int i = 0; i < d; i++) {
            count[expenditure[i]]++;
        }
        int notifications = 0;
        for (int i = d; i < expenditure.length; i++) {
            int doubledMedian = doubledMedian(count, d);
            if (expenditure[i] >= doubledMedian) {
                notifications++;
            }
            count[expenditure[i]]++;
            count[expenditure[i - d]]--;
        }
        return notifications;
    }

    /** 2 * mediane, entier. */
    private static int doubledMedian(int[] count, int d) {
        int leftRank = (d + 1) / 2; // 1-based
        int rightRank = (d % 2 == 0) ? leftRank + 1 : leftRank;
        int seen = 0;
        int first = -1;
        int second = -1;
        for (int value = 0; value <= 200; value++) {
            seen += count[value];
            if (first == -1 && seen >= leftRank) {
                first = value;
            }
            if (seen >= rightRank) {
                second = value;
                break;
            }
        }
        return first + second; // 2*med si impair (first==second), sinon a+b
    }

    public static void main(String[] args) {
        System.out.println(activityNotifications(new int[] { 2, 3, 4, 2, 3, 6, 8, 4, 5 }, 5)); // 2
        System.out.println(activityNotifications(new int[] { 1, 2, 3, 4, 4 }, 4)); // 0
        System.out.println(activityNotifications(new int[] { 10, 20, 30, 40, 50 }, 3)); // 1
    }
}
