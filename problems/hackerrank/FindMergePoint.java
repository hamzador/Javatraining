/**
 * HackerRank — Find Merge Point of Two Lists.
 *
 * Enonce : deux listes simply linked qui se rejoignent (Y-shape).
 * Trouver le noeud d'intersection (valeur a afficher = data du merge).
 *
 * 3 solutions :
 *  1) HashSet des noeuds de A, parcourir B. O(n+m) temps / O(n) espace.
 *  2) Alignement des longueurs : skip |lenA-lenB| sur la plus longue,
 *     puis avancer ensemble. Premier identique = merge. O(n+m)/O(1).
 *  3) Pointeurs croises : a va sur B quand il finit A (et vice versa).
 *     Ils parcourent la meme distance et se rencontrent au merge
 *     (LeetCode 160). Elegant, O(1) espace.
 *
 * Piege : comparer .data au lieu de l'identite du noeud
 * (deux noeuds peuvent avoir la meme valeur sans etre le merge).
 * Si pas d'intersection, la methode 3 se rencontre sur null.
 */
public class FindMergePoint {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static int findMergeNode(Node headA, Node headB) {
        Node a = headA;
        Node b = headB;
        while (a != b) {
            a = (a == null) ? headB : a.next;
            b = (b == null) ? headA : b.next;
        }
        return a.data;
    }

    public static void main(String[] args) {
        Node merge = new Node(3);
        merge.next = new Node(4);

        Node a = new Node(1);
        a.next = new Node(2);
        a.next.next = merge;

        Node b = new Node(1);
        b.next = merge;

        System.out.println(findMergeNode(a, b)); // 3
    }
}
