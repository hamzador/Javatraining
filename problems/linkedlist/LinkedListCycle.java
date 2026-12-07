/**
 * Linked List Cycle — algorithme de Floyd (tortue et lievre).
 *
 * Enonce : la liste a-t-elle un cycle ?
 *
 * HashSet de noeuds : O(n) temps, O(n) espace. Correct mais pas optimal.
 * Floyd : deux pointeurs, slow +1, fast +2. S'il y a un cycle ils
 * se rencontrent. Sinon fast arrive a null.
 *
 * O(n) temps, O(1) espace. C'est LA reponse attendue.
 *
 * Variante : trouver le NOEUD d'entree du cycle (Linked List Cycle II).
 * Apres rencontre, un pointeur revient a head, les deux avancent de 1 :
 * ils se retrouvent a l'entree. Preuve par les distances (a savoir citer).
 */
public class LinkedListCycle {

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true; // comparaison d'IDENTITE, pas de .val
            }
        }
        return false;
    }

    /** Retourne le noeud d'entree du cycle, ou null. */
    public static ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        boolean met = false;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                met = true;
                break;
            }
        }
        if (!met) {
            return null;
        }

        ListNode start = head;
        while (start != slow) {
            start = start.next;
            slow = slow.next;
        }
        return start;
    }

    public static void main(String[] args) {
        ListNode a = new ListNode(3);
        ListNode b = new ListNode(2);
        ListNode c = new ListNode(0);
        ListNode d = new ListNode(-4);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = b; // cycle vers 2

        System.out.println(hasCycle(a));              // true
        System.out.println(detectCycle(a).val);       // 2
        System.out.println(hasCycle(ListNode.fromArray(new int[] { 1, 2, 3 }))); // false
    }
}
