/**
 * Maximum Depth of Binary Tree.
 *
 * Enonce : nombre de noeuds sur le plus long chemin root -> feuille.
 * Arbre vide = 0. Une feuille = 1.
 *
 * Recurrence : 1 + max(depth(left), depth(right)).
 * O(n) temps (on visite chaque noeud une fois), O(h) pile.
 *
 * Piege : profondeur vs hauteur (off-by-one selon la convention
 * "nombre de noeuds" vs "nombre d'aretes"). En LeetCode c'est les noeuds.
 */
public class MaxDepthBinaryTree {

    public static int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(maxDepth(root)); // 3
        System.out.println(maxDepth(null)); // 0
    }
}
