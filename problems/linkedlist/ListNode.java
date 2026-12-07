/**
 * Noeud d'une liste chainee simplement liee.
 * Reutilise dans ReverseLinkedList, MergeTwoSortedLists, LinkedListCycle, etc.
 *
 * En entretien : dessine toujours la liste AVANT de coder
 * (prev / current / next) pour eviter les fuites de pointeurs.
 */
public class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /** Construit 1 -> 2 -> 3 a partir de [1, 2, 3]. */
    public static ListNode fromArray(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode current = this;
        // Garde-fou : une liste cyclique ferait une boucle infinie.
        int safety = 0;
        while (current != null && safety++ < 50) {
            sb.append(current.val);
            if (current.next != null) {
                sb.append(" -> ");
            }
            current = current.next;
        }
        return sb.toString();
    }
}
