/**
 * Invert Binary Tree — rendu celebre par le tweet de Google.
 *
 * Enonce : miroir de l'arbre. Chaque gauche <-> droite, recursivement.
 *
 * Recursif : swap puis invert des deux enfants. Ou l'inverse, meme resultat.
 * Iteratif : BFS/DFS avec une queue/stack, swap a chaque noeud.
 *
 * O(n) temps, O(h) espace (hauteur, pire O(n) si degenere).
 *
 * Piege : swapper les VALEURS au lieu des POINTEURS. Il faut echanger
 * les sous-arbres, pas seulement node.left.val et node.right.val
 * (ca casserait des structures non-symetriques en forme).
 */
public class InvertBinaryTree {

    public static TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        TreeNode tmp = root.left;
        root.left = root.right;
        root.right = tmp;

        invertTree(root.left);
        invertTree(root.right);
        return root;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(4,
                new TreeNode(2, new TreeNode(1), new TreeNode(3)),
                new TreeNode(7, new TreeNode(6), new TreeNode(9)));
        invertTree(root);
        System.out.println(root.left.val);       // 7
        System.out.println(root.left.left.val);  // 9
        System.out.println(root.right.val);      // 2
    }
}
