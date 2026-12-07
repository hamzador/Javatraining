/**
 * Noeud d'un arbre binaire.
 * Reutilise dans InvertBinaryTree, MaxDepth, ValidateBST, LevelOrder, LCA.
 *
 * En entretien : un arbre binaire n'est PAS forcement un BST.
 * BST = sous-arbre gauche < noeud < sous-arbre droit (definition stricte).
 */
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
