/**
 * HackerRank — Max Array Sum. DP Interview Prep Kit.
 *
 * Enonce : sous-ensemble de somme MAX, AUCUN deux indices adjacents.
 * Les elements peuvent etre negatifs. Sous-ensemble vide autorise ? 
 * Sur HackerRank on peut prendre 0 (ne rien prendre) donc reponse >= 0
 * dans leurs tests... En pratique max(0, kadane-like non adjacent).
 *
 * Recurrence identique a House Robber :
 *   dp[i] = max( dp[i-1], dp[i-2] + arr[i], arr[i] )
 * Le "arr[i]" seul gere le cas tout negatif au debut.
 *
 * HackerRank : max avec possibilite de skip tout -> on prend max(0, ...).
 * Ici on renvoie le vrai max du sous-ensemble (peut etre negatif si
 * tout est negatif ET on interdit le vide). Les tests HR sont >= 0.
 *
 * O(n) temps, O(1) espace.
 */
public class MaxArraySum {

    public static int maxSubsetSum(int[] arr) {
        if (arr.length == 1) {
            return Math.max(0, arr[0]);
        }
        int prev2 = Math.max(0, arr[0]);
        int prev1 = Math.max(prev2, arr[1]);
        for (int i = 2; i < arr.length; i++) {
            int curr = Math.max(prev1, prev2 + arr[i]);
            curr = Math.max(curr, arr[i]); // commencer ici
            curr = Math.max(curr, 0);      // sous-ensemble vide
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(maxSubsetSum(new int[] { 3, 7, 4, 6, 5 }));       // 13 (7+6)
        System.out.println(maxSubsetSum(new int[] { 2, 1, 5, 8, 4 }));       // 11 (2+5+4) wait 2+8=10, 1+8=9, 2+5+4=11, 5+4=9 -> 11
        System.out.println(maxSubsetSum(new int[] { 3, 5, -7, 8, 10 }));     // 15 (5+10)
    }
}
