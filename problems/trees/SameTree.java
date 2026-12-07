/**
 * Same Tree.
 *
 * Enonce : deux arbres sont identiques (structure ET valeurs).
 *
 * Recursion : memes valeurs et sous-arbres gauche/droit identiques.
 * Cas de base : les deux null -> true. Un seul null -> false.
 *
 * O(n) temps, O(h) pile.
 *
 * Piege : comparer seulement les valeurs en parcours (inorder identique
 * n'implique PAS la meme structure). Il faut structure + valeurs.
 */
public class SameTree {

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) {
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        return p.val == q.val
                && isSameTree(p.left, q.left)
                && isSameTree(p.right, q.right);
    }

    public static void main(String[] args) {
        TreeNode a = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        TreeNode b = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        TreeNode c = new TreeNode(1, new TreeNode(2), null);
        System.out.println(isSameTree(a, b)); // true
        System.out.println(isSameTree(a, c)); // false
    }
}
