/**
 * Remove Nth Node From End of List.
 *
 * Enonce : supprimer le n-ieme noeud en partant de la FIN, en un seul parcours.
 *
 * Two pointers : dummy + ahead avance de n+1, puis ahead et behind
 * avancent ensemble. Quand ahead est null, behind.next est le noeud a supprimer.
 *
 * Dummy : gere la suppression de la TETE (n == taille).
 *
 * O(L) temps, O(1) espace.
 *
 * Piege : two-pass (compter puis supprimer) est correct mais
 * "one pass" est souvent exige. Off-by-one sur n+1 vs n.
 */
public class RemoveNthFromEnd {

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode ahead = dummy;
        ListNode behind = dummy;

        for (int i = 0; i <= n; i++) {
            ahead = ahead.next;
        }
        while (ahead != null) {
            ahead = ahead.next;
            behind = behind.next;
        }
        behind.next = behind.next.next;
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode head = ListNode.fromArray(new int[] { 1, 2, 3, 4, 5 });
        System.out.println(removeNthFromEnd(head, 2)); // 1 -> 2 -> 3 -> 5
        System.out.println(removeNthFromEnd(ListNode.fromArray(new int[] { 1 }), 1)); // null
    }
}
