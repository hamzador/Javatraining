/**
 * Lowest Common Ancestor of a Binary Tree (et variante BST).
 *
 * Enonce : plus bas noeud qui a p ET q comme descendants
 * (un noeud est descendant de lui-meme).
 *
 * Arbre binaire GENERAL : DFS.
 *  - si root est null, p ou q : on remonte root
 *  - si p et q sont dans des sous-arbres DIFFERENTS, root est le LCA
 *  - sinon le LCA est dans le sous-arbre qui les contient tous les deux
 *
 * BST : on PEUT descendre : si les deux vals > root, aller a droite, etc.
 * O(h) et plus simple. Ne PAS utiliser ca sur un arbre non-BST.
 *
 * Piege : "parent pointers" (Node avec parent) est un AUTRE probleme
 * (on ramene a l'intersection de deux listes).
 */
public class LowestCommonAncestor {

    public static TreeNode lca(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }
        TreeNode left = lca(root.left, p, q);
        TreeNode right = lca(root.right, p, q);
        if (left != null && right != null) {
            return root; // p et q de chaque cote
        }
        return left != null ? left : right;
    }

    public static TreeNode lcaInBst(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode curr = root;
        while (curr != null) {
            if (p.val < curr.val && q.val < curr.val) {
                curr = curr.left;
            } else if (p.val > curr.val && q.val > curr.val) {
                curr = curr.right;
            } else {
                return curr; // split, ou curr est p ou q
            }
        }
        return null;
    }

    public static void main(String[] args) {
        TreeNode p = new TreeNode(5);
        TreeNode q = new TreeNode(1);
        TreeNode root = new TreeNode(3, p, q);
        System.out.println(lca(root, p, q).val); // 3
    }
}
