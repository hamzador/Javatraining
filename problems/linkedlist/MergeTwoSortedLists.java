/**
 * Merge Two Sorted Lists.
 *
 * Enonce : fusionner deux listes DEJA triees en une seule liste triee.
 *
 * Idee : dummy node + deux pointeurs. On raccroche a chaque fois
 * le plus petit des deux tetes restantes.
 *
 * Dummy node : evite le cas special "quelle est la premiere tete ?".
 * C'est un pattern a ressortir DES QUE tu construis une liste.
 *
 * O(n + m) temps, O(1) espace (on reutilise les noeuds existants).
 *
 * Piege : allouer de nouveaux noeuds. L'intervieweur veut souvent
 * un merge IN-PLACE sur les noeuds fournis.
 */
public class MergeTwoSortedLists {

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }

        // Il reste UNE des deux listes (deja triee) : on la raccroche d'un coup.
        tail.next = (list1 != null) ? list1 : list2;
        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode a = ListNode.fromArray(new int[] { 1, 2, 4 });
        ListNode b = ListNode.fromArray(new int[] { 1, 3, 4 });
        System.out.println(mergeTwoLists(a, b)); // 1 -> 1 -> 2 -> 3 -> 4 -> 4
    }
}
