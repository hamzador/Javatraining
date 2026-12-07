/**
 * Reverse Linked List — top 5 des questions structure de donnees.
 *
 * Enonce : inverser une liste chainee simplement liee.
 * 1 -> 2 -> 3 -> 4 -> null  devient  4 -> 3 -> 2 -> 1 -> null
 *
 * Solution iterative optimale : 3 pointeurs (prev, curr, next).
 * O(n) temps, O(1) espace.
 *
 * Recursif : O(n) temps, O(n) pile d'appels — souvent refuse si n est grand.
 *
 * Piege : oublier de sauver curr.next AVANT de rebrancher,
 * sinon on perd le reste de la liste.
 */
public class ReverseLinkedList {

    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next; // 1. on sauve le reste
            curr.next = prev;          // 2. on inverse le lien
            prev = curr;               // 3. prev avance
            curr = next;               // 4. curr avance
        }
        // prev est la nouvelle tete (curr vaut null)
        return prev;
    }

    /** Version recursive : on inverse d'abord la queue, puis on raccroche. */
    public static ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null) {
            return head; // liste vide ou un seul noeud : deja inversee
        }
        ListNode newHead = reverseListRecursive(head.next);
        head.next.next = head; // le suivant pointe vers moi
        head.next = null;      // je deviens la queue
        return newHead;
    }

    public static void main(String[] args) {
        ListNode head = ListNode.fromArray(new int[] { 1, 2, 3, 4, 5 });
        System.out.println("avant : " + head);
        System.out.println("apres : " + reverseList(head));
    }
}
